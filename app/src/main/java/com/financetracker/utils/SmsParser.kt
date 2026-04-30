package com.financetracker.utils

import com.financetracker.data.models.TransactionType
import com.financetracker.data.models.TransactionSource

/**
 * Parsed SMS result for M-PESA transactions.
 */
data class ParsedSms(
    val amount: Double,
    val description: String,
    val merchant: String,
    val category: String,
    val date: Long,
    val type: TransactionType,
    val source: TransactionSource,
    val reference: String,
    val balanceAfter: Double? = null,
    val transactionCost: Double? = null,
    val isPersonTransfer: Boolean = false
)

object SmsParser {

    private const val TAG = "SmsParser"
    private val TX_CODE_PATTERN = Regex("^[A-Z0-9]{10}\\b", RegexOption.IGNORE_CASE)
    private const val CURRENCY_PREFIX = """(?:Ksh|KES)\.?\s*"""
    private const val AMOUNT_PATTERN = """([\d,]+(?:\.\d{2})?)"""

    private val BALANCE_REGEX = Regex("""(?:M-PESA|Account|M-Shwari|Pochi)?\s*balance\s+(?:is|was|:)?\s*""" + CURRENCY_PREFIX + AMOUNT_PATTERN, RegexOption.IGNORE_CASE)
    private val COST_REGEX = Regex("""(?:Transaction\s+cost|Fee|charge),?\s*(?:is|:)?\s*""" + CURRENCY_PREFIX + AMOUNT_PATTERN, RegexOption.IGNORE_CASE)

    fun isFinancialSms(sender: String, body: String): Boolean {
        val s = sender.uppercase().trim()
        return s == "MPESA" || (s.contains("MPESA") && body.contains("Confirmed", ignoreCase = true))
    }

    fun parse(body: String, address: String, date: Long, smsId: Long): ParsedSms? {
        if (!isFinancialSms(address, body)) return null

        val cleanedBody = body.replace("\\s+".toRegex(), " ").trim()
        val ref = TX_CODE_PATTERN.find(cleanedBody)?.value?.uppercase() ?: return null

        // Extract all numerical amounts for fallback logic
        val allAmounts = Regex(CURRENCY_PREFIX + AMOUNT_PATTERN, RegexOption.IGNORE_CASE)
            .findAll(cleanedBody)
            .map { it.groupValues[1].toAmount() }
            .toList()

        val balance = BALANCE_REGEX.find(cleanedBody)?.groupValues?.get(1)?.toAmount()
        val cost = COST_REGEX.find(cleanedBody)?.groupValues?.get(1)?.toAmount()

        var amount = 0.0
        var merchant = "M-PESA"
        var category = "Other"
        var type = TransactionType.EXPENSE
        var isPersonTransfer = false

        when {
            // Fuliza Repayment/Settlement
            cleanedBody.contains("Fuliza", true) -> {
                type = TransactionType.EXPENSE
                category = "Fuliza"
                merchant = "Fuliza (KES)"
                // Pick the first amount which is usually the repayment amount
                amount = allAmounts.firstOrNull() ?: 0.0
            }
            // M-Shwari Transfers/Savings
            cleanedBody.contains("M-Shwari", true) -> {
                val isToMpesa = cleanedBody.contains("to M-PESA", true) || cleanedBody.contains("withdrawn", true)
                type = if (isToMpesa) TransactionType.INCOME else TransactionType.EXPENSE
                category = "M-Shwari"
                merchant = "M-Shwari (KES)"
                amount = allAmounts.firstOrNull { it != balance } ?: 0.0
            }
            // Paid to Merchant
            cleanedBody.contains("paid to", true) -> {
                type = TransactionType.EXPENSE
                val match = Regex(CURRENCY_PREFIX + AMOUNT_PATTERN + """\s+paid\s+to\s+(.+?)(?:\.|\s+on)""", RegexOption.IGNORE_CASE).find(cleanedBody)
                amount = match?.groupValues?.get(1)?.toAmount() ?: 0.0
                merchant = match?.groupValues?.get(2)?.let { normalizeMerchant(it) } ?: "Merchant"
                category = categorize(merchant, cleanedBody)
            }
            // Received money
            cleanedBody.contains("received", true) -> {
                type = TransactionType.INCOME
                category = "Income"
                val match = Regex("""received\s+""" + CURRENCY_PREFIX + AMOUNT_PATTERN + """\s+from\s+(.+?)(?:\s+\d{9,12})?(?:\s+on|$)""", RegexOption.IGNORE_CASE).find(cleanedBody)
                amount = match?.groupValues?.get(1)?.toAmount() ?: 0.0
                merchant = match?.groupValues?.get(2)?.let { normalizeMerchant(it) } ?: "Sender"
                if (cleanedBody.contains("Pochi", true)) category = "Pochi"
            }
            // Sent to Person
            cleanedBody.contains("sent to", true) -> {
                type = TransactionType.EXPENSE
                isPersonTransfer = !cleanedBody.contains("Paybill", true)
                val match = Regex(CURRENCY_PREFIX + AMOUNT_PATTERN + """\s+sent\s+to\s+(.+?)(?:\s+\d{9,12})?(?:\s+for|\s+on|$)""", RegexOption.IGNORE_CASE).find(cleanedBody)
                amount = match?.groupValues?.get(1)?.toAmount() ?: 0.0
                merchant = match?.groupValues?.get(2)?.let { normalizeMerchant(it) } ?: "Recipient"
                category = if (cleanedBody.contains("Pochi", true)) "Pochi" else if (isPersonTransfer) "Transfer" else categorize(merchant, cleanedBody)
            }
            // Airtime
            cleanedBody.contains("airtime", true) -> {
                type = TransactionType.EXPENSE
                category = "Airtime & Data"
                merchant = "Safaricom Airtime"
                amount = allAmounts.find { it != balance && it != cost } ?: 0.0
            }
            // Fallback for any other confirmed transaction
            else -> {
                amount = allAmounts.find { it != balance && it != cost } ?: 0.0
                type = if (cleanedBody.contains("received", true) || cleanedBody.contains("transferred to M-PESA", true)) TransactionType.INCOME else TransactionType.EXPENSE
            }
        }

        if (amount == 0.0 && balance == null) return null

        return ParsedSms(
            amount = amount,
            description = cleanedBody,
            merchant = merchant,
            category = category,
            date = date,
            type = type,
            source = TransactionSource.MPESA,
            reference = ref,
            balanceAfter = balance,
            transactionCost = cost,
            isPersonTransfer = isPersonTransfer
        )
    }

