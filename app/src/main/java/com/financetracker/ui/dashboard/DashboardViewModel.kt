package com.financetracker.ui.dashboard

import android.app.Application
import androidx.lifecycle.*
import com.financetracker.FinanceApp
import com.financetracker.data.models.CategorySummary
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.models.MonthlyInsight
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import java.util.Calendar

class DashboardViewModel(app: Application) : AndroidViewModel(app) {
    private val financeApp = app as FinanceApp
    private val repo = financeApp.repository
    private val prefs = financeApp.prefs

    private val userIdFlow: Flow<Long> = prefs.userIdFlow()

    private val _startDate = MutableStateFlow<Long>(0L)
    private val _endDate = MutableStateFlow<Long>(Long.MAX_VALUE)

    init {
        // Default to current month
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH) + 1
        setSelectedPeriod(month, year)
    }

    fun setSelectedPeriod(month: Int, year: Int) {
        val cal = Calendar.getInstance()
        cal.set(Calendar.YEAR, year)
        cal.set(Calendar.MONTH, month - 1)
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        _startDate.value = cal.timeInMillis

        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        _endDate.value = cal.timeInMillis
    }

    fun setSelectedRange(monthsBack: Int) {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        _endDate.value = cal.timeInMillis

        cal.add(Calendar.MONTH, -monthsBack)
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        _startDate.value = cal.timeInMillis
    }

    fun setSelectedDaysRange(daysBack: Int) {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        _endDate.value = cal.timeInMillis

        cal.add(Calendar.DAY_OF_YEAR, -daysBack)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        _startDate.value = cal.timeInMillis
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val transactionsFlow: Flow<List<AppTransaction>> = combine(userIdFlow, _startDate, _endDate) { id, start, end ->
        Triple(id, start, end)
    }.flatMapLatest { (id, start, end) ->
        if (id == -1L) flowOf(emptyList())
        else repo.getTransactionsByRange(id, start, end)
    }.shareIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1)

    val recentTransactions: StateFlow<List<AppTransaction>> = transactionsFlow
        .map { it.take(10) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val monthlyInsight = transactionsFlow.map { txns ->
        val income = txns.filter { it.type == com.financetracker.data.models.TransactionType.INCOME }.sumOf { it.amount }
        val expense = txns.filter { it.type == com.financetracker.data.models.TransactionType.EXPENSE }.sumOf { it.amount }
        val topCat = txns.filter { it.type == com.financetracker.data.models.TransactionType.EXPENSE }
            .groupBy { it.category }
            .maxByOrNull { it.value.sumOf { t -> t.amount } }?.key ?: "N/A"

        val cal = Calendar.getInstance().apply { timeInMillis = _startDate.value }
        MonthlyInsight(
            totalIncome = income,
            totalExpense = expense,
            netBalance = income - expense,
            topCategory = topCat,
            savingsRate = if (income > 0) ((income - expense) / income * 100) else 0.0,
            month = cal.get(Calendar.MONTH) + 1,
            year = cal.get(Calendar.YEAR)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val totalIncome: Flow<Double> = monthlyInsight.map { it?.totalIncome ?: 0.0 }
    val totalExpense: Flow<Double> = monthlyInsight.map { it?.totalExpense ?: 0.0 }
    val netBalance: Flow<Double> = monthlyInsight.map { it?.netBalance ?: 0.0 }
    val savingsRate: Flow<Double> = monthlyInsight.map { it?.savingsRate ?: 0.0 }

    @OptIn(ExperimentalCoroutinesApi::class)
    val categorySummary: StateFlow<List<CategorySummary>> = transactionsFlow.map { txns ->
        val expenseTxns = txns.filter { it.type == com.financetracker.data.models.TransactionType.EXPENSE }
        val total = expenseTxns.sumOf { it.amount }
        expenseTxns.groupBy { it.category }
            .map { (name, list) ->
                val sum = list.sumOf { it.amount }
                CategorySummary(
                    category = name,
                    total = sum,
                    count = list.size,
                    percentage = if (total > 0) (sum / total * 100).toFloat() else 0f
                )
            }.sortedByDescending { it.total }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
