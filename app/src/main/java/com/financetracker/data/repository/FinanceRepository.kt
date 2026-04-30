package com.financetracker.data.repository

import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class FinanceRepository(private val db: AppDatabase) {

    private val txnDao = db.transactionDao()
    private val budgetDao = db.budgetDao()
    private val categoryDao = db.categoryDao()
    private val userDao = db.userDao()
    private val notificationLogDao = db.notificationLogDao()
    private val assetDao = db.assetDao()
    private val liabilityDao = db.liabilityDao()
    private val goalDao = db.goalDao()
    private val billDao = db.billDao()
    private val categoryMapDao = db.categoryMapDao()
    private val chamaDao = db.chamaDao()

    // ── Users ────────────────────────────────────────────────────────────────
    suspend fun getUser(id: Long) = userDao.getUserById(id)
    suspend fun getUserByEmail(email: String) = userDao.getUserByEmail(email)
    suspend fun createUser(user: User) = userDao.insert(user)
    suspend fun getFirstUser() = userDao.getFirstUser()
    suspend fun updateUser(user: User) = userDao.update(user)

    // ── Transactions ──────────────────────────────────────────────────────────
    suspend fun insertTransaction(t: AppTransaction) = txnDao.insert(t)
    suspend fun insertTransactions(list: List<AppTransaction>) = txnDao.insertAll(list)
    suspend fun updateTransaction(t: AppTransaction) = txnDao.update(t)
    suspend fun deleteTransaction(t: AppTransaction) = txnDao.delete(t)
    
    fun getAllTransactions(): Flow<List<AppTransaction>> = txnDao.getAllTransactions()
    fun getAllTransactions(userId: Long): Flow<List<AppTransaction>> = txnDao.getTransactionsByUser(userId)
    
    fun getRecentTransactions(userId: Long, limit: Int = 10): Flow<List<AppTransaction>> = 
        txnDao.getRecentTransactions(userId, limit)

    fun getTransactionsByMonth(userId: Long, month: Int, year: Int): Flow<List<AppTransaction>> {
        val (start, end) = getMonthRange(month, year)
        return txnDao.getTransactionsByRange(userId, start, end)
    }

    suspend fun isDuplicateSms(rawSms: String) = txnDao.findBySmsContent(rawSms) != null
    suspend fun isDuplicate(rawSms: String) = isDuplicateSms(rawSms)

    suspend fun isDuplicateReference(smsReference: String?): Boolean {
        if (smsReference == null) return false
        return txnDao.findBySmsReference(smsReference) != null
    }

    suspend fun getSpentForCategory(userId: Long, categoryId: Long, month: Int, year: Int): Double {
        val (start, end) = getMonthRange(month, year)
        return txnDao.getSpentForCategoryMonth(userId, categoryId, start, end) ?: 0.0
    }

    fun getOverallBalance(userId: Long): Flow<Double> {
        return combine(
            txnDao.getOverallIncome(userId),
            txnDao.getOverallExpense(userId)
        ) { income, expense -> (income ?: 0.0) - (expense ?: 0.0) }
    }

    fun getOverallIncome(userId: Long): Flow<Double?> = txnDao.getOverallIncome(userId)
    fun getOverallExpense(userId: Long): Flow<Double?> = txnDao.getOverallExpense(userId)

    fun getLatestMpesaBalance(userId: Long): Flow<Double?> = txnDao.getLatestAnyBalance(userId)

    fun getMerchantSummaries(userId: Long) = txnDao.getMerchantSummaries(userId)

    /**
     * Updates a transaction's category and LEARN this pattern for future/past transactions.
     */
    suspend fun recategorizeMerchant(userId: Long, merchant: String, newCategory: Category) {
        if (merchant.isBlank()) return
        
        // 1. Save the mapping for future imports
        categoryMapDao.insert(CategoryMap(
            userId = userId,
            merchant = merchant,
            categoryId = newCategory.id,
            categoryName = newCategory.name
        ))

        // 2. Update all existing transactions from this merchant
        val transactions = txnDao.getTransactionsByMerchant(userId, merchant)
        val updated = transactions.map { it.copy(
            categoryId = newCategory.id,
            category = newCategory.name
        )}
        txnDao.insertAll(updated)
    }

    // ── Categories ────────────────────────────────────────────────────────────
    fun getAllCategories(): Flow<List<Category>> = categoryDao.getAllCategories()
    suspend fun getCategoryByName(name: String) = categoryDao.getCategoryByName(name)
    suspend fun addCategory(category: Category) = categoryDao.insert(category)

    suspend fun getMapForMerchant(userId: Long, merchant: String) = 
        categoryMapDao.getMapForMerchant(userId, merchant)

    // ── Budgets ───────────────────────────────────────────────────────────────
    suspend fun setBudget(budget: Budget) = budgetDao.upsert(budget)
    suspend fun deleteBudget(budget: Budget) = budgetDao.delete(budget)

    fun getBudgetsForMonth(month: Int, year: Int): Flow<List<Budget>> {
        return budgetDao.getBudgetsByMonth(month, year)
    }
    
    fun getBudgetsByMonth(userId: Long, month: Int, year: Int): Flow<List<Budget>> {
        return budgetDao.getBudgetsByUserMonth(userId, month, year)
    }

    // ── Assets & Liabilities (Net Worth) ──────────────────────────────────────
    fun getAssets(userId: Long) = assetDao.getAssets(userId)
    fun getLiabilities(userId: Long) = liabilityDao.getLiabilities(userId)
    
    fun getNetWorth(userId: Long): Flow<Double> {
        return combine(assetDao.getAssets(userId), liabilityDao.getLiabilities(userId)) { assets, liabilities ->
            assets.sumOf { it.value } - liabilities.sumOf { it.amount }
        }
    }

    // ── Goals ────────────────────────────────────────────────────────────────
    fun getGoals(userId: Long) = goalDao.getGoals(userId)
    suspend fun addGoal(goal: Goal) = goalDao.insert(goal)
    suspend fun updateGoal(goal: Goal) = goalDao.update(goal)
    suspend fun deleteGoal(goal: Goal) = goalDao.delete(goal)

    // ── Bills ────────────────────────────────────────────────────────────────
    fun getBills(userId: Long) = billDao.getBills(userId)
    suspend fun addBill(bill: Bill) = billDao.insert(bill)
    suspend fun updateBill(bill: Bill) = billDao.update(bill)
    suspend fun deleteBill(bill: Bill) = billDao.delete(bill)
    suspend fun getUpcomingBills(userId: Long, timestamp: Long) = billDao.getUpcomingBills(userId, timestamp)

    // ── Notifications ────────────────────────────────────────────────────────
    fun getNotifications(userId: Long) = notificationLogDao.getNotifications(userId)
    fun getUnreadCount(userId: Long) = notificationLogDao.getUnreadCount(userId)
    suspend fun markRead(id: Long) = notificationLogDao.markRead(id)
    suspend fun markAllRead(userId: Long) = notificationLogDao.markAllRead(userId)

    // ── Chamas ───────────────────────────────────────────────────────────────
    fun getAllChamas() = chamaDao.getAllChamas()
    fun getUserChamas(userId: Long) = chamaDao.getUserChamas(userId)
    fun getUserContributions(userId: Long) = chamaDao.getUserContributions(userId)
    suspend fun createChama(chama: Chama) = chamaDao.insertChama(chama)
    suspend fun joinChama(member: ChamaMember) = chamaDao.insertMember(member)
    suspend fun addContribution(contribution: ChamaContribution) = chamaDao.insertContribution(contribution)

    // ── Insights ──────────────────────────────────────────────────────────────
    fun getMonthlyInsightFlow(userId: Long, month: Int, year: Int, isSynced: Boolean? = null): Flow<MonthlyInsight> {
        val (start, end) = getMonthRange(month, year)
        
        return txnDao.getTransactionsByRange(userId, start, end).map { allTxns ->
            val txns = if (isSynced == null) allTxns else allTxns.filter { it.isSynced == isSynced }
            val income = txns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
            val expense = txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            val topCat = txns.filter { it.type == TransactionType.EXPENSE }
                .groupBy { it.category }
                .maxByOrNull { it.value.sumOf { t -> t.amount } }?.key ?: "N/A"

             MonthlyInsight(
                totalIncome = income,
                totalExpense = expense,
                netBalance = income - expense,
                topCategory = topCat,
                savingsRate = if (income > 0) ((income - expense) / income * 100) else 0.0,
                month = month,
                year = year
            )
        }
    }

    fun getTransactionDateRange(userId: Long): Flow<Pair<Long, Long>?> {
        return txnDao.getTransactionsByUser(userId).map { txns ->
            if (txns.isEmpty()) null
            else Pair(txns.minOf { it.date }, txns.maxOf { it.date })
        }
    }

    fun getTransactionsByRange(userId: Long, start: Long, end: Long): Flow<List<AppTransaction>> {
        return txnDao.getTransactionsByRange(userId, start, end)
    }

    fun getMonthlyTrends(userId: Long): Flow<List<MonthlyTrend>> {
        return txnDao.getAllTransactions().map { allTxns ->
            allTxns.groupBy { 
                val cal = Calendar.getInstance().apply { timeInMillis = it.date }
                "${cal.get(Calendar.YEAR)}-${String.format("%02d", cal.get(Calendar.MONTH) + 1)}"
            }.map { (monthStr, list) ->
                MonthlyTrend(
                    month = monthStr,
                    income = list.filter { it.type == TransactionType.INCOME }.sumOf { it.amount },
                    expense = list.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
                )
            }.sortedBy { it.month }.takeLast(6)
        }
    }

    fun getDailyTrends(userId: Long, start: Long, end: Long): Flow<List<DailyTrend>> {
        return txnDao.getTransactionsByRange(userId, start, end).map { txns ->
            val dailyMap = mutableMapOf<Long, MutableList<AppTransaction>>()
            txns.forEach { t ->
                val cal = Calendar.getInstance()
                cal.timeInMillis = t.date
                cal.set(Calendar.HOUR_OF_DAY, 0)
                cal.set(Calendar.MINUTE, 0)
                cal.set(Calendar.SECOND, 0)
                cal.set(Calendar.MILLISECOND, 0)
                val dayStart = cal.timeInMillis
                dailyMap.getOrPut(dayStart) { mutableListOf() }.add(t)
            }
            
            val dateFormat = SimpleDateFormat("d/M", Locale.getDefault())
            dailyMap.keys.sorted().map { dayStart ->
                val list = dailyMap[dayStart]!!
                DailyTrend(
                    date = dateFormat.format(Date(dayStart)),
                    income = list.filter { it.type == TransactionType.INCOME }.sumOf { it.amount },
                    expense = list.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
                )
            }
        }
    }

    private fun getMonthRange(month: Int, year: Int): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.set(Calendar.YEAR, year)
        cal.set(Calendar.MONTH, month - 1)
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val start = cal.timeInMillis
        
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        val end = cal.timeInMillis
        
        return Pair(start, end)
    }
}
