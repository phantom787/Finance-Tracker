package com.financetracker.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

// ─────────────────────────────────────────────────────────────────
//  USER
// ─────────────────────────────────────────────────────────────────
@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val email: String,
    val phone: String = "",
    val pin: String = "",
    val useBiometric: Boolean = false,
    val currency: String = "KES",
    val useZeroBasedBudgeting: Boolean = false, // Zero-based Budgeting Mode
    val createdAt: Long = System.currentTimeMillis()
)

// ─────────────────────────────────────────────────────────────────
//  CATEGORY
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "categories",
    indices = [Index(value = ["name"], unique = true)]
)
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String,
    val colorHex: String,
    val type: String = "EXPENSE",  // EXPENSE | INCOME | BOTH
    val isSystem: Boolean = true
)

// ─────────────────────────────────────────────────────────────────
//  TRANSACTION
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(entity = Category::class, parentColumns = ["id"],
                   childColumns = ["categoryId"], onDelete = ForeignKey.SET_NULL),
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [
        Index("categoryId"), 
        Index("userId"),
        Index(value = ["smsReference"], unique = true) // 🛡️ Prevent duplicate SMS imports
    ]
)
data class AppTransaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val categoryId: Long?,
    val category: String = "Uncategorized",
    val amount: Double,
    val type: TransactionType,
    val description: String,
    val merchant: String = "",
    val smsSender: String? = null,
    val date: Long = System.currentTimeMillis(),
    val source: TransactionSource = TransactionSource.MANUAL,
    val rawSms: String = "",
    val isDeleted: Boolean = false,
    val accountNumber: String? = null,
    val balance: Double? = null,
    val reference: String? = null,
    val smsReference: String? = null, // Used for deduplication
    val isAutoImported: Boolean = false,
    val isSynced: Boolean = false, // true for old messages imported, false for real-time/manual
    val balanceAfter: Double? = null,
    val transactionCost: Double? = null,
    val isPersonTransfer: Boolean = false
)

enum class TransactionType { INCOME, EXPENSE }
enum class TransactionSource { MANUAL, SMS, MPESA, BANK, AIRTEL }

// ─────────────────────────────────────────────────────────────────
//  CATEGORY MAPPING (FOR AUTO-LEARNING)
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "category_maps",
    indices = [Index(value = ["userId", "merchant"], unique = true)]
)
data class CategoryMap(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val merchant: String,
    val categoryId: Long,
    val categoryName: String
)

// ─────────────────────────────────────────────────────────────────
//  BUDGET
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "budgets",
    foreignKeys = [
        ForeignKey(entity = Category::class, parentColumns = ["id"],
                   childColumns = ["categoryId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("categoryId"), Index("userId")]
)
data class Budget(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val categoryId: Long,
    val limitAmount: Double,
    val month: Int,
    val year: Int,
    val alertThreshold: Double = 0.8,
    val isCrucial: Boolean = false,
    val minSpendAmount: Double = 0.0,
    val rolloverFromPreviousMonth: Double = 0.0 // Budget Rollover feature
)

// ─────────────────────────────────────────────────────────────────
//  BILL (FOR BILL REMINDERS)
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "bills",
    foreignKeys = [
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId")]
)
data class Bill(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val name: String,
    val amount: Double,
    val dueDate: Long, // Next due date timestamp
    val category: String,
    val isRecurring: Boolean = true,
    val recurrenceInterval: String = "MONTHLY", // WEEKLY, MONTHLY, YEARLY
    val lastPaidDate: Long? = null,
    val isPaid: Boolean = false
)

// ─────────────────────────────────────────────────────────────────
//  NOTIFICATION LOG
// ─────────────────────────────────────────────────────────────────
@Entity(tableName = "notification_logs")
data class NotificationLog(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val title: String,
    val message: String,
    val type: String,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

// ─────────────────────────────────────────────────────────────────
//  ASSET (FOR NET WORTH TRACKER)
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "assets",
    foreignKeys = [
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId")]
)
data class Asset(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val name: String,
    val type: String, // CASH, BANK, INVESTMENT, REAL_ESTATE
    val value: Double,
    val lastUpdated: Long = System.currentTimeMillis()
)

// ─────────────────────────────────────────────────────────────────
//  LIABILITY (FOR NET WORTH TRACKER)
// ─────────────────────────────────────────────────────────────────
@Entity(
    tableName = "liabilities",
    foreignKeys = [
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId")]
)
data class Liability(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val name: String,
    val type: String, // LOAN, CREDIT_CARD, MORTGAGE
    val amount: Double,
    val lastUpdated: Long = System.currentTimeMillis()
)

// ─────────────────────────────────────────────────────────────────
//  UI helper models
// ─────────────────────────────────────────────────────────────────
data class CategoryTotal(val category: String, val total: Double)

data class CategorySummary(
    val category: String,
    val total: Double,
    val count: Int,
    val percentage: Float
)

data class MonthlyInsight(
    val totalIncome: Double,
    val totalExpense: Double,
    val netBalance: Double,
    val topCategory: String,
    val savingsRate: Double,
    val month: Int,
    val year: Int
)

enum class AlertType {
    OVER_BUDGET,
    NEAR_BUDGET,
    UNDER_CRUCIAL
}

data class SpendingAlert(
    val categoryName: String,
    val spent: Double,
    val budget: Double,
    val percentage: Double,
    val alertType: AlertType
)

data class MerchantSummary(
    val merchant: String,
    val totalSpent: Double,
    val count: Long // Changed from Int to Long to match SQLite COUNT(*)
)

data class DailySpend(
    val day: Int,
    val amount: Double
)

data class DailyTrend(
    val date: String,
    val income: Double,
    val expense: Double
)
