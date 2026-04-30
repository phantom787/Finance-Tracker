package com.financetracker.services

import android.content.Context
import androidx.work.*
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.AppTransaction
import com.financetracker.data.models.NotificationLog
import com.financetracker.utils.NotificationHelper
import com.financetracker.utils.PrefsManager
import kotlinx.coroutines.flow.first
import java.util.*
import java.util.concurrent.TimeUnit

class DailySummaryWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        val db = AppDatabase.getInstance(applicationContext)
        val prefs = PrefsManager(applicationContext)
        val userId = prefs.getCurrentUserId()
        if (userId == -1L) return Result.success()

        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        val startOfDay = cal.timeInMillis

        val txns = db.transactionDao().getTransactionsByRangeOnce(userId, startOfDay, System.currentTimeMillis())
        val totalSpent = txns.filter { it.type.name == "EXPENSE" }.sumOf { it.amount }
        val count = txns.size

        if (count > 0) {
            val title = "🌙 Daily Spend Summary"
            val message = "Today you spent KES ${String.format("%,.0f", totalSpent)} across $count transactions. Sleep well!"
            
            db.notificationLogDao().insert(
                NotificationLog(userId = userId, title = title, message = message, type = "SUMMARY")
            )
            NotificationHelper.showBudgetAlert(applicationContext, title, message)
        }

        return Result.success()
    }

    companion object {
        fun schedule(context: Context) {
            val cal = Calendar.getInstance()
            cal.set(Calendar.HOUR_OF_DAY, 21) // 9 PM
            cal.set(Calendar.MINUTE, 0)
            if (cal.before(Calendar.getInstance())) cal.add(Calendar.DAY_OF_MONTH, 1)

            val delay = cal.timeInMillis - System.currentTimeMillis()
            val request = PeriodicWorkRequestBuilder<DailySummaryWorker>(24, TimeUnit.HOURS)
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                "daily_summary", ExistingPeriodicWorkPolicy.KEEP, request
            )
        }
    }
}
