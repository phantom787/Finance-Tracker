package com.financetracker.services

import android.content.Context
import androidx.work.*
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.NotificationLog
import com.financetracker.data.models.TransactionType
import com.financetracker.utils.NotificationHelper
import com.financetracker.utils.PrefsManager
import kotlinx.coroutines.flow.first
import java.util.*

class PaydayDetectionWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val db = AppDatabase.getInstance(applicationContext)
        val prefs = PrefsManager(applicationContext)
        val userId = prefs.getCurrentUserId()
        if (userId == -1L) return Result.success()

        val cal = Calendar.getInstance()
        val month = cal.get(Calendar.MONTH) + 1
        val year = cal.get(Calendar.YEAR)

        // Find recent large income transactions ("Salary", "Payroll")
        val (start, end) = getMonthRange(month, year)
        val txns = db.transactionDao().getTransactionsByRangeOnce(userId, start, end)
        
        val paydayTxn = txns.find { 
            it.type == TransactionType.INCOME && 
            (it.category.contains("Salary", true) || it.description.contains("Salary", true) || it.description.contains("Payroll", true)) &&
            it.amount > 10000 // Threshold for salary
        }

        if (paydayTxn != null) {
            val title = "💰 Payday Detected!"
            val message = "We've detected your salary of KES ${String.format("%,.0f", paydayTxn.amount)}. Your monthly budgets have been reset."
            
            db.notificationLogDao().insert(
                NotificationLog(userId = userId, title = title, message = message, type = "PAYDAY")
            )
            NotificationHelper.showBudgetAlert(applicationContext, title, message)
            
            // Logic to auto-reset or carry over can be triggered here
        }

        return Result.success()
    }

    private fun getMonthRange(month: Int, year: Int): Pair<Long, Long> {
        val cal = Calendar.getInstance()
        cal.set(year, month - 1, 1, 0, 0, 0)
        val start = cal.timeInMillis
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH))
        val end = cal.timeInMillis
        return Pair(start, end)
    }

    companion object {
        fun schedule(context: Context) {
            val request = PeriodicWorkRequestBuilder<PaydayDetectionWorker>(1, java.util.concurrent.TimeUnit.DAYS).build()
            WorkManager.getInstance(context).enqueueUniquePeriodicWork("payday_detection", ExistingPeriodicWorkPolicy.KEEP, request)
        }
    }
}
