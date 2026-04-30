package com.financetracker;

import android.app.Application;
import com.financetracker.data.database.AppDatabase;
import com.financetracker.data.database.CategoryInitializer;
import com.financetracker.data.repository.FinanceRepository;
import com.financetracker.utils.NotificationHelper;
import com.financetracker.utils.PrefsManager;
import com.financetracker.services.BudgetAlertWorker;
import com.financetracker.services.DailySummaryWorker;
import kotlinx.coroutines.Dispatchers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u0015"}, d2 = {"Lcom/financetracker/FinanceApp;", "Landroid/app/Application;", "()V", "database", "Lcom/financetracker/data/database/AppDatabase;", "getDatabase", "()Lcom/financetracker/data/database/AppDatabase;", "database$delegate", "Lkotlin/Lazy;", "prefs", "Lcom/financetracker/utils/PrefsManager;", "getPrefs", "()Lcom/financetracker/utils/PrefsManager;", "prefs$delegate", "repository", "Lcom/financetracker/data/repository/FinanceRepository;", "getRepository", "()Lcom/financetracker/data/repository/FinanceRepository;", "repository$delegate", "onCreate", "", "app_release"})
public final class FinanceApp extends android.app.Application {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy repository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy prefs$delegate = null;
    
    public FinanceApp() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.financetracker.data.database.AppDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.financetracker.data.repository.FinanceRepository getRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.financetracker.utils.PrefsManager getPrefs() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
}