package com.financetracker.ui.dashboard

import android.graphics.Color
import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.R
import com.financetracker.data.models.AppTransaction
import com.financetracker.databinding.FragmentDashboardBinding
import com.financetracker.utils.CurrencyFormatter
import com.github.mikephil.charting.data.*
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class DashboardFragment : Fragment() {

    private var _b: FragmentDashboardBinding? = null
    private val b get() = _b!!
    private val vm: DashboardViewModel by viewModels()
    private lateinit var adapter: TransactionAdapter
    private var currentNetBalance: Double = 0.0

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentDashboardBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Greeting
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        b.tvGreeting.text = when {
            hour < 12 -> "Good Morning 🌅"
            hour < 17 -> "Good Afternoon ☀️"
            else -> "Good Evening 🌙"
        }

        setupPeriodDropdown()

        // Recent transactions list
        adapter = TransactionAdapter { txn ->
            // navigate directly
            findNavController().navigate(R.id.action_dashboard_to_transactions)
        }
        b.rvRecent.layoutManager = LinearLayoutManager(requireContext())
        b.rvRecent.adapter = adapter
        b.rvRecent.isNestedScrollingEnabled = false

        // See all button
        b.tvSeeAll.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_transactions)
        }

        setupPieChart()
        observeData()
    }

    private fun setupPeriodDropdown() {
        val options = mutableListOf<String>()
        val values = mutableListOf<PeriodOption>()

        // Add range options
        options.add("Last 7 Days")
        values.add(PeriodOption.DaysRange(7))
        options.add("Last 3 Weeks")
        values.add(PeriodOption.DaysRange(21))
        options.add("Last 1 Month")
        values.add(PeriodOption.Range(1))
        options.add("Last 3 Months")
        values.add(PeriodOption.Range(3))
        options.add("Last 6 Months")
        values.add(PeriodOption.Range(6))
        options.add("Last 1 Year")
        values.add(PeriodOption.Range(12))

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, options)
        b.spinnerPeriod.adapter = adapter

        b.spinnerPeriod.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selection = values[position]
                when (selection) {
                    is PeriodOption.Range -> vm.setSelectedRange(selection.months)
                    is PeriodOption.DaysRange -> vm.setSelectedDaysRange(selection.days)
                    is PeriodOption.Specific -> vm.setSelectedPeriod(selection.month, selection.year)
                }
                b.tvMonth.text = options[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    sealed class PeriodOption {
        data class Range(val months: Int) : PeriodOption()
        data class DaysRange(val days: Int) : PeriodOption()
        data class Specific(val month: Int, val year: Int) : PeriodOption()
    }

    private fun setupPieChart() {
        b.pieChart.apply {
            description.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 60f
            setHoleColor(Color.TRANSPARENT)
            transparentCircleRadius = 65f
            setDrawCenterText(true)
            setCenterTextColor(Color.WHITE)
            setCenterTextSize(14f)
            legend.isEnabled = false
            setTouchEnabled(true)
            animateY(1000)
        }
    }

    private fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            vm.totalIncome.collectLatest { income ->
                b.tvIncome.text = CurrencyFormatter.formatShort(income)
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.totalExpense.collectLatest { expense ->
                b.tvExpense.text = CurrencyFormatter.formatShort(expense)
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.netBalance.collectLatest { net ->
                currentNetBalance = net
                b.tvNetBalance.text = CurrencyFormatter.format(net)
                b.tvNetBalance.setTextColor(
                    if (net >= 0) Color.parseColor("#00E676") else Color.parseColor("#FF5252")
                )
                // Refresh pie chart center text when balance changes
                vm.categorySummary.value.let { updatePieChart(it.take(6)) }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.savingsRate.collectLatest { rate ->
                val formatted = String.format(Locale.getDefault(), "%.1f%%", rate)
                b.tvSavingsRate.text = formatted
                b.tvSavingsRate.setTextColor(
                    if (rate >= 0) Color.parseColor("#00E676") else Color.parseColor("#FF5252")
                )
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.recentTransactions.collectLatest { txns ->
                adapter.submitList(groupTransactions(txns))
                b.tvNoRecent.visibility = if (txns.isEmpty()) View.VISIBLE else View.GONE
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.categorySummary.collectLatest { cats ->
                updatePieChart(cats.take(6))
                updateTopCategory(cats.firstOrNull()?.category ?: "N/A")
            }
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

    private fun updatePieChart(categories: List<com.financetracker.data.models.CategorySummary>) {
        val balanceText = "Net Balance\n${CurrencyFormatter.formatShort(currentNetBalance)}"
        if (categories.isEmpty()) {
            b.pieChart.centerText = balanceText
            b.pieChart.data = null
            b.pieChart.invalidate()
            return
        }
        val entries = categories.map { PieEntry(it.percentage, it.category) }
        val colors = listOf(
            Color.parseColor("#2196F3"), Color.parseColor("#4CAF50"),
            Color.parseColor("#FF9800"), Color.parseColor("#E91E63"),
            Color.parseColor("#9C27B0"), Color.parseColor("#00BCD4")
        )
        val dataSet = PieDataSet(entries, "").apply {
            this.colors = colors
            sliceSpace = 2f
            valueTextSize = 11f
            valueTextColor = Color.WHITE
        }
        b.pieChart.data = PieData(dataSet)
        b.pieChart.centerText = balanceText
        
        // Dynamic center text color based on balance
        b.pieChart.setCenterTextColor(if (currentNetBalance >= 0) Color.WHITE else Color.parseColor("#FF5252"))

        b.pieChart.invalidate()
    }

    private fun updateTopCategory(category: String) {
        b.tvTopCategory.text = category
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
