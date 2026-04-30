package com.financetracker.data.sms

import android.content.Context
import android.provider.Telephony
import android.util.Log
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.AppTransaction
import com.financetracker.utils.SmsParser

class SmsDirectImporter(private val context: Context) {

    private val TAG = "SmsDirectImporter"

    private val prefs by lazy {
        context.getSharedPreferences("sms_import_prefs", Context.MODE_PRIVATE)
    }

    private val PREF_LAST_IMPORT_TIME = "last_sms_import_timestamp"

    suspend fun importLastMessages(userId: Long, days: Int = 3650): Int {
        val since = System.currentTimeMillis() - (days * 24L * 60 * 60 * 1000)
        val count = importMessagesSince(userId, since)
        prefs.edit().putLong(PREF_LAST_IMPORT_TIME, System.currentTimeMillis()).apply()
        return count
    }

    suspend fun importNewMessages(userId: Long): Int {
        val lastImport = prefs.getLong(PREF_LAST_IMPORT_TIME, 0L)
        val since = if (lastImport == 0L) {
            System.currentTimeMillis() - (3650 * 24L * 60 * 60 * 1000)
        } else {
            lastImport - 60_000L
        }
        val count = importMessagesSince(userId, since)
        if (count > 0) {
            prefs.edit().putLong(PREF_LAST_IMPORT_TIME, System.currentTimeMillis()).apply()
        }
        return count
    }

    private suspend fun importMessagesSince(userId: Long, since: Long): Int {
        val db = AppDatabase.getInstance(context)
        val user = db.userDao().getUserById(userId) ?: return 0

        val transactionDao = db.transactionDao()
        val categoryDao = db.categoryDao()

        val projection = arrayOf(
            Telephony.Sms.ADDRESS,
            Telephony.Sms.BODY,
            Telephony.Sms.DATE,
            Telephony.Sms._ID
        )

        val cursor = context.contentResolver.query(
            Telephony.Sms.CONTENT_URI,
            projection,
            "${Telephony.Sms.DATE} > ?",
            arrayOf(since.toString()),
            "${Telephony.Sms.DATE} ASC"
        ) ?: return 0

        var count = 0

        cursor.use { c ->
            val existingRefs = transactionDao.getAllSmsReferences(userId).toHashSet()
            val toInsert = mutableListOf<AppTransaction>()
            val defaultCategory = categoryDao.getDefaultCategory() ?: return 0

            val addrIdx = c.getColumnIndex(Telephony.Sms.ADDRESS)
            val bodyIdx = c.getColumnIndex(Telephony.Sms.BODY)
            val dateIdx = c.getColumnIndex(Telephony.Sms.DATE)
            val idIdx   = c.getColumnIndex(Telephony.Sms._ID)

            while (c.moveToNext()) {
                val address = c.getString(addrIdx) ?: continue
                val body = c.getString(bodyIdx) ?: continue
                val date = c.getLong(dateIdx)
                val smsRowId = c.getLong(idIdx)

                if (!SmsParser.isFinancialSms(address, body)) continue

                val parsed = SmsParser.parse(body, address, date, smsRowId) ?: continue
                
                if (existingRefs.contains(parsed.reference)) continue

                val categoryName = parsed.category
                val categoryId = (db.categoryDao().getCategoryByName(categoryName))?.id ?: defaultCategory.id

                toInsert.add(
                    AppTransaction(
                        userId          = userId,
                        categoryId      = categoryId,
                        category        = categoryName,
                        amount          = parsed.amount,
                        type            = parsed.type,
                        description     = body,
                        merchant        = parsed.merchant,
                        smsSender       = address,
                        date            = date,
                        source          = parsed.source,
                        rawSms          = body,
                        smsReference    = parsed.reference,
                        isAutoImported  = true,
                        balanceAfter    = parsed.balanceAfter,
                        transactionCost = parsed.transactionCost,
                        isPersonTransfer = parsed.isPersonTransfer
                    )
                )
                existingRefs.add(parsed.reference)
            }

            if (toInsert.isNotEmpty()) {
                try {
                    transactionDao.insertAll(toInsert)
                    count = toInsert.size
                } catch (e: Exception) {
                    Log.e(TAG, "Insert failed: ${e.message}")
                }
            }
        }
        return count
    }
}
