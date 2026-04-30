package com.financetracker.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.sms.SmsParser
import com.financetracker.utils.PrefsManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SmsDebugActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tv = TextView(this).apply {
            setPadding(24, 24, 24, 24)
            textSize = 12f
            setTextIsSelectable(true)
            text = "Running SMS diagnostics...\n"
        }
        val sv = ScrollView(this)
        sv.addView(tv)
        setContentView(sv)

        lifecycleScope.launch {
            val result = runDiagnostics()
            tv.text = result
        }
    }

    private suspend fun runDiagnostics(): String = withContext(Dispatchers.IO) {
        val sb = StringBuilder()
        fun log(s: String) { sb.appendLine(s); android.util.Log.d("SmsDebug", s) }

        log("===== SMS DIAGNOSTICS =====")
        log("")

        // 1. User
        val prefs = PrefsManager(applicationContext)
        val userId = prefs.getCurrentUserId()
        log("1. userId = $userId  ${if (userId == -1L) "❌ NOT LOGGED IN" else "✅"}")

        // 2. Permission
        val hasPerm = checkSelfPermission(android.Manifest.permission.READ_SMS) ==
                android.content.pm.PackageManager.PERMISSION_GRANTED
        log("2. READ_SMS permission = $hasPerm  ${if (!hasPerm) "❌" else "✅"}")

        // 3. lastSmsId
        val sp = getSharedPreferences("sms_prefs", Context.MODE_PRIVATE)
        val lastId = sp.getLong("last_imported_sms_id", 0L)
        log("3. lastSmsId = $lastId")

        // 4. Total SMS in inbox (no filter)
        val cursor = contentResolver.query(
            Telephony.Sms.Inbox.CONTENT_URI,
            arrayOf(Telephony.Sms._ID, Telephony.Sms.ADDRESS, Telephony.Sms.BODY, Telephony.Sms.DATE),
            null, null, "${Telephony.Sms.DATE} DESC"
        )
        val totalSms = cursor?.count ?: -1
        log("4. Total SMS in inbox = $totalSms  ${if (totalSms == 0) "❌ EMPTY" else if (totalSms == -1) "❌ CURSOR NULL" else "✅"}")
        log("")

        if (cursor != null && cursor.moveToFirst()) {
            val parser = SmsParser(applicationContext)
            // 5. Show first 5 SMS senders
            log("5. First 5 SMS senders:")
            var i = 0
            do {
                val addr = cursor.getString(cursor.getColumnIndexOrThrow(Telephony.Sms.ADDRESS)) ?: "null"
                val body = cursor.getString(cursor.getColumnIndexOrThrow(Telephony.Sms.BODY)) ?: ""
                log("   [$i] from=$addr | ${body.take(60)}")
                i++
            } while (cursor.moveToNext() && i < 5)
            log("")

            // 6. Scan ALL for financial messages
            log("6. Financial SMS scan (all inbox):")
            cursor.moveToFirst()
            var financialCount = 0
            var parsedCount = 0
            var noMatchCount = 0
            do {
                val addr = cursor.getString(cursor.getColumnIndexOrThrow(Telephony.Sms.ADDRESS)) ?: ""
                val body = cursor.getString(cursor.getColumnIndexOrThrow(Telephony.Sms.BODY)) ?: ""
                val smsId = cursor.getLong(cursor.getColumnIndexOrThrow(Telephony.Sms._ID))
                val date = cursor.getLong(cursor.getColumnIndexOrThrow(Telephony.Sms.DATE))

                val isFinancial = body.contains("Ksh", true) || body.contains("KES", true)
                        || body.contains("M-PESA", true) || body.contains("Equity", true)
                        || body.contains("KCB", true) || body.contains("Airtel Money", true)

                if (isFinancial) {
                    financialCount++
                    val parsed = parser.parse(addr, body, date, smsId)
                    if (parsed != null) {
                        parsedCount++
                        if (parsedCount <= 5) {
                            log("   ✅ PARSED: ${parsed.type} Ksh${parsed.amount} | ${parsed.description}")
                        }
                    } else {
                        noMatchCount++
                        if (noMatchCount <= 3) {
                            log("   ❌ NO MATCH: from=$addr")
                            log("      body=${body.take(100)}")
                        }
                    }
                }
            } while (cursor.moveToNext())

            log("")
            log("   Financial SMS found : $financialCount")
            log("   Parsed successfully : $parsedCount")
            log("   No regex match      : $noMatchCount")
            cursor.close()
        } else {
            cursor?.close()
        }

        log("")

        // 7. Database categories
        val db = AppDatabase.getInstance(applicationContext)
        val categories = db.categoryDao().getAllCategories().first()
        log("7. Categories in DB = ${categories.size}  ${if (categories.isEmpty()) "❌ EMPTY - this will block all imports" else "✅"}")
        if (categories.isNotEmpty()) {
            categories.take(5).forEach { log("   - ${it.name}") }
        }

        log("")
        log("===== END DIAGNOSTICS =====")
        sb.toString()
    }

    companion object {
        fun start(context: Context) = context.startActivity(
            Intent(context, SmsDebugActivity::class.java)
        )
    }
}
