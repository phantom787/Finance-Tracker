package com.financetracker

import android.app.Application
import com.financetracker.data.database.AppDatabase
import com.financetracker.data.database.CategoryInitializer
import com.financetracker.data.repository.FinanceRepository
import com.financetracker.utils.NotificationHelper
import com.financetracker.utils.PrefsManager
import com.financetracker.services.BudgetAlertWorker
import com.financetracker.services.DailySummaryWorker
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FinanceApp : Application() {
    val database by lazy { AppDatabase.getInstance(this) }
    val repository by lazy { FinanceRepository(database) }
    val prefs by lazy { PrefsManager(this) }

    override fun onCreate() {
        super.onCreate()
        
        // Initialize Notification Channels
        NotificationHelper.createChannels(this)
        
        // Ensure categories exist in background
        CoroutineScope(Dispatchers.IO).launch {
            CategoryInitializer.ensureCategories(database.categoryDao())
        }
        
        // Start Periodic Workers
        BudgetAlertWorker.schedulePeriodic(this)
        DailySummaryWorker.schedule(this)
    }
}
