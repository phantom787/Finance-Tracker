package com.financetracker.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.financetracker.data.models.*

class Converters {
    @TypeConverter
    fun toType(value: String) = TransactionType.valueOf(value)
    @TypeConverter
    fun fromType(value: TransactionType) = value.name
    @TypeConverter
    fun toSource(value: String) = TransactionSource.valueOf(value)
    @TypeConverter
    fun fromSource(value: TransactionSource) = value.name
}

@Database(
    entities = [
        User::class,
        Category::class,
        AppTransaction::class,
        Budget::class,
        NotificationLog::class,
        Asset::class,
        Liability::class,
        Goal::class,
        Bill::class,
        CategoryMap::class,
        Chama::class,
        ChamaMember::class,
        ChamaContribution::class
    ],
    version = 13,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun budgetDao(): BudgetDao
    abstract fun categoryDao(): CategoryDao
    abstract fun userDao(): UserDao
    abstract fun notificationLogDao(): NotificationLogDao
    abstract fun assetDao(): AssetDao
    abstract fun liabilityDao(): LiabilityDao
    abstract fun goalDao(): GoalDao
    abstract fun billDao(): BillDao
    abstract fun categoryMapDao(): CategoryMapDao
    abstract fun chamaDao(): ChamaDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "finance_tracker_v3.db")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
