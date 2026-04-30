package com.financetracker.utils

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {
    private val formatter = NumberFormat.getNumberInstance(Locale("en", "KE")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }

    fun format(amount: Double): String = "KES ${formatter.format(amount)}"

    fun formatShort(amount: Double): String {
        return when {
            amount >= 1_000_000 -> "KES ${String.format("%.1f", amount / 1_000_000)}M"
            amount >= 1_000 -> "KES ${String.format("%.1f", amount / 1_000)}K"
            else -> format(amount)
        }
    }
}
