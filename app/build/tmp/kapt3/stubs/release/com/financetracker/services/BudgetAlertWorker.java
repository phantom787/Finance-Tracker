package com.financetracker.services;

import android.content.Context;
import androidx.work.*;
import com.financetracker.data.database.AppDatabase;
import com.financetracker.data.models.AlertType;
import com.financetracker.data.models.NotificationLog;
import com.financetracker.data.models.SpendingAlert;
import com.financetracker.utils.NotificationHelper;
import com.financetracker.utils.PrefsManager;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\tJ&\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013\u00a8\u0006\u0015"}, d2 = {"Lcom/financetracker/services/BudgetAlertWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "checkBudgets", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doWork", "Landroidx/work/ListenableWorker$Result;", "sendAlert", "userId", "", "alert", "Lcom/financetracker/data/models/SpendingAlert;", "db", "Lcom/financetracker/data/database/AppDatabase;", "(JLcom/financetracker/data/models/SpendingAlert;Lcom/financetracker/data/database/AppDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"})
public final class BudgetAlertWorker extends androidx.work.CoroutineWorker {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String WORK_NAME_PERIODIC = "budget_check_periodic";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String WORK_NAME_IMMEDIATE = "budget_check_immediate";
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.services.BudgetAlertWorker.Companion Companion = null;
    
    public BudgetAlertWorker(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.work.WorkerParameters workerParams) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> $completion) {
        return null;
    }
    
    private final java.lang.Object checkBudgets(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object sendAlert(long userId, com.financetracker.data.models.SpendingAlert alert, com.financetracker.data.database.AppDatabase db, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/financetracker/services/BudgetAlertWorker$Companion;", "", "()V", "WORK_NAME_IMMEDIATE", "", "WORK_NAME_PERIODIC", "scheduleCheck", "", "context", "Landroid/content/Context;", "schedulePeriodic", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final void schedulePeriodic(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
        }
        
        public final void scheduleCheck(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
        }
    }
}