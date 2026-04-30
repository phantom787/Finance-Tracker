package com.financetracker.data.sms

import android.content.Context
import android.util.Log
import com.financetracker.data.models.TransactionSource
import com.financetracker.data.models.TransactionType

data class ParsedSms(
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val description: String,
    val merchant: String,
    val source: TransactionSource,
    val date: Long,
    val reference: String,
    val smsId: String,
    val smsReference: String,
    val balanceAfter: Double? = null,
    val transactionCost: Double? = null,
    val isPersonTransfer: Boolean = false
)

class SmsParser(private val context: Context) {

    private val TAG = "SmsParser"

    // Keywords for messages that should NOT be parsed as transactions
    private val IGNORE_KEYWORDS = listOf(
        "failed", 
        "insufficient funds", 
        "get rewarded", 
        "achieve your target",
        "transact within the day"
    )

    fun isFinancialSms(sender: String, body: String): Boolean {
        val s = sender.uppercase().replace("-", "").replace(" ", "")
        val b = body.trim()
        val bLower = b.lowercase()
        
        // 1. Immediate filter for known non-transactional or failed messages
        if (IGNORE_KEYWORDS.any { bLower.contains(it) }) return false
        
        // 2. Promotional filter: Messages starting with "Use the M-PESA App"
        if (bLower.startsWith("use the m-pesa app")) return false

        // Recognized Bank Senders
        val isBank = s.matches(Regex(".*(?:KCB|EQUITY|ABSA|NCBA|COOP|DTB|STANBIC|FAMILY|IMBANK|STANCHART).*", RegexOption.IGNORE_CASE))
        val isMpesaSender = s.contains("MPESA") || s.contains("SAFARICOM")
        
        // M-Pesa transaction codes are 10-character alphanumeric at the start
        val hasTxCode = b.matches(Regex("^[A-Z0-9]{10}\\b.*", RegexOption.IGNORE_CASE))
        val hasConfirmed = b.contains("Confirmed", ignoreCase = true)
        val hasKsh = b.contains("Ksh", ignoreCase = true) || b.contains("KES", ignoreCase = true)
        
        // Also allow balance inquiry messages which might not have "Confirmed" or a Tx Code
        val isBalanceInquiry = b.contains("balance was", ignoreCase = true) || b.contains("balance is", ignoreCase = true)

        return (isMpesaSender && (hasConfirmed && hasTxCode || isBalanceInquiry)) || (isBank && hasKsh)
    }

