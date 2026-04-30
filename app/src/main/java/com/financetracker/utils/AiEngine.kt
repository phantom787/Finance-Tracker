package com.financetracker.utils

import android.content.Context
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.*
import kotlinx.coroutines.flow.first
import java.util.*

class AiEngine(private val context: Context) {

    private val db = AppDatabase.getInstance(context)
    private val txnDao = db.transactionDao()
    private val budgetDao = db.budgetDao()
    private val notificationDao = db.notificationLogDao()

    /**
     * Predictive Spending Alerts & Anomaly Detection
     */
    suspend fun analyzeSpending(userId: Long, newTxn: AppTransaction) {
        if (newTxn.type != TransactionType.EXPENSE) return

        val now = Calendar.getInstance()
        val month = now.get(Calendar.MONTH) + 1
        val year = now.get(Calendar.YEAR)

        // 1. ANOMALY DETECTION
        val thirtyDaysAgo = System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000)
        val history = txnDao.getTransactionsByCategorySince(userId, newTxn.category, thirtyDaysAgo)
        
        if (history.size >= 3) {
            val avg = history.map { it.amount }.average()
            if (newTxn.amount > avg * 2.5) {
                createNotification(
                    userId,
                    "⚠️ Unusual Spending Detected",
                    "Your recent ${newTxn.amount} KES spent on ${newTxn.category} is significantly higher than your average."
                )
            }
        }

        // 2. PREDICTIVE BUDGET ALERT
        val category = db.categoryDao().getCategoryByName(newTxn.category)
        if (category != null) {
            val budget = budgetDao.getBudget(category.id, month, year)
            if (budget != null) {
                val cal = Calendar.getInstance()
                val dayOfMonth = cal.get(Calendar.DAY_OF_MONTH)
                val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
                
                val startOfMonth = cal.apply { set(Calendar.DAY_OF_MONTH, 1) }.timeInMillis
                val currentSpent = txnDao.getSpentForCategoryMonth(userId, category.id, startOfMonth, System.currentTimeMillis()) ?: 0.0
                
                val burnRate = currentSpent / dayOfMonth
                val predictedTotal = burnRate * daysInMonth
                
                if (predictedTotal > budget.limitAmount && currentSpent < budget.limitAmount) {
                    val percentOver = ((predictedTotal - budget.limitAmount) / budget.limitAmount * 100).toInt()
                    createNotification(
                        userId,
                        "📉 Budget Forecast Alert",
                        "Based on your current spending pace, you're projected to exceed your ${category.name} budget by $percentOver% this month."
                    )
                }
            }
        }
        
        // 3. LOW BALANCE ALERT
        newTxn.balanceAfter?.let { balance ->
            if (balance < 1000.0) {
                 createNotification(
                    userId,
                    "🚨 Low Balance Warning",
                    "Your M-PESA balance has dropped to KES ${String.format(Locale.getDefault(), "%,.2f", balance)}. Plan your next moves wisely!"
                )
            }
        }
    }

    /**
     * AI Insights & Financial Advisory
     */
    suspend fun getFinancialAdvice(userId: Long): List<String> {
        val insights = mutableListOf<String>()
        val cal = Calendar.getInstance()
        val (start, end) = getMonthRange(cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR))
        
        val txns = txnDao.getTransactionsByRangeOnce(userId, start, end)
        val income = txns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val expense = txns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        
        // Savings Rate Insight
        if (income > 0) {
            val rate = (income - expense) / income
            if (rate < 0.2) insights.add("💡 Your savings rate is ${String.format(Locale.getDefault(), "%.1f", rate * 100)}%. In Kenya, the 50/30/20 rule is tough but try to hit 15% to buffer against emergencies.")
        }

        // M-Shwari Savings Insight
        val mshwariSavings = txns.filter { it.merchant == "M-Shwari" && it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        if (mshwariSavings > 0) {
            insights.add("💰 Great job! You've moved KES ${String.format(Locale.getDefault(), "%,.0f", mshwariSavings)} to M-Shwari this month. Keeping savings separate from your main wallet reduces impulsive spending.")
        } else {
            insights.add("🏦 Tip: Consider moving a small portion of your income to M-Shwari lock savings to earn interest and build an emergency fund.")
        }

        // Pochi la Biashara (Side Hustle) Insight
        val pochiIncome = txns.filter { it.merchant == "Pochi la Biashara" && it.type == TransactionType.INCOME }.sumOf { it.amount }
        if (pochiIncome > 0) {
            insights.add("📈 Side Hustle Alert: You've received KES ${String.format(Locale.getDefault(), "%,.0f", pochiIncome)} via Pochi la Biashara. Tracking this separately can help you see if your business is growing.")
        }

        // Chama Insight
        val chamaContributions = db.chamaDao().getUserContributions(userId).first()
        if (chamaContributions.isEmpty()) {
            insights.add("🇰🇪 Chama Tip: You're not in a Chama. Joining one could help you access 'Merry-go-round' funds for big purchases without high-interest loans.")
        } else {
            val totalChama = chamaContributions.sumOf { it.amount }
            insights.add("📈 Chama Health: You've contributed KES ${String.format(Locale.getDefault(), "%,.0f", totalChama)} this month. This is great for social capital.")
        }

        // M-Pesa Cost Insight
        val mpesaFees = txns.sumOf { it.transactionCost ?: 0.0 }
        if (mpesaFees > 500) {
            insights.add("💸 Fee Alert: You spent KES ${String.format(Locale.getDefault(), "%,.0f", mpesaFees)} on M-Pesa fees this month. Try to use 'Buy Goods' or 'Paybill' directly to avoid withdrawal fees.")
        }

        return insights
    }

    suspend fun processNaturalLanguageQuery(userId: Long, query: String): String {
        val q = query.lowercase()
        
        return when {
            q.contains("mshwari") || q.contains("m-shwari") -> {
                val mshwariTxns = txnDao.getTransactionsByMerchant(userId, "M-Shwari")
                val totalSaved = mshwariTxns.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
                val totalWithdrawn = mshwariTxns.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
                "You have saved ${CurrencyFormatter.format(totalSaved)} in M-Shwari and withdrawn ${CurrencyFormatter.format(totalWithdrawn)}."
            }
            q.contains("pochi") -> {
                val startOfMonth = Calendar.getInstance().apply { set(Calendar.DAY_OF_MONTH, 1) }.timeInMillis
                val txns = txnDao.getTransactionsByRangeOnce(userId, startOfMonth, System.currentTimeMillis())
                val pochiTotal = txns.filter { it.merchant == "Pochi la Biashara" && it.type == TransactionType.INCOME }.sumOf { it.amount }
                "You have received ${CurrencyFormatter.format(pochiTotal)} into your Pochi la Biashara account this month."
            }
            q.contains("spent on") || q.contains("how much") -> {
                val category = detectCategory(q)
                val timeframe = detectTimeframe(q)
                val (start, end) = timeframe
                
                if (category != null) {
                    val catObj = db.categoryDao().getCategoryByName(category)
                    val amount = if (catObj != null) {
                        txnDao.getSpentForCategoryMonth(userId, catObj.id, start, end) ?: 0.0
                    } else 0.0
                    "You spent ${CurrencyFormatter.format(amount)} on $category ${timeframeLabel(q)}."
                } else {
                    val total = txnDao.getTotalExpense(userId, start, end) ?: 0.0
                    "Your total spending ${timeframeLabel(q)} was ${CurrencyFormatter.format(total)}."
                }
            }
            q.contains("balance") -> {
                val latestBalance = txnDao.getLatestAnyBalance(userId).first()
                if (latestBalance != null) {
                    "Your latest M-PESA balance according to your SMS is ${CurrencyFormatter.format(latestBalance)}."
                } else {
                    val income = txnDao.getOverallIncome(userId).first() ?: 0.0
                    val expense = txnDao.getOverallExpense(userId).first() ?: 0.0
                    "Your current calculated net balance is ${CurrencyFormatter.format(income - expense)}."
                }
            }
            else -> "I'm your Kenyan financial buddy! Ask me about your M-Shwari savings, Pochi income, or M-Pesa fees."
        }
    }

    private fun detectCategory(q: String): String? {
        val categories = listOf("Food & Dining", "Groceries", "Transport", "Utilities", "Shopping", "Entertainment", "Health")
        return categories.find { q.contains(it.lowercase()) || (it == "Food & Dining" && q.contains("food")) }
    }

    private fun detectTimeframe(q: String): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        return when {
            q.contains("last month") -> {
                cal.add(Calendar.MONTH, -1)
                getMonthRange(cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR))
            }
            q.contains("this week") -> {
                cal.set(Calendar.DAY_OF_WEEK, cal.firstDayOfWeek)
                Pair(cal.timeInMillis, System.currentTimeMillis())
            }
            else -> getMonthRange(cal.get(Calendar.MONTH) + 1, cal.get(Calendar.YEAR))
        }
    }

    private fun timeframeLabel(q: String) = when {
        q.contains("last month") -> "last month"
        q.contains("this week") -> "this week"
        else -> "this month"
    }

    private fun getMonthRange(month: Int, year: Int): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.set(year, month - 1, 1, 0, 0, 0)
        val start = cal.timeInMillis
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        val end = cal.timeInMillis
        return Pair(start, end)
    }

    private suspend fun createNotification(userId: Long, title: String, message: String) {
        notificationDao.insert(NotificationLog(
            userId = userId,
            title = title,
            message = message,
            type = "AI_ALERT"
        ))
    }
}
