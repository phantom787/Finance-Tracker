package com.financetracker.ui.insights

import android.app.Application
import androidx.lifecycle.*
import com.financetracker.FinanceApp
import com.financetracker.data.models.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar

enum class InsightPeriod {
    THIS_MONTH, LAST_3_MONTHS, LAST_6_MONTHS, THIS_YEAR, ALL_TIME
}

class InsightsViewModel(app: Application) : AndroidViewModel(app) {
    private val financeApp = app as FinanceApp
    private val repo = financeApp.repository
    private val prefs = financeApp.prefs

    private val _selectedPeriod = MutableStateFlow(InsightPeriod.THIS_MONTH)
    val selectedPeriod: StateFlow<InsightPeriod> = _selectedPeriod.asStateFlow()

    private val userId: Flow<Long> = prefs.userIdFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val dateRangeFlow: Flow<Pair<Long, Long>> = _selectedPeriod.map { period ->
        val cal = Calendar.getInstance()
        val end = cal.timeInMillis
        
        val start = when (period) {
            InsightPeriod.THIS_MONTH -> {
                cal.set(Calendar.DAY_OF_MONTH, 1)
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.timeInMillis
            }
            InsightPeriod.LAST_3_MONTHS -> {
                cal.add(Calendar.MONTH, -3)
                cal.timeInMillis
            }
            InsightPeriod.LAST_6_MONTHS -> {
                cal.add(Calendar.MONTH, -6)
                cal.timeInMillis
            }
            InsightPeriod.THIS_YEAR -> {
                cal.set(Calendar.DAY_OF_YEAR, 1)
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.timeInMillis
            }
            InsightPeriod.ALL_TIME -> 0L
        }
        Pair(start, end)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private val transactionsInPeriod: Flow<List<AppTransaction>> = combine(userId, dateRangeFlow) { id, range ->
        id to range
    }.flatMapLatest { (id, range) ->
        if (id == -1L) flowOf(emptyList())
        else repo.getTransactionsByRange(id, range.first, range.second)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalIncome: Flow<Double> = transactionsInPeriod.map { txns ->
        txns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
    }

    val totalExpense: Flow<Double> = transactionsInPeriod.map { txns ->
        txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    }

    val netBalance: Flow<Double> = combine(totalIncome, totalExpense) { income, expense ->
        income - expense
    }

    val savingsRate: Flow<Double> = combine(totalIncome, totalExpense) { income, expense ->
        if (income > 0) ((income - expense) / income * 100) else 0.0
    }

    val topCategory: Flow<String> = transactionsInPeriod.map { txns ->
        txns.filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .maxByOrNull { it.value.sumOf { t -> t.amount } }?.key ?: "N/A"
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val dailyTrends: Flow<List<DailyTrend>> = combine(userId, dateRangeFlow) { id, range ->
        id to range
    }.flatMapLatest { (id, range) ->
        if (id == -1L) flowOf(emptyList())
        else repo.getDailyTrends(id, range.first, range.second)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val monthlyTrends: Flow<List<MonthlyTrend>> = userId.flatMapLatest { id ->
        if (id == -1L) flowOf(emptyList())
        else repo.getMonthlyTrends(id)
    }

    val categoryBreakdown: Flow<List<CategorySummary>> = transactionsInPeriod.map { txns ->
        val expenseTxns = txns.filter { it.type == TransactionType.EXPENSE }
        val totalExp = expenseTxns.sumOf { it.amount }
        
        expenseTxns.groupBy { it.category }
            .map { (name, list) ->
                val sum = list.sumOf { it.amount }
                CategorySummary(
                    category = name,
                    total = sum,
                    count = list.size,
                    percentage = if (totalExp > 0) (sum / totalExp * 100).toFloat() else 0f
                )
            }
            .sortedByDescending { it.total }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val topMerchants: StateFlow<List<MerchantSummary>> = userId.flatMapLatest { id ->
        if (id == -1L) flowOf(emptyList())
        else repo.getMerchantSummaries(id).map { it.take(5) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val netWorth: StateFlow<Double> = userId.flatMapLatest { id ->
        if (id == -1L) flowOf(0.0)
        else repo.getNetWorth(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun setPeriod(period: InsightPeriod) {
        _selectedPeriod.value = period
    }
}
