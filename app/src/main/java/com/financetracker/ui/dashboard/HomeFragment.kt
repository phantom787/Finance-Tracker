package com.financetracker.ui.dashboard

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.annotation.ColorInt
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.*
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.financetracker.FinanceApp
import com.financetracker.R
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.repository.FinanceRepository
import com.financetracker.databinding.FragmentHomeBinding
import com.financetracker.utils.CurrencyFormatter
import com.financetracker.utils.PrefsManager
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import com.google.android.material.datepicker.MaterialDatePicker
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import com.financetracker.data.sms.SmsDirectImporter
import com.financetracker.ui.MainActivity

class HomeViewModelFactory(private val repo: FinanceRepository, private val prefs: PrefsManager)
    : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return HomeViewModel(repo, prefs) as T
    }
}

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: HomeViewModel
    private lateinit var categoryAdapter: CategorySummaryAdapter
    private lateinit var transactionAdapter: TransactionAdapter
    
    private val dateFormatter = SimpleDateFormat("MMM d", Locale.getDefault())
    private val fullDateFormatter = SimpleDateFormat("MMMM d, yyyy", Locale.getDefault())
    private val monthYearFormatter = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
    private val budgetImageUrl = "https://i.pinimg.com/originals/90/03/49/90034966601f09c735d5a71120040714.jpg"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val app = requireContext().applicationContext as FinanceApp
        viewModel = ViewModelProvider(this, HomeViewModelFactory(app.repository, app.prefs))
            .get(HomeViewModel::class.java)

        // Load Background Image
        Glide.with(this)
            .load(budgetImageUrl)
            .centerCrop()
            .into(binding.ivHomeBg)

        setupRecyclers()
        setupPieChart()
        setupSearchByDate()
        setupSpendingHabitsSearch()
        setupPeriodDropdown()
        observeData()

        binding.swipeRefresh.setOnRefreshListener { syncSms() }
        binding.btnSyncSms.setOnClickListener { syncSms() }
        binding.tvSeeAll.setOnClickListener {
            findNavController().navigate(R.id.transactionsFragment)
        }

        binding.btnDonateNow.setOnClickListener {
            (requireActivity() as? MainActivity)?.toggleDonationSidebar()
        }
    }

    private fun setupPeriodDropdown() {
        val options = mutableListOf<String>()
        val values = mutableListOf<PeriodOption>()

        options.add("Last 7 Days"); values.add(PeriodOption.DaysRange(7))
        options.add("Last 3 Weeks"); values.add(PeriodOption.DaysRange(21))
        options.add("Last 1 Month"); values.add(PeriodOption.Range(1))
        options.add("Last 3 Months"); values.add(PeriodOption.Range(3))
        options.add("Last 6 Months"); values.add(PeriodOption.Range(6))
        options.add("Last 1 Year"); values.add(PeriodOption.Range(12))

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, options)
        binding.spinnerPeriod.adapter = adapter

        binding.spinnerPeriod.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selection = values[position]
                when (selection) {
                    is PeriodOption.Range -> viewModel.setSelectedRange(selection.months)
                    is PeriodOption.DaysRange -> viewModel.setSelectedDaysRange(selection.days)
                    is PeriodOption.Specific -> viewModel.setSelectedPeriod(selection.month, selection.year)
                }
                binding.tvDateRange.text = options[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    sealed class PeriodOption {
        data class Range(val months: Int) : PeriodOption()
        data class DaysRange(val days: Int) : PeriodOption()
        data class Specific(val month: Int, val year: Int) : PeriodOption()
    }

    private fun setupRecyclers() {
        categoryAdapter = CategorySummaryAdapter()
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = categoryAdapter
        }
        
        transactionAdapter = TransactionAdapter { txn ->
            // Edit transaction logic
        }
        binding.rvRecentTransactions.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = transactionAdapter
        }
    }

    private fun groupTransactions(transactions: List<AppTransaction>): List<TransactionListItem> {
        val groupedList = mutableListOf<TransactionListItem>()
        val dateFormat = SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault())
        val today = Calendar.getInstance()
        val yesterday = Calendar.getInstance().apply { add(Calendar.DATE, -1) }

        transactions.groupBy {
            val cal = Calendar.getInstance().apply { timeInMillis = it.date }
            when {
                isSameDay(cal, today) -> "Today"
                isSameDay(cal, yesterday) -> "Yesterday"
                else -> dateFormat.format(Date(it.date))
            }
        }.forEach { (date, items) ->
            groupedList.add(TransactionListItem.Header(date))
            groupedList.addAll(items.map { TransactionListItem.Transaction(it) })
        }
        return groupedList
    }

    private fun isSameDay(cal1: Calendar, cal2: Calendar): Boolean {
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)
    }

    private fun setupSpendingHabitsSearch() {
        val months = arrayOf(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        )
        val monthAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, months)
        binding.autoCompleteMonth.setAdapter(monthAdapter)

        // Default values
        val currentCal = Calendar.getInstance()
        val currentMonthIdx = currentCal.get(Calendar.MONTH)
        val currentYear = currentCal.get(Calendar.YEAR).toString()
        
        binding.autoCompleteMonth.setText(months[currentMonthIdx], false)
        binding.etSearchYear.setText(currentYear)

        val updateSpending = {
            val selectedMonth = binding.autoCompleteMonth.text.toString()
            val monthIdx = months.indexOf(selectedMonth) + 1
            val yearStr = binding.etSearchYear.text.toString()
            if (monthIdx > 0 && yearStr.length == 4) {
                val year = yearStr.toIntOrNull() ?: 2025
                viewModel.setSelectedMonthSearch(monthIdx, year)
            }
        }

        binding.autoCompleteMonth.setOnItemClickListener { _, _, _, _ -> updateSpending() }
        
        binding.etSearchYear.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) { updateSpending() }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Initial update
        updateSpending()
    }

    private fun setupSearchByDate() {
        binding.btnPickDate.setOnClickListener {
            val datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Select spending date")
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build()

            datePicker.addOnPositiveButtonClickListener { selection ->
                viewModel.setSelectedDate(selection)
            }
            datePicker.show(childFragmentManager, "DATE_PICKER")
        }
    }

    @ColorInt
    private fun getThemeColor(attr: Int): Int {
        val typedValue = TypedValue()
        requireContext().theme.resolveAttribute(attr, typedValue, true)
        return typedValue.data
    }

    private fun setupPieChart() {
        val surfaceColor = getThemeColor(com.google.android.material.R.attr.colorSurface)

        binding.pieChart.apply {
            description.isEnabled = false
            isDrawHoleEnabled = true
            setHoleColor(surfaceColor)
            setTransparentCircleRadius(0f)
            holeRadius = 65f
            setDrawCenterText(true)
            setCenterTextSize(16f)
            setUsePercentValues(true)
            setDrawEntryLabels(false)
            legend.isEnabled = false
            animateY(1000)
        }
    }

    private fun updatePieChart(data: List<Pair<String, Double>>, totalBalance: Double) {
        if (data.isEmpty()) {
            binding.pieChart.visibility = View.INVISIBLE
            return
        }
        binding.pieChart.visibility = View.VISIBLE
        val entries = data.map { PieEntry(it.second.toFloat(), it.first) }
        
        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(
                Color.parseColor("#F44336"), Color.parseColor("#FF9800"), 
                Color.parseColor("#FFEB3B"), Color.parseColor("#4CAF50"), 
                Color.parseColor("#2196F3"), Color.parseColor("#9C27B0"), 
                Color.parseColor("#E91E63"), Color.parseColor("#00BCD4")
            )
            setDrawValues(true)
            valueTextColor = Color.WHITE
            valueTextSize = 11f
            valueFormatter = PercentFormatter(binding.pieChart)
        }
        
        binding.pieChart.data = PieData(dataSet)
        binding.pieChart.centerText = "${CurrencyFormatter.format(totalBalance)}\nBalance"
        binding.pieChart.setCenterTextColor(Color.WHITE)
        binding.pieChart.setCenterTextSize(18f)
        binding.pieChart.invalidate()
    }

    private fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.overallBalance.collectLatest { balance ->
                binding.tvTotalBalance.text = CurrencyFormatter.format(balance)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.overallIncome.collectLatest { income ->
                binding.tvTotalIncome.text = CurrencyFormatter.format(income)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.overallExpense.collectLatest { expense ->
                binding.tvTotalExpenseHeader.text = CurrencyFormatter.format(expense)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.latestMpesaBalance.collectLatest { balance ->
                if (balance != null) {
                    binding.tvMpesaBalance.visibility = View.VISIBLE
                    binding.tvMpesaBalance.text = "M-PESA: ${CurrencyFormatter.format(balance)}"
                } else {
                    binding.tvMpesaBalance.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.selectedDate.collectLatest { date ->
                if (date != null) {
                    binding.tvSearchDateLabel.text = "Spending for ${fullDateFormatter.format(Date(date))}"
                } else {
                    binding.tvSearchDateLabel.text = "Select a date to check spending"
                    binding.layoutDaySpendingResult.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.spendingForSelectedDate.collectLatest { amount ->
                if (amount != null) {
                    binding.layoutDaySpendingResult.visibility = View.VISIBLE
                    binding.tvDayTotalExpense.text = CurrencyFormatter.format(amount)
                } else {
                    binding.layoutDaySpendingResult.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.selectedMonthSearch.collectLatest { period ->
                if (period != null) {
                    val cal = Calendar.getInstance()
                    cal.set(Calendar.YEAR, period.second)
                    cal.set(Calendar.MONTH, period.first - 1)
                    binding.tvSearchMonthLabel.text = "Spending for ${monthYearFormatter.format(cal.time)}"
                } else {
                    binding.tvSearchMonthLabel.text = "Select month/year above"
                    binding.layoutMonthSpendingResult.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.spendingForSelectedMonth.collectLatest { amount ->
                if (amount != null) {
                    binding.layoutMonthSpendingResult.visibility = View.VISIBLE
                    binding.tvMonthTotalExpense.text = CurrencyFormatter.format(amount)
                } else {
                    binding.layoutMonthSpendingResult.visibility = View.GONE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            combine(viewModel.categorySpending, viewModel.overallBalance) { spending, balance ->
                spending to balance
            }.collectLatest { (spending, balance) ->
                categoryAdapter.submitList(spending)
                updatePieChart(spending, balance)
            }
        }
        
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.monthlyBudget.collectLatest { budgets ->
                if (budgets.isEmpty()) {
                    binding.layoutBudget.visibility = View.GONE
                } else {
                    binding.layoutBudget.visibility = View.VISIBLE
                    val totalBudget = budgets.sumOf { it.limitAmount }
                    val currentSpent = viewModel.overallExpense.value
                    
                    binding.tvBudgetTotal.text = "of ${CurrencyFormatter.format(totalBudget)}"
                    binding.tvBudgetSpent.text = "${CurrencyFormatter.format(currentSpent)} spent"
                    
                    val progress = if (totalBudget > 0) ((currentSpent / totalBudget) * 100).toInt() else 0
                    binding.budgetProgressBar.progress = progress
                    
                    val left = totalBudget - currentSpent
                    binding.tvBudgetStatus.text = if (left >= 0) {
                        "You have ${CurrencyFormatter.format(left)} left for this month."
                    } else {
                        "You are over budget by ${CurrencyFormatter.format(Math.abs(left))}!"
                    }
                }
            }
        }
        
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.recentTransactions.collectLatest { txns ->
                transactionAdapter.submitList(groupTransactions(txns))
            }
        }
    }

    private fun syncSms() {
        binding.swipeRefresh.isRefreshing = true
        viewLifecycleOwner.lifecycleScope.launch {
            val app = requireContext().applicationContext as FinanceApp
            val userId = app.prefs.getCurrentUserId()
            if (userId != -1L) {
                val count = SmsDirectImporter(requireContext()).importLastMessages(userId)
                if (count > 0) Toast.makeText(requireContext(), "Imported $count transactions", Toast.LENGTH_SHORT).show()
            }
            binding.swipeRefresh.isRefreshing = false
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