    private val genericRefPattern = Regex("""\b([A-Z0-9]{10})\b""")
    private val genericAmount = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)""", RegexOption.IGNORE_CASE)
    private val mpesaBalance = Regex("""(?:M-PESA|Account|M-Shwari|Pochi)\s+balance\s+(?:is|was)\s+(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)""", RegexOption.IGNORE_CASE)
    private val mpesaTxCost = Regex("""(?:Transaction\s+cost|Fee),?\s*(?:is|:)?\s*(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)""", RegexOption.IGNORE_CASE)

    // ── PATTERNS ───────────────────────────────────────────────────────────
    private val mpesaSent = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+sent\s+to\s+(.+?)(?:\s+(0\d{9}|\+254\d{9}))?(?:\s+on\s|\.?\s*New\s|$)""", RegexOption.IGNORE_CASE)
    private val mpesaReceived = Regex("""received\s+(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+from\s+(.+?)(?:\s+(0\d{9}|\+254\d{9}|1\d{8}))?(?:\s+on\s|\.?\s*New\s|$)""", RegexOption.IGNORE_CASE)
    private val mpesaPayment = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+paid\s+to\s+(.+?)(?:\s+on\s|\.?\s*New\s|$)""", RegexOption.IGNORE_CASE)
    private val mpesaPaybill = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+sent\s+to\s+(.+?)\s+for\s+account\s+([\w\d]+)""", RegexOption.IGNORE_CASE)
    private val mpesaWithdraw = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+withdrawn\s+from\s+(.+?)(?:\s+on\s|\.?\s*New\s|$)""", RegexOption.IGNORE_CASE)
    private val mpesaAirtime = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+of\s+airtime\s+bought""", RegexOption.IGNORE_CASE)

    // M-Shwari/Bank to M-Pesa (Income)
    private val transferToMpesa = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+transferred\s+from\s+(.+?)\s+to\s+(?:your\s+)?M-PESA""", RegexOption.IGNORE_CASE)
    // M-Pesa to M-Shwari/Bank (Expense)
    private val transferFromMpesa = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+transferred\s+from\s+M-PESA\s+to\s+(.+?)\s+account""", RegexOption.IGNORE_CASE)
    
    // Pochi Send: UCAD98YOP4 Confirmed. Ksh100.00 sent to Pochi la Biashara - [Name]
    private val pochiSend = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+sent\s+to\s+Pochi\s+la\s+Biashara\s+-\s+(.+?)(?:\s+on\s|\.?\s*New\s|$)""", RegexOption.IGNORE_CASE)
    // Pochi Receive: UCAD98YOP4 Confirmed. You have received Ksh100.00 from [Name] into your Pochi la Biashara account
    private val pochiReceive = Regex("""received\s*(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+from\s+(.+?)\s+into\s+your\s+Pochi\s+la\s+Biashara\s+account""", RegexOption.IGNORE_CASE)
    // Pochi to M-Pesa Move: UCAD98ZJ9B Confirmed. Ksh1,500.00 has been moved from your Pochi la Biashara account to your M-PESA account
    private val pochiToMpesaMove = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+has\s+been\s+moved\s+from\s+your\s+Pochi\s+la\s+Biashara\s+account""", RegexOption.IGNORE_CASE)
    // Agent Deposit
    private val mpesaDeposit = Regex("""(?:Ksh|KES)\.?\s*([\d,]+\.?\d*)\s+deposited\s+into\s+your\s+M-PESA\s+account""", RegexOption.IGNORE_CASE)

    private val initialCategoryMap = mapOf(
        "Food & Dining" to listOf("java", "kfc", "chicken", "pizza", "restaurant", "cafe", "galitos", "steers", "artcaffe"),
        "Groceries" to listOf("naivas", "quickmart", "carrefour", "tuskys", "supermarket", "minimart", "grocery"),
        "Transport" to listOf("uber", "bolt", "little", "taxi", "matatu", "fuel", "petrol", "shell", "total", "rubis", "parking"),
        "Utilities" to listOf("kplc", "kenya power", "water", "zuku", "faiba", "dstv", "gotv", "konnect", "tokens"),
        "Airtime & Data" to listOf("airtime", "bundles", "data bundles", "topup", "recharge", "safaricom", "telkom", "airtel"),
        "Health" to listOf("hospital", "clinic", "pharmacy", "chemist", "doctor", "nhif", "medical"),
        "Education" to listOf("school", "university", "college", "tuition", "fees", "bookshop"),
        "Shopping" to listOf("mall", "store", "jumia", "kilimall", "fashion", "shoes", "till", "buy goods", "supermarket"),
        "Entertainment" to listOf("netflix", "spotify", "cinema", "movie", "betika", "mozzart", "sportpesa", "gaming", "pub", "club", "bar"),
        "Rent & Housing" to listOf("rent", "landlord", "housing", "mortgage", "estate"),
        "Savings & Investment" to listOf("sacco", "chama", "savings", "mmf", "shares", "m-shwari", "kcb m-pesa", "wealth"),
        "Business" to listOf("business account", "pochi", "merchant", "till", "biashara"),
        "Transfer" to listOf("transfer", "bank transfer", "pesalink", "send money", "withdrawn", "agent")
    )

    fun parse(sender: String, body: String, date: Long, smsId: Long): ParsedSms? {
        if (!isFinancialSms(sender, body)) return null

        val bLower = body.lowercase()
        // If it contains "confirmed", it's likely a real transaction we should try to parse
        val isConfirmed = body.contains("Confirmed", true)
        
        // If it's a balance inquiry only, we skip it
        if (!isConfirmed && (bLower.contains("balance was") || bLower.contains("balance is"))) return null

        return parseMpesa(body, date, smsId.toString())
    }

    private fun parseMpesa(body: String, date: Long, smsId: String): ParsedSms? {
        val ref = genericRefPattern.find(body)?.groupValues?.get(1) ?: "SMS_$smsId"
        val smsRef = ref
        val balanceAfter = mpesaBalance.find(body)?.groupValues?.get(1)?.toAmount()
        val txCost = mpesaTxCost.find(body)?.groupValues?.get(1)?.toAmount()

        // 1. M-Shwari/Bank Deposit to M-Pesa (Income)
        transferToMpesa.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val source = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.INCOME, "Income", body, source, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 2. M-Pesa to M-Shwari/Bank (Expense)
        transferFromMpesa.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val dest = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(dest, body, "Savings & Investment"), body, dest, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 3. Pochi to M-Pesa Move (Income)
        pochiToMpesaMove.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            return ParsedSms(amount, TransactionType.INCOME, "Transfer", body, "Pochi la Biashara", TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 4. Pochi Receive (Income)
        pochiReceive.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val senderName = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.INCOME, "Income", body, senderName, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 5. Agent Deposit (Income)
        mpesaDeposit.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            return ParsedSms(amount, TransactionType.INCOME, "Income", body, "Agent Deposit", TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 6. Withdrawal (Expense - although technically a transfer to cash, we track M-Pesa decrease)
        mpesaWithdraw.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val agent = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(agent, body, "Transfer"), body, agent, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 7. Airtime (Expense)
        mpesaAirtime.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            return ParsedSms(amount, TransactionType.EXPENSE, "Airtime & Data", body, "Safaricom Airtime", TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 8. Pochi Send (Expense)
        pochiSend.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val recipient = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(recipient, body, "Shopping"), body, recipient, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 9. Payment/Till (Expense)
        mpesaPayment.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val merchant = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(merchant, body, "Shopping"), body, merchant, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 10. Paybill (Expense)
        mpesaPaybill.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val merchant = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(merchant, body, "Utilities"), body, merchant, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost)
        }

        // 11. Sent Money (Expense)
        mpesaSent.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val recipient = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.EXPENSE, guessCategory(recipient, body, "Transfer"), body, recipient, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost, true)
        }

        // 12. Received Money (Income)
        mpesaReceived.find(body)?.let { m ->
            val amount = m.groupValues[1].toAmount()
            val senderName = m.groupValues[2].trim().normalizemerchant()
            return ParsedSms(amount, TransactionType.INCOME, "Income", body, senderName, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter)
        }

        // 13. Final fallback for anything with "Confirmed" and an amount
        if (body.contains("Confirmed", true)) {
            val amount = genericAmount.find(body)?.groupValues?.get(1)?.toAmount()
            if (amount != null && amount > 0) {
                // Determine type based on keywords implying an increase in balance
                val isIncome = body.contains("received", true) || 
                               body.contains("credited", true) || 
                               body.contains("deposited", true) ||
                               (body.contains("transferred from", true) && body.contains("to M-PESA", true)) ||
                               body.contains("refunded", true) ||
                               body.contains("reversed", true)
                
                val type = if (isIncome) TransactionType.INCOME else TransactionType.EXPENSE
                val isPerson = (body.contains("sent to", true) || body.contains("received from", true)) && !body.contains("paid to", true)
                
                val merchantFallback = if (isPerson) {
                    val personMatch = Regex("""(?:sent to|received from)\s+(.+?)(?:\s+on|$)""", RegexOption.IGNORE_CASE).find(body)
                    personMatch?.groupValues?.get(1)?.trim()?.normalizemerchant() ?: "Financial Institution"
                } else {
                    "Financial Institution"
                }

                val defaultCat = if (isIncome) "Income" else if (isPerson) "Transfer" else "Other"
                return ParsedSms(amount, type, guessCategory(merchantFallback, body, defaultCat), body, merchantFallback, TransactionSource.MPESA, date, ref, smsId, smsRef, balanceAfter, txCost, isPerson)
            }
        }

        return null
    }

    private fun guessCategory(merchant: String, body: String, default: String = "Other"): String {
        val text = (merchant + " " + body).lowercase()
        for ((category, keywords) in initialCategoryMap) {
            if (keywords.any { text.contains(it) }) return category
        }
        return default
    }

    private fun String.normalizemerchant(): String {
        return this.replace(Regex("""(0\d{9}|\+254\d{9}|1\d{8})"""), "")
            .replace(Regex("""(?:your\s+)?M-Shwari\s+account""", RegexOption.IGNORE_CASE), "M-Shwari")
            .trim()
            .removeSuffix(".")
            .trim()
            .lowercase()
            .split(" ")
            .filter { it.isNotBlank() }
            .joinToString(" ") { it.replaceFirstChar { c -> c.uppercase() } }
    }

    private fun String.toAmount(): Double = this.replace(",", "").toDoubleOrNull() ?: 0.0
}
