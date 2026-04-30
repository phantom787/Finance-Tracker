package com.financetracker.ui.dashboard

import androidx.lifecycle.*
import com.financetracker.data.models.*
import com.financetracker.data.repository.FinanceRepository
import com.financetracker.utils.PrefsManager
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import java.util.concurrent.TimeUnit

class HomeViewModel(private val repo: FinanceRepository, private val prefs: PrefsManager)
    : ViewModel() {

    val userId: StateFlow<Long> = prefs.userIdFlow()
        .stateIn(viewModelScope, SharingStarted.Eagerly, prefs.getCurrentUserId())

    private val _startDate = MutableStateFlow<Long>(0L)
    private val _endDate = MutableStateFlow<Long>(Long.MAX_VALUE)

    private val _selectedDate = MutableStateFlow<Long?>(null)
    val selectedDate: StateFlow<Long?> = _selectedDate.asStateFlow()

    private val _selectedMonthSearch = MutableStateFlow<Pair<Int, Int>?>(null) // month (1-12), year
    val selectedMonthSearch: StateFlow<Pair<Int, Int>?> = _selectedMonthSearch.asStateFlow()

    init {
        // Default to current month
        val cal = Calendar.getInstance()
        setSelectedPeriod(cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR))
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
    private val transactionsFlow = combine(userId, _startDate, _endDate) { id, start, end ->
        Triple(id, start, end)
    }.flatMapLatest { (id, start, end) ->
        if (id == -1L) flowOf(emptyList<AppTransaction>())
        else repo.getTransactionsByRange(id, start, end)
    }.shareIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1)

    // --- Overall Metrics ---
    val overallBalance = transactionsFlow.map { txns ->
        val inc = txns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val exp = txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        inc - exp
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val overallIncome = transactionsFlow.map { txns ->
        txns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val overallExpense = transactionsFlow.map { txns ->
        txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    @OptIn(ExperimentalCoroutinesApi::class)
    val latestMpesaBalance = userId.flatMapLatest { id ->
        if (id == -1L) flowOf(null)
        else repo.getLatestMpesaBalance(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val netWorth = userId.flatMapLatest { id ->
        if (id == -1L) flowOf(0.0)
        else repo.getNetWorth(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val dateRange = combine(_startDate, _endDate) { start, end -> Pair(start, end) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val rollingTransactions = transactionsFlow
    val rollingIncome = overallIncome
    val rollingExpense = overallExpense
    val rollingBalance = overallBalance

    // --- Expenditure Summary & AI Insights ---
    val expenditureSummary = transactionsFlow.map { txns ->
        generateDetailedSummary(txns)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "No data for selected period.")

    val insights = transactionsFlow.map { txns ->
        generateInsights(txns)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val categorySpending = rollingTransactions.map { txns ->
        txns.filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .map { (cat, list) -> cat to list.sumOf { it.amount } }
            .sortedByDescending { it.second }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val spendingForSelectedDate = combine(userId, _selectedDate) { id, date ->
        id to date
    }.flatMapLatest { (id, date) ->
        if (id == -1L || date == null) flowOf(null)
        else {
            val cal = Calendar.getInstance().apply { timeInMillis = date }
            cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0)
            val start = cal.timeInMillis
            cal.set(Calendar.HOUR_OF_DAY, 23); cal.set(Calendar.MINUTE, 59); cal.set(Calendar.SECOND, 59)
            val end = cal.timeInMillis
            repo.getTransactionsByRange(id, start, end).map { txns ->
                txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val spendingForSelectedMonth = combine(userId, _selectedMonthSearch) { id, period ->
        id to period
    }.flatMapLatest { (id, period) ->
        if (id == -1L || period == null) flowOf(null)
        else {
            val (month, year) = period
            val cal = Calendar.getInstance()
            cal.set(Calendar.YEAR, year)
            cal.set(Calendar.MONTH, month - 1)
            cal.set(Calendar.DAY_OF_MONTH, 1)
            cal.set(Calendar.HOUR_OF_DAY, 0); cal.set(Calendar.MINUTE, 0); cal.set(Calendar.SECOND, 0)
            val start = cal.timeInMillis
            cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
            cal.set(Calendar.HOUR_OF_DAY, 23); cal.set(Calendar.MINUTE, 59); cal.set(Calendar.SECOND, 59)
            val end = cal.timeInMillis
            
            repo.getTransactionsByRange(id, start, end).map { txns ->
                txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val monthlyBudget = combine(userId, _startDate) { id, start ->
        val cal = Calendar.getInstance().apply { timeInMillis = start }
        id to (cal.get(Calendar.MONTH) + 1 to cal.get(Calendar.YEAR))
    }.flatMapLatest { (id, period) ->
        if (id == -1L) flowOf(emptyList<Budget>())
        else repo.getBudgetsByMonth(id, period.first, period.second)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val recentTransactions = transactionsFlow.map { it.take(10) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSelectedDate(timestamp: Long) { _selectedDate.value = timestamp }
    fun setSelectedMonthSearch(month: Int, year: Int) { _selectedMonthSearch.value = month to year }

    fun isTourShown(): Boolean = prefs.getBoolean("app_tour_shown", false)
    fun markTourShown() {
        viewModelScope.launch {
            prefs.putBoolean("app_tour_shown", true)
        }
    }

    private fun generateDetailedSummary(txns: List<AppTransaction>): String {
        if (txns.isEmpty()) return "No transactions found for this period."
        val expenseTxns = txns.filter { it.type == TransactionType.EXPENSE }
        val totalExp = expenseTxns.sumOf { it.amount }
        val avg = if (totalExp > 0) totalExp / txns.size else 0.0
        
        val topCat = expenseTxns.groupBy { it.category }.maxByOrNull { it.value.sumOf { t -> t.amount } }?.key ?: "N/A"
        
        return "You made ${txns.size} transactions. Your largest spending category was $topCat. Average transaction size was ${String.format("%.2f", avg)}."
    }

    private fun generateInsights(txns: List<AppTransaction>): List<String> {
        if (txns.isEmpty()) return listOf("Add transactions to see insights.")
        val insightsList = mutableListOf<String>()
        val expenseTxns = txns.filter { it.type == TransactionType.EXPENSE }
        val totalSpent = expenseTxns.sumOf { it.amount }
        
        if (totalSpent > 0) {
            val foodSpent = expenseTxns.filter { it.category.contains("Food", true) }.sumOf { it.amount }
            if (foodSpent / totalSpent > 0.3) insightsList.add("Food is 30%+ of your spending. Meal prepping could save you money.")
            
            val entertainment = expenseTxns.filter { it.category.contains("Ent", true) }.sumOf { it.amount }
            if (entertainment > 0) insightsList.add("You spent ${String.format("%.0f", entertainment)} on entertainment.")
        }
        
        if (txns.size > 20) insightsList.add("High transaction volume detected. Review small daily costs.")
        
        return insightsList
    }

    private fun calculateHealthScore(income: Double, expense: Double, netWorth: Double): Int {
        var score = 50
        if (income > expense) score += 20
        if (income > 0 && (income - expense) / income > 0.2) score += 15
        if (netWorth > 0) score += 15
        return score.coerceIn(0, 100)
    }
}
