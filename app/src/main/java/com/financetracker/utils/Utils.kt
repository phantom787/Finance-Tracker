package com.financetracker.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.models.NotificationLog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

// ─────────────────────────────────────────────────────────────────
//  NOTIFICATION HELPER
// ─────────────────────────────────────────────────────────────────
object NotificationHelper {
    private const val CHANNEL_BUDGET = "channel_budget"
    private const val CHANNEL_TRANSACTION = "channel_transaction"
    private const val CHANNEL_CHAMA = "channel_chama"
    private const val CHANNEL_INFO = "channel_info"

    private var notifId = 1000

    fun createChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            listOf(
                NotificationChannel(CHANNEL_BUDGET, "Budget Alerts",
                    NotificationManager.IMPORTANCE_HIGH).apply {
                    description = "Alerts for budget overspending and under-spending"
                    enableVibration(true)
                },
                NotificationChannel(CHANNEL_TRANSACTION, "Transactions",
                    NotificationManager.IMPORTANCE_DEFAULT).apply {
                    description = "Detected SMS transactions"
                },
                NotificationChannel(CHANNEL_CHAMA, "Chama Updates",
                    NotificationManager.IMPORTANCE_DEFAULT).apply {
                    description = "Updates on Chama contributions and groups"
                },
                NotificationChannel(CHANNEL_INFO, "General Info",
                    NotificationManager.IMPORTANCE_LOW).apply {
                    description = "General app information"
                }
            ).forEach { manager.createNotificationChannel(it) }
        }
    }

    fun showBudgetAlert(context: Context, title: String, message: String) {
        showNotification(context, title, message, CHANNEL_BUDGET, android.R.drawable.ic_dialog_alert, "BUDGET")
    }

    fun showTransactionNotification(context: Context, title: String, message: String) {
        showNotification(context, title, message, CHANNEL_TRANSACTION, android.R.drawable.ic_dialog_info, "TRANSACTION")
    }

    fun showChamaNotification(context: Context, title: String, message: String) {
        showNotification(context, title, message, CHANNEL_CHAMA, android.R.drawable.btn_star_big_on, "CHAMA")
    }

    fun showInfoNotification(context: Context, title: String, message: String) {
        showNotification(context, title, message, CHANNEL_INFO, android.R.drawable.ic_dialog_info, "INFO")
    }

    private fun showNotification(
        context: Context, title: String, message: String,
        channel: String, iconRes: Int, type: String
    ) {
        // Record notification in database
        val userId = PrefsManager(context).getCurrentUserId()
        if (userId != -1L) {
            CoroutineScope(Dispatchers.IO).launch {
                AppDatabase.getInstance(context).notificationLogDao().insert(
                    NotificationLog(userId = userId, title = title, message = message, type = type)
                )
            }
        }

        try {
            val mainIntent = context.packageManager
                .getLaunchIntentForPackage(context.packageName)?.apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                }

            val pendingIntent = mainIntent?.let {
                PendingIntent.getActivity(context, 0, it,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
            }

            val notification = NotificationCompat.Builder(context, channel)
                .setSmallIcon(iconRes)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .apply { pendingIntent?.let { setContentIntent(it) } }
                .build()

            NotificationManagerCompat.from(context).notify(notifId++, notification)
        } catch (e: SecurityException) {
            // Permission not granted
        }
    }
}

// ─────────────────────────────────────────────────────────────────
//  PREFERENCES MANAGER (DataStore)
// ─────────────────────────────────────────────────────────────────
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "finance_prefs")

class PrefsManager(private val context: Context) {

    private object Keys {
        val USER_ID = longPreferencesKey("current_user_id")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val CURRENCY = stringPreferencesKey("currency")
        val SMS_PARSING = booleanPreferencesKey("sms_parsing_enabled")
        val NOTIFICATION_ENABLED = booleanPreferencesKey("notifications_enabled")
        val BIOMETRIC_ENABLED = booleanPreferencesKey("biometric_enabled")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val PRIVACY_MODE = booleanPreferencesKey("privacy_mode") // Privacy mode key
        val APP_TOUR_SHOWN = booleanPreferencesKey("app_tour_shown")
    }

    fun getCurrentUserId(): Long = runBlocking {
        context.dataStore.data.first()[Keys.USER_ID] ?: -1L
    }

