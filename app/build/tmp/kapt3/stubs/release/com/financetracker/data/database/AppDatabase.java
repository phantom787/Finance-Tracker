package com.financetracker.data.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverter;
import androidx.room.TypeConverters;
import com.financetracker.data.models.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&\u00a8\u0006\u001a"}, d2 = {"Lcom/financetracker/data/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "assetDao", "Lcom/financetracker/data/database/AssetDao;", "billDao", "Lcom/financetracker/data/database/BillDao;", "budgetDao", "Lcom/financetracker/data/database/BudgetDao;", "categoryDao", "Lcom/financetracker/data/database/CategoryDao;", "categoryMapDao", "Lcom/financetracker/data/database/CategoryMapDao;", "chamaDao", "Lcom/financetracker/data/database/ChamaDao;", "goalDao", "Lcom/financetracker/data/database/GoalDao;", "liabilityDao", "Lcom/financetracker/data/database/LiabilityDao;", "notificationLogDao", "Lcom/financetracker/data/database/NotificationLogDao;", "transactionDao", "Lcom/financetracker/data/database/TransactionDao;", "userDao", "Lcom/financetracker/data/database/UserDao;", "Companion", "app_release"})
@androidx.room.Database(entities = {com.financetracker.data.models.User.class, com.financetracker.data.models.Category.class, com.financetracker.data.models.AppTransaction.class, com.financetracker.data.models.Budget.class, com.financetracker.data.models.NotificationLog.class, com.financetracker.data.models.Asset.class, com.financetracker.data.models.Liability.class, com.financetracker.data.models.Goal.class, com.financetracker.data.models.Bill.class, com.financetracker.data.models.CategoryMap.class, com.financetracker.data.models.Chama.class, com.financetracker.data.models.ChamaMember.class, com.financetracker.data.models.ChamaContribution.class}, version = 13, exportSchema = false)
@androidx.room.TypeConverters(value = {com.financetracker.data.database.Converters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.financetracker.data.database.AppDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.data.database.AppDatabase.Companion Companion = null;
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.TransactionDao transactionDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.BudgetDao budgetDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.CategoryDao categoryDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.NotificationLogDao notificationLogDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.AssetDao assetDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.LiabilityDao liabilityDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.GoalDao goalDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.BillDao billDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.CategoryMapDao categoryMapDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.financetracker.data.database.ChamaDao chamaDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/financetracker/data/database/AppDatabase$Companion;", "", "()V", "INSTANCE", "Lcom/financetracker/data/database/AppDatabase;", "getInstance", "context", "Landroid/content/Context;", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.financetracker.data.database.AppDatabase getInstance(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
    }
}