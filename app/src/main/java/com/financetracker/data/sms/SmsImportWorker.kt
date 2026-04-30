package com.financetracker.data.sms

import android.content.Context
import android.util.Log
import androidx.work.*
import com.financetracker.data.database.AppDatabase
import java.util.concurrent.TimeUnit

class SmsImportWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    companion object {
        private const val TAG = "SmsImportWorker"
        const val WORK_NAME = "sms_import_work"

        /**
         * Schedule a recurring background sync every 15 minutes.
         * Uses KEEP policy so if work is already scheduled it won't be replaced.
         * Call this once from Application.onCreate() or after SMS permission is granted.
         */
        fun schedule(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.NOT_REQUIRED) // Works offline — reads local SMS
                .build()

            val request = PeriodicWorkRequestBuilder<SmsImportWorker>(
                15, TimeUnit.MINUTES
            )
                .setConstraints(constraints)
                .setBackoffCriteria(BackoffPolicy.LINEAR, 5, TimeUnit.MINUTES)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                request
            )
            Log.d(TAG, "Periodic SMS import worker scheduled (every 15 min)")
        }

        /**
         * Run a one-time immediate import.
         * Use this on first launch (after permission granted) or when user taps "Sync Now".
         */
        fun runOnce(context: Context) {
            val request = OneTimeWorkRequestBuilder<SmsImportWorker>()
                .setInputData(workDataOf("mode" to "once"))
                .build()
            WorkManager.getInstance(context).enqueue(request)
            Log.d(TAG, "One-time SMS import worker enqueued")
        }
    }

    override suspend fun doWork(): Result {
        return try {
            val db = AppDatabase.getInstance(applicationContext)
            val user = db.userDao().getFirstUser() ?: run {
                Log.d(TAG, "No user found — skipping SMS import")
                return Result.success()
            }

            val importer = SmsDirectImporter(applicationContext)
            val mode = inputData.getString("mode")

            val count = if (mode == "once") {
                // First launch: import last 30 days, set the timestamp baseline
                Log.d(TAG, "Running first-time 30-day import for user ${user.id}")
                importer.importLastMessages(user.id, days = 30)
            } else {
                // Background periodic run: only fetch new messages since last import
                Log.d(TAG, "Running incremental import for user ${user.id}")
                importer.importNewMessages(user.id)
            }

            Log.d(TAG, "Import complete — $count new transactions added")
            // Pass the count back so observers (e.g. UI, notifications) can react
            Result.success(workDataOf("new_transactions" to count))

        } catch (e: Exception) {
            Log.e(TAG, "SMS import failed: ${e.message}", e)
            // Retry with backoff on failure (network, DB, or permission issues)
            Result.retry()
        }
    }
}