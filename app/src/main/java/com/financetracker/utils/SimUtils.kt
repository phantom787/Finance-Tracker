package com.financetracker.utils

import android.annotation.SuppressLint
import android.content.Context
import android.os.Build
import android.telephony.SubscriptionManager

object SimUtils {
    @SuppressLint("MissingPermission")
    fun getSimLabel(context: Context, subId: Int): String {
        if (subId == -1) return "Unknown SIM"
        
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
            val subscriptionManager = context.getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE) as SubscriptionManager
            try {
                val info = subscriptionManager.getActiveSubscriptionInfo(subId)
                if (info != null) {
                    val slotIndex = info.simSlotIndex + 1
                    val carrierName = info.carrierName.toString()
                    val displayName = when {
                        carrierName.contains("Safaricom", ignoreCase = true) -> "Safaricom"
                        carrierName.contains("Airtel", ignoreCase = true) -> "Airtel"
                        carrierName.contains("Telkom", ignoreCase = true) -> "Telkom"
                        else -> carrierName
                    }
                    "SIM $slotIndex ($displayName)"
                } else {
                    "SIM $subId"
                }
            } catch (e: Exception) {
                "SIM $subId"
            }
        } else {
            "SIM $subId"
        }
    }
}
