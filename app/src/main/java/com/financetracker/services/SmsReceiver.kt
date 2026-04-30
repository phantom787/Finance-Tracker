package com.financetracker.services

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log
import com.financetracker.FinanceApp
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.database.CategoryInitializer
import com.financetracker.data.models.AppTransaction
import com.financetracker.utils.SmsParser
import com.financetracker.utils.AiEngine
import com.financetracker.utils.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SmsReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return

        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent) ?: return
        val app = (context.applicationContext as FinanceApp)
        val repo = app.repository
        val prefs = app.prefs
        val db = AppDatabase.getInstance(context)
        val aiEngine = AiEngine(context)

        CoroutineScope(Dispatchers.IO).launch {
            val userId = prefs.getCurrentUserId()
            if (userId == -1L) return@launch

            val categoryDao = db.categoryDao()
            val categoryMap = CategoryInitializer.ensureCategories(categoryDao)
            val otherCategoryId = categoryMap["Other"] ?: categoryDao.getDefaultCategory()?.id

            for (sms in messages) {
                val sender = sms.originatingAddress ?: continue
                val body = sms.messageBody ?: continue
                val timestamp = sms.timestampMillis

                if (!SmsParser.isFinancialSms(sender, body)) continue

                val parsed = SmsParser.parse(body, sender, timestamp, -1L) ?: continue

                if (repo.isDuplicateReference(parsed.reference) || repo.isDuplicateSms(body)) {
                    continue
                }

                val categoryId = categoryMap[parsed.category] ?: otherCategoryId

                val transaction = AppTransaction(
                    userId = userId,
                    categoryId = categoryId,
                    category = parsed.category,
                    amount = parsed.amount,
                    type = parsed.type,
                    description = body,
                    merchant = parsed.merchant,
                    date = parsed.date,
                    source = parsed.source,
                    smsReference = parsed.reference,
                    isAutoImported = true,
                    rawSms = body,
                    isSynced = false,
                    balanceAfter = parsed.balanceAfter,
                    transactionCost = parsed.transactionCost,
                    isPersonTransfer = parsed.isPersonTransfer
                )

                repo.insertTransaction(transaction)
                Log.i("SmsReceiver", "Saved transaction: ${transaction.amount}")

                aiEngine.analyzeSpending(userId, transaction)
                
                if (parsed.amount == 0.0 && parsed.balanceAfter != null) {
                    NotificationHelper.showTransactionNotification(
                        context,
                        "Balance Update",
                        "Your current ${parsed.merchant} balance is Ksh ${parsed.balanceAfter}"
                    )
                } else {
                    NotificationHelper.showTransactionNotification(
                        context,
                        "New Transaction: ${parsed.category}",
                        "Ksh ${parsed.amount} ${if (parsed.type == com.financetracker.data.models.TransactionType.INCOME) "received from" else "paid to"} ${parsed.merchant}"
                    )
                }
            }
        }
    }
}
