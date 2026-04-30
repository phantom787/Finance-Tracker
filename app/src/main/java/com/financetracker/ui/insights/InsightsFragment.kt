package com.financetracker.ui.insights

import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import android.view.*
import android.view.inputmethod.EditorInfo
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.annotation.ColorInt
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.financetracker.R
import com.financetracker.databinding.FragmentInsightsBinding
import com.financetracker.utils.AiEngine
import com.financetracker.utils.CurrencyFormatter
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Locale

class InsightsFragment : Fragment() {

    private var _b: FragmentInsightsBinding? = null
    private val b get() = _b!!
    private val vm: InsightsViewModel by viewModels()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentInsightsBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupPeriodSpinner()
        setupBarChart()
        setupAiAssistant()
        observeData()
    }

    private fun setupPeriodSpinner() {
        val periods = InsightPeriod.values()
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            periods.map { it.name.replace("_", " ").lowercase().replaceFirstChar { c -> c.uppercase() } }
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        b.spinnerPeriod.adapter = adapter

        b.spinnerPeriod.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                vm.setPeriod(periods[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupAiAssistant() {
        val aiEngine = AiEngine(requireContext())
        val app = (requireContext().applicationContext as com.financetracker.FinanceApp)
        
        b.etAiQuery.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH || actionId == EditorInfo.IME_ACTION_DONE) {
                val query = v.text.toString().trim()
                if (query.isNotEmpty()) {
                    viewLifecycleOwner.lifecycleScope.launch {
                        val userId = app.prefs.getCurrentUserId()
                        val response = aiEngine.processNaturalLanguageQuery(userId, query)
                        b.tvAiResponse.text = response
                        b.tvAiResponse.visibility = View.VISIBLE
                    }
                }
                true
            } else false
        }
    }

    @ColorInt
    private fun getThemeColor(attr: Int): Int {
        val typedValue = TypedValue()
        if (requireContext().theme.resolveAttribute(attr, typedValue, true)) {
            return typedValue.data
        }
        return Color.GRAY
    }

    private fun setupBarChart() {
        val textColor = getThemeColor(com.google.android.material.R.attr.colorOnSurface)
        val gridColor = Color.argb(40, Color.red(textColor), Color.green(textColor), Color.blue(textColor))

        b.barChart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setDrawBarShadow(false)
            setDrawValueAboveBar(true)
            
            legend.apply {
                this.textColor = textColor
                isEnabled = true
            }
            
            axisRight.isEnabled = false
            
            axisLeft.apply {
                this.textColor = textColor
                this.gridColor = gridColor
                setDrawGridLines(true)
                axisMinimum = 0f
            }
            
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                this.textColor = textColor
                this.gridColor = gridColor
                setDrawGridLines(false)
                granularity = 1f
                setCenterAxisLabels(true)
            }
            
            setTouchEnabled(true)
            setScaleEnabled(false)
            setPinchZoom(false)
            animateY(1000)
        }
    }

    private fun observeData() {
        val textColor = getThemeColor(com.google.android.material.R.attr.colorOnSurface)

        viewLifecycleOwner.lifecycleScope.launch {
            vm.totalIncome.collectLatest { b.tvIncome.text = CurrencyFormatter.format(it) }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.totalExpense.collectLatest { b.tvExpense.text = CurrencyFormatter.format(it) }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.netBalance.collectLatest { net ->
                b.tvNetBalance.text = CurrencyFormatter.format(net)
                b.tvNetBalance.setTextColor(
                    if (net >= 0) Color.parseColor("#4CAF50") else Color.parseColor("#F44336")
                )
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.savingsRate.collectLatest { rate ->
                b.tvSavingsRate.text = String.format(Locale.getDefault(), "%.1f%%", rate)
                b.tvSavingsRate.setTextColor(
                    if (rate >= 20) Color.parseColor("#4CAF50")
                    else if (rate >= 0) Color.parseColor("#FF9800")
                    else Color.parseColor("#F44336")
                )
                
                b.tvSavingsInsight.text = when {
                    rate >= 30 -> "🎉 Excellent savings! You're building great financial health."
                    rate >= 20 -> "✅ Good savings rate. Try to maintain or improve this."
                    rate >= 10 -> "⚠️ Below recommended 20%. Look for areas to cut spending."
                    rate >= 0 -> "🚨 Low savings. Review your expenses urgently."
                    else -> "❌ Spending exceeds income. Immediate action needed!"
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.topCategory.collectLatest { b.tvTopSpend.text = "Top Category: ${it.ifBlank { "N/A" }}" }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.monthlyTrends.collectLatest { rows ->
                if (rows.isEmpty()) {
                    b.barChart.clear()
                    b.barChart.setNoDataText("No data available for the selected period.")
                    b.barChart.setNoDataTextColor(textColor)
                    return@collectLatest
                }
                
                val labels = rows.map { it.month.takeLast(5) }
                val incomeEntries = rows.mapIndexed { i, r -> BarEntry(i.toFloat(), r.income.toFloat()) }
                val expenseEntries = rows.mapIndexed { i, r -> BarEntry(i.toFloat(), r.expense.toFloat()) }

                val incomeSet = BarDataSet(incomeEntries, "Income").apply {
                    color = Color.parseColor("#4CAF50")
                    valueTextColor = textColor
                    valueTextSize = 10f
                    setDrawValues(true)
                }
                val expenseSet = BarDataSet(expenseEntries, "Expense").apply {
                    color = Color.parseColor("#F44336")
                    valueTextColor = textColor
                    valueTextSize = 10f
                    setDrawValues(true)
                }

                val groupSpace = 0.3f
                val barSpace = 0.05f
                val barWidth = 0.3f
                // (barWidth + barSpace) * 2 + groupSpace = 1.00 -> (0.3 + 0.05) * 2 + 0.3 = 0.7 + 0.3 = 1.0

                val data = BarData(incomeSet, expenseSet).apply {
                    this.barWidth = barWidth
                }
                
                b.barChart.apply {
                    this.data = data
                    xAxis.valueFormatter = IndexAxisValueFormatter(labels)
                    xAxis.axisMinimum = 0f
                    xAxis.axisMaximum = rows.size.toFloat()
                    groupBars(0f, groupSpace, barSpace)
                    invalidate()
                }
            }
        }
        viewLifecycleOwner.lifecycleScope.launch {
            vm.categoryBreakdown.collectLatest { cats ->
                b.rvCategoryBreakdown.layoutManager = LinearLayoutManager(requireContext())
                b.rvCategoryBreakdown.adapter = CategoryBreakdownAdapter(cats) { category ->
                    findNavController().navigate(R.id.transactionsFragment, Bundle().apply {
                        putString("category", category)
                    })
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            vm.netWorth.collectLatest { b.tvNetWorth.text = CurrencyFormatter.format(it) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
