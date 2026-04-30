package com.financetracker.services

import android.content.Context
import androidx.work.*
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.AlertType
import com.financetracker.data.models.NotificationLog
import com.financetracker.data.models.SpendingAlert
import com.financetracker.utils.NotificationHelper
import com.financetracker.utils.PrefsManager
import kotlinx.coroutines.flow.first
import java.util.Calendar
import java.util.concurrent.TimeUnit

class BudgetAlertWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            checkBudgets()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private suspend fun checkBudgets() {
        val db = AppDatabase.getInstance(applicationContext)
        val prefs = PrefsManager(applicationContext)
        val userId = prefs.getCurrentUserId()
        if (userId == -1L) return

        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val year = cal.get(Calendar.YEAR)
        
        // Calculate month range in milliseconds
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val startMs = cal.timeInMillis

        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        val endMs = cal.timeInMillis

        val budgets = db.budgetDao().getByMonth(userId, month, year).first()
        val categories = db.categoryDao().getAll().first()

        for (budget in budgets) {
            val spent = db.transactionDao()
                .getSpentForCategoryMonth(userId, budget.categoryId, startMs, endMs) ?: 0.0

            val category = categories.find { it.id == budget.categoryId } ?: continue
            val percentage = if (budget.limitAmount > 0) spent / budget.limitAmount else 0.0

            // OVER BUDGET
            if (spent > budget.limitAmount && budget.limitAmount > 0) {
                val alert = SpendingAlert(
                    categoryName = category.name,
                    spent = spent,
                    budget = budget.limitAmount,
                    percentage = percentage * 100,
                    alertType = AlertType.OVER_BUDGET
                )
                sendAlert(userId, alert, db)
            }
            // NEAR BUDGET (>= threshold)
            else if (percentage >= budget.alertThreshold && budget.limitAmount > 0) {
                val alert = SpendingAlert(
                    categoryName = category.name,
                    spent = spent,
                    budget = budget.limitAmount,
                    percentage = percentage * 100,
                    alertType = AlertType.NEAR_BUDGET
                )
                sendAlert(userId, alert, db)
            }

            // UNDER CRUCIAL (if crucial category with minSpend and spent < min)
            if (budget.isCrucial && budget.minSpendAmount > 0 && spent < budget.minSpendAmount) {
                val alert = SpendingAlert(
                    categoryName = category.name,
                    spent = spent,
                    budget = budget.minSpendAmount,
                    percentage = (spent / budget.minSpendAmount) * 100,
                    alertType = AlertType.UNDER_CRUCIAL
                )
                sendAlert(userId, alert, db)
            }
        }
    }

    private suspend fun sendAlert(
        userId: Long,
        alert: SpendingAlert,
        db: AppDatabase
    ) {
        val (title, message, icon) = when (alert.alertType) {
            AlertType.OVER_BUDGET -> Triple(
                "🚨 Budget Exceeded!",
                "You've spent KES ${String.format("%.0f", alert.spent)} on ${alert.categoryName} " +
                "(${String.format("%.0f", alert.percentage)}% of budget). Limit: KES ${String.format("%.0f", alert.budget)}",
                "OVERSPEND"
            )
            AlertType.NEAR_BUDGET -> Triple(
                "⚠️ Budget Warning",
                "${alert.categoryName}: ${String.format("%.0f", alert.percentage)}% used. " +
                "KES ${String.format("%.0f", alert.budget - alert.spent)} remaining.",
                "OVERSPEND"
            )
            AlertType.UNDER_CRUCIAL -> Triple(
                "💡 Low Spending Alert",
                "You've spent less than recommended on ${alert.categoryName}. " +
                "Consider allocating KES ${String.format("%.0f", alert.budget - alert.spent)} more for your wellbeing.",
                "UNDERSPEND"
            )
        }

        // Log to DB
        db.notificationLogDao().insert(
            NotificationLog(
                userId = userId,
                title = title,
                message = message,
                type = icon
            )
        )

        // System notification
        NotificationHelper.showBudgetAlert(
            context = applicationContext,
            title = title,
            message = message
        )
    }

    companion object {
        private const val WORK_NAME_PERIODIC = "budget_check_periodic"
        private const val WORK_NAME_IMMEDIATE = "budget_check_immediate"

        fun schedulePeriodic(context: Context) {
            val request = PeriodicWorkRequestBuilder<BudgetAlertWorker>(6, TimeUnit.HOURS)
                .setConstraints(
                    Constraints.Builder()
                        .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                        .build()
                )
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME_PERIODIC,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
        }

        fun scheduleCheck(context: Context) {
            val request = OneTimeWorkRequestBuilder<BudgetAlertWorker>()
                .setInitialDelay(2, TimeUnit.SECONDS)
                .build()

            WorkManager.getInstance(context).enqueueUniqueWork(
                WORK_NAME_IMMEDIATE,
                ExistingWorkPolicy.REPLACE,
                request
            )
        }
    }
}
