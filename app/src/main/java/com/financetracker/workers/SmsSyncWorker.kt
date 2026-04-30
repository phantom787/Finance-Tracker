package com.financetracker.workers

import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.financetracker.FinanceApp
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.database.CategoryInitializer
import com.financetracker.data.models.AppTransaction
import com.financetracker.utils.SmsParser

class SmsSyncWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {

    companion object {
        const val WORK_NAME = "sms_sync_worker"
        private const val TAG = "SmsSyncWorker"
        // How far back to look (30 days)
        private const val LOOKBACK_MS = 30L * 24 * 60 * 60 * 1000
    }

    override suspend fun doWork(): Result {
        val app = (applicationContext as FinanceApp)
        val repo = app.repository
        val userId = app.prefs.getCurrentUserId()

        if (userId == -1L) return Result.success()

        return try {
            val db = AppDatabase.getInstance(applicationContext)
            val txnDao = db.transactionDao()
            
            // 1. CLEANUP: Delete all existing invalid transactions from the DB
            Log.d(TAG, "Starting cleanup of invalid transactions...")
            txnDao.cleanupInvalidTransactions()

            val categoryDao = db.categoryDao()
            val categoryMap = CategoryInitializer.ensureCategories(categoryDao)
            val otherCategoryId = categoryMap["Other"] ?: categoryDao.getDefaultCategory()?.id

            val cutoff = System.currentTimeMillis() - LOOKBACK_MS
            val uri = Uri.parse("content://sms/inbox")
            
            val projection = arrayOf("address", "body", "date")

            val cursor: Cursor? = applicationContext.contentResolver.query(
                uri,
                projection,
                "date > ?",
                arrayOf(cutoff.toString()),
                "date DESC"
            )

            cursor?.use { c ->
                val addrCol = c.getColumnIndex("address")
                val bodyCol = c.getColumnIndex("body")
                val dateCol = c.getColumnIndex("date")

                if (addrCol == -1 || bodyCol == -1 || dateCol == -1) {
                    return Result.failure()
                }

                while (c.moveToNext()) {
                    val sender = c.getString(addrCol) ?: continue
                    val body   = c.getString(bodyCol) ?: continue
                    val date   = c.getLong(dateCol)

                    if (!SmsParser.isFinancialSms(sender, body)) continue

                    val parsed = SmsParser.parse(body, sender, date, -1L) ?: continue

                    if (!repo.isDuplicateReference(parsed.reference) && !repo.isDuplicateSms(body)) {
                        val categoryId = categoryMap[parsed.category] ?: otherCategoryId
                        val transaction = AppTransaction(
                            userId = userId,
                            categoryId = categoryId,
                            category = parsed.category,
                            amount = parsed.amount,
                            type = parsed.type,
                            description = body,
                            merchant = parsed.merchant,
                            smsSender = sender,
                            date = parsed.date,
                            source = parsed.source,
                            reference = parsed.reference,
                            smsReference = parsed.reference,
                            isAutoImported = true,
                            rawSms = body,
                            isSynced = true,
                            balanceAfter = parsed.balanceAfter,
                            transactionCost = parsed.transactionCost,
                            isPersonTransfer = parsed.isPersonTransfer
                        )
                        repo.insertTransaction(transaction)
                        Log.d(TAG, "Synced: ${transaction.amount} ${transaction.category}")
                    }
                }
            }

            Result.success()
        } catch (e: SecurityException) {
            Log.w(TAG, "No SMS permission: ${e.message}")
            Result.failure()
        } catch (e: Exception) {
            Log.e(TAG, "Worker failed: ${e.message}", e)
            Result.retry()
        }
    }
}