    fun userIdFlow(): Flow<Long> =
        context.dataStore.data.map { it[Keys.USER_ID] ?: -1L }

    suspend fun setCurrentUserId(id: Long) {
        context.dataStore.edit { it[Keys.USER_ID] = id }
    }

    suspend fun setLoggedIn(value: Boolean) {
        context.dataStore.edit { it[Keys.IS_LOGGED_IN] = value }
    }

    fun isLoggedInFlow(): Flow<Boolean> =
        context.dataStore.data.map { it[Keys.IS_LOGGED_IN] ?: false }

    fun isDarkModeFlow(): Flow<Boolean> =
        context.dataStore.data.map { it[Keys.DARK_MODE] ?: false }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    fun getCurrencyFlow(): Flow<String> =
        context.dataStore.data.map { it[Keys.CURRENCY] ?: "KES" }

    suspend fun setCurrency(currency: String) {
        context.dataStore.edit { it[Keys.CURRENCY] = currency }
    }

    fun isSmsParsing(): Boolean = runBlocking {
        context.dataStore.data.first()[Keys.SMS_PARSING] ?: true
    }

    suspend fun setSmsParsing(enabled: Boolean) {
        context.dataStore.edit { it[Keys.SMS_PARSING] = enabled }
    }

    fun isNotificationsEnabled(): Boolean = runBlocking {
        context.dataStore.data.first()[Keys.NOTIFICATION_ENABLED] ?: true
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.NOTIFICATION_ENABLED] = enabled }
    }

    fun isBiometricEnabled(): Boolean = runBlocking {
        context.dataStore.data.first()[Keys.BIOMETRIC_ENABLED] ?: false
    }

    suspend fun setBiometricEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.BIOMETRIC_ENABLED] = enabled }
    }

    fun isOnboardingDone(): Boolean = runBlocking {
        context.dataStore.data.first()[Keys.ONBOARDING_DONE] ?: false
    }

    suspend fun setOnboardingDone() {
        context.dataStore.edit { it[Keys.ONBOARDING_DONE] = true }
    }

    fun isPrivacyModeEnabled(): Boolean = runBlocking {
        context.dataStore.data.first()[Keys.PRIVACY_MODE] ?: false
    }

    fun privacyModeFlow(): Flow<Boolean> =
        context.dataStore.data.map { it[Keys.PRIVACY_MODE] ?: false }

    suspend fun setPrivacyMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.PRIVACY_MODE] = enabled }
    }

    suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_LOGGED_IN] = false
            prefs[Keys.USER_ID] = -1L
        }
    }

    fun getBoolean(key: String, default: Boolean): Boolean = runBlocking {
        val prefKey = booleanPreferencesKey(key)
        context.dataStore.data.first()[prefKey] ?: default
    }

    suspend fun putBoolean(key: String, value: Boolean) {
        val prefKey = booleanPreferencesKey(key)
        context.dataStore.edit { it[prefKey] = value }
    }
}

// ─────────────────────────────────────────────────────────────────
//  EXTENSION FUNCTIONS
// ─────────────────────────────────────────────────────────────────

object DateUtils {
    val MONTH_NAMES = listOf("Jan","Feb","Mar","Apr","May","Jun",
        "Jul","Aug","Sep","Oct","Nov","Dec")

    fun monthName(month: Int): String = MONTH_NAMES.getOrElse(month - 1) { "?" }

    fun formatDate(timestamp: Long): String {
        val cal = java.util.Calendar.getInstance().apply { timeInMillis = timestamp }
        return String.format("%02d %s %d",
            cal.get(java.util.Calendar.DAY_OF_MONTH),
            monthName(cal.get(java.util.Calendar.MONTH) + 1),
            cal.get(java.util.Calendar.YEAR))
    }

    fun formatTime(timestamp: Long): String {
        val cal = java.util.Calendar.getInstance().apply { timeInMillis = timestamp }
        val h = cal.get(java.util.Calendar.HOUR_OF_DAY)
        val m = cal.get(java.util.Calendar.MINUTE)
        val ampm = if (h < 12) "AM" else "PM"
        return String.format("%02d:%02d %s", if (h > 12) h-12 else h, m, ampm)
    }
}
