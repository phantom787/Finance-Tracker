package com.financetracker.data.database

import androidx.room.*
import com.financetracker.data.models.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User): Long

    @Update
    suspend fun update(user: User)

    @Delete
    suspend fun delete(user: User)

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: Long): User?
    
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getFirstUser(): User?
}

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<AppTransaction>>

    @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC")
    fun getTransactionsByUser(userId: Long): Flow<List<AppTransaction>>

    @Query("SELECT * FROM transactions WHERE userId = :userId AND date >= :startMs AND date <= :endMs ORDER BY date DESC")
    fun getTransactionsByRange(userId: Long, startMs: Long, endMs: Long): Flow<List<AppTransaction>>

    @Query("SELECT * FROM transactions WHERE userId = :userId AND date >= :startMs AND date <= :endMs ORDER BY date DESC")
    suspend fun getTransactionsByRangeOnce(userId: Long, startMs: Long, endMs: Long): List<AppTransaction>

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'INCOME' AND date >= :startMs AND date <= :endMs")
    suspend fun getTotalIncome(userId: Long, startMs: Long, endMs: Long): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'EXPENSE' AND date >= :startMs AND date <= :endMs")
    suspend fun getTotalExpense(userId: Long, startMs: Long, endMs: Long): Double?

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'INCOME'")
    fun getOverallIncome(userId: Long): Flow<Double?>

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'EXPENSE'")
    fun getOverallExpense(userId: Long): Flow<Double?>

    @Query("SELECT category, SUM(amount) as total FROM transactions WHERE userId = :userId AND type = 'EXPENSE' AND date >= :startMs AND date <= :endMs GROUP BY category ORDER BY total DESC")
    fun getCategoryTotals(userId: Long, startMs: Long, endMs: Long): Flow<List<CategoryTotal>>

    @Query("SELECT * FROM transactions WHERE rawSms = :rawSms LIMIT 1")
    suspend fun findBySmsContent(rawSms: String): AppTransaction?

    @Query("SELECT * FROM transactions WHERE smsReference = :smsReference LIMIT 1")
    suspend fun findBySmsReference(smsReference: String): AppTransaction?

    @Query("SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    fun getRecentTransactions(userId: Long, limit: Int): Flow<List<AppTransaction>>

    @Query("SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = 'EXPENSE' AND categoryId = :categoryId AND date >= :startMs AND date <= :endMs")
    suspend fun getSpentForCategoryMonth(userId: Long, categoryId: Long, startMs: Long, endMs: Long): Double?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(transaction: AppTransaction): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(transactions: List<AppTransaction>)

    @Update
    suspend fun update(transaction: AppTransaction)

    @Delete
    suspend fun delete(transaction: AppTransaction)

    @Query("DELETE FROM transactions")
    suspend fun deleteAll()

    @Query("DELETE FROM transactions WHERE description LIKE '%failed%' OR description LIKE '%insufficient funds%' OR description LIKE '%reversal%' OR description LIKE '%Use the M-PESA App%' OR description LIKE '%get rewarded%' OR description LIKE '%achieve your target%'")
    suspend fun cleanupInvalidTransactions()
    
    @Query("SELECT smsReference FROM transactions WHERE userId = :userId AND smsReference IS NOT NULL")
    suspend fun getAllSmsReferences(userId: Long): List<String>

    @Query("SELECT * FROM transactions WHERE userId = :userId AND category = :category AND date >= :startMs")
    suspend fun getTransactionsByCategorySince(userId: Long, category: String, startMs: Long): List<AppTransaction>

    @Query("SELECT * FROM transactions WHERE userId = :userId AND merchant = :merchant")
    suspend fun getTransactionsByMerchant(userId: Long, merchant: String): List<AppTransaction>

    @Query("SELECT merchant, SUM(amount) as totalSpent, COUNT(*) as count FROM transactions WHERE userId = :userId AND type = 'EXPENSE' GROUP BY merchant ORDER BY totalSpent DESC")
    fun getMerchantSummaries(userId: Long): Flow<List<MerchantSummary>>

    @Query("SELECT balanceAfter FROM transactions WHERE userId = :userId AND balanceAfter IS NOT NULL ORDER BY date DESC LIMIT 1")
    fun getLatestAnyBalance(userId: Long): Flow<Double?>
}

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun getAll(): Flow<List<Category>>

    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun getAllCategories(): Flow<List<Category>>

    @Query("SELECT * FROM categories")
    suspend fun getAllCategoriesOnce(): List<Category>

    @Query("SELECT * FROM categories WHERE name = :name LIMIT 1")
    suspend fun getCategoryByName(name: String): Category?
    
    @Query("SELECT * FROM categories WHERE name = 'Other' LIMIT 1")
    suspend fun getDefaultCategory(): Category?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(categories: List<Category>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(category: Category): Long

    @Delete
    suspend fun delete(category: Category)
}

@Dao
interface CategoryMapDao {
    @Query("SELECT * FROM category_maps WHERE userId = :userId")
    suspend fun getAllMaps(userId: Long): List<CategoryMap>

    @Query("SELECT * FROM category_maps WHERE userId = :userId AND merchant = :merchant LIMIT 1")
    suspend fun getMapForMerchant(userId: Long, merchant: String): CategoryMap?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(map: CategoryMap): Long

    @Delete
    suspend fun delete(map: CategoryMap)
}

@Dao
interface BudgetDao {
    @Query("SELECT * FROM budgets WHERE month = :month AND year = :year")
    fun getBudgetsByMonth(month: Int, year: Int): Flow<List<Budget>>

    @Query("SELECT * FROM budgets WHERE userId = :userId AND month = :month AND year = :year")
    fun getBudgetsByUserMonth(userId: Long, month: Int, year: Int): Flow<List<Budget>>

    @Query("SELECT * FROM budgets WHERE userId = :userId AND month = :month AND year = :year")
    fun getByMonth(userId: Long, month: Int, year: Int): Flow<List<Budget>>

    @Query("SELECT * FROM budgets WHERE userId = :userId")
    suspend fun getAllBudgetsOnce(userId: Long): List<Budget>

    @Query("SELECT * FROM budgets WHERE categoryId = :categoryId AND month = :month AND year = :year LIMIT 1")
    suspend fun getBudget(categoryId: Long, month: Int, year: Int): Budget?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(budget: Budget): Long

    @Update
    suspend fun update(budget: Budget)

    @Delete
    suspend fun delete(budget: Budget)
}

@Dao
interface NotificationLogDao {
    @Query("SELECT * FROM notification_logs WHERE userId = :userId ORDER BY createdAt DESC")
    fun getNotifications(userId: Long): Flow<List<NotificationLog>>

    @Query("SELECT COUNT(*) FROM notification_logs WHERE userId = :userId AND isRead = 0")
    fun getUnreadCount(userId: Long): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: NotificationLog): Long

    @Query("UPDATE notification_logs SET isRead = 1 WHERE id = :id")
    suspend fun markRead(id: Long)

    @Query("UPDATE notification_logs SET isRead = 1 WHERE userId = :userId")
    suspend fun markAllRead(userId: Long)
}

@Dao
interface AssetDao {
    @Query("SELECT * FROM assets WHERE userId = :userId")
    fun getAssets(userId: Long): Flow<List<Asset>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(asset: Asset): Long

    @Delete
    suspend fun delete(asset: Asset)
}

@Dao
interface LiabilityDao {
    @Query("SELECT * FROM liabilities WHERE userId = :userId")
    fun getLiabilities(userId: Long): Flow<List<Liability>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(liability: Liability): Long

    @Delete
    suspend fun delete(liability: Liability)
}

@Dao
interface GoalDao {
    @Query("SELECT * FROM goals WHERE userId = :userId ORDER BY deadline ASC")
    fun getGoals(userId: Long): Flow<List<Goal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goal: Goal): Long

    @Update
    suspend fun update(goal: Goal)

    @Delete
    suspend fun delete(goal: Goal)
}

@Dao
interface BillDao {
    @Query("SELECT * FROM bills WHERE userId = :userId ORDER BY dueDate ASC")
    fun getBills(userId: Long): Flow<List<Bill>>

    @Query("SELECT * FROM bills WHERE userId = :userId AND isPaid = 0 AND dueDate <= :timestamp")
    suspend fun getUpcomingBills(userId: Long, timestamp: Long): List<Bill>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bill: Bill): Long

    @Update
    suspend fun update(bill: Bill)

    @Delete
    suspend fun delete(bill: Bill)
}

@Dao
interface ChamaDao {
    @Query("SELECT * FROM chamas")
    fun getAllChamas(): Flow<List<Chama>>

    @Query("SELECT * FROM chamas WHERE id IN (SELECT chamaId FROM chama_members WHERE userId = :userId)")
    fun getUserChamas(userId: Long): Flow<List<Chama>>

    @Query("SELECT * FROM chama_contributions WHERE userId = :userId")
    fun getUserContributions(userId: Long): Flow<List<ChamaContribution>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChama(chama: Chama): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMember(member: ChamaMember)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContribution(contribution: ChamaContribution)
}