    private fun String.toAmount(): Double = this.replace(",", "").toDoubleOrNull() ?: 0.0

    private fun normalizeMerchant(name: String): String {
        var n = name.uppercase().trim().replace(Regex("""\s+\+?\d{9,13}$"""), "").trim()
        val noise = listOf(" LTD", " LIMITED", " WESTGATE", " HUB", " JUNCTION", " TOWN", " CBD", " MALL", " SERVICE STATION", " ENTERPRISES", " SHOP")
        noise.forEach { n = n.replace(it, "") }
        return n.replace(Regex("""YOUR\s+""", RegexOption.IGNORE_CASE), "").trim()
    }

    fun categorize(merchant: String, body: String, default: String = "Other"): String {
        val text = (merchant + " " + body).lowercase()
        return when {
            text.containsAny("java", "kfc", "chicken", "pizza", "restaurant", "cafe", "food", "dining", "eat", "artcaffe") -> "Food & Dining"
            text.containsAny("naivas", "cleanshelf", "quickmart", "carrefour", "groceries", "supermarket") -> "Groceries"
            text.containsAny("uber", "bolt", "taxi", "matatu", "bus", "fuel", "petrol", "parking", "transport", "shell", "total", "rubis") -> "Transport"
            text.containsAny("kplc", "kenya power", "water", "zuku", "internet", "wifi", "utility", "dstv", "gotv", "tokens") -> "Utilities"
            text.containsAny("airtime", "bundle", "data", "safaricom", "airtel", "telkom") -> "Airtime & Data"
            text.containsAny("rent", "lease", "landlord", "housing") -> "Rent & Housing"
            text.containsAny("hospital", "clinic", "pharmacy", "chemist", "doctor", "health", "medicine", "nhif") -> "Health"
            text.containsAny("school", "college", "university", "fees", "education") -> "Education"
            text.containsAny("showmax", "netflix", "cinema", "entertainment", "spotify") -> "Entertainment"
            text.containsAny("insurance", "policy", "britam", "jubilee") -> "Insurance"
            text.containsAny("sacco", "investment", "savings", "hustler", "shares") -> "Savings & Investment"
            text.containsAny("mshwari", "m-shwari") -> "M-Shwari"
            text.containsAny("fuliza") -> "Fuliza"
            text.containsAny("chama", "merry-go-round") -> "Chama"
            text.containsAny("pochi", "biashara") -> "Pochi"
            text.containsAny("salary", "payroll", "wage") -> "Salary"
            text.containsAny("withdraw", "atm", "cash out", "agent") -> "Cash Withdrawal"
            else -> default
        }
    }

    private fun String.containsAny(vararg keywords: String) = keywords.any { this.contains(it, ignoreCase = true) }
}
