package com.financetracker.data.database;

import androidx.room.*;
import com.financetracker.data.models.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u0016H\'J,\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\'J\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u0018\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u0018\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J$\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#H\'J0\u0010$\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010&J(\u0010\'\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010(J(\u0010)\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010(J,\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010,J$\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010/J,\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\'J,\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u00a7@\u00a2\u0006\u0002\u0010(J\u001c\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\'J\u0016\u00103\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u001c\u00104\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u00a7@\u00a2\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\b\u00a8\u00068"}, d2 = {"Lcom/financetracker/data/database/TransactionDao;", "", "cleanupInvalidTransactions", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "transaction", "Lcom/financetracker/data/models/AppTransaction;", "(Lcom/financetracker/data/models/AppTransaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAll", "findBySmsContent", "rawSms", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findBySmsReference", "smsReference", "getAllSmsReferences", "", "userId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllTransactions", "Lkotlinx/coroutines/flow/Flow;", "getCategoryTotals", "Lcom/financetracker/data/models/CategoryTotal;", "startMs", "endMs", "getLatestAnyBalance", "", "getMerchantSummaries", "Lcom/financetracker/data/models/MerchantSummary;", "getOverallExpense", "getOverallIncome", "getRecentTransactions", "limit", "", "getSpentForCategoryMonth", "categoryId", "(JJJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalExpense", "(JJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalIncome", "getTransactionsByCategorySince", "category", "(JLjava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionsByMerchant", "merchant", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionsByRange", "getTransactionsByRangeOnce", "getTransactionsByUser", "insert", "insertAll", "transactions", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "app_release"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Query(value = "SELECT * FROM transactions ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getAllTransactions();
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getTransactionsByUser(long userId);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId AND date >= :startMs AND date <= :endMs ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getTransactionsByRange(long userId, long startMs, long endMs);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId AND date >= :startMs AND date <= :endMs ORDER BY date DESC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionsByRangeOnce(long userId, long startMs, long endMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.financetracker.data.models.AppTransaction>> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = \'INCOME\' AND date >= :startMs AND date <= :endMs")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalIncome(long userId, long startMs, long endMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = \'EXPENSE\' AND date >= :startMs AND date <= :endMs")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpense(long userId, long startMs, long endMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = \'INCOME\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getOverallIncome(long userId);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = \'EXPENSE\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getOverallExpense(long userId);
    
    @androidx.room.Query(value = "SELECT category, SUM(amount) as total FROM transactions WHERE userId = :userId AND type = \'EXPENSE\' AND date >= :startMs AND date <= :endMs GROUP BY category ORDER BY total DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.CategoryTotal>> getCategoryTotals(long userId, long startMs, long endMs);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE rawSms = :rawSms LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object findBySmsContent(@org.jetbrains.annotations.NotNull()
    java.lang.String rawSms, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.AppTransaction> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE smsReference = :smsReference LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object findBySmsReference(@org.jetbrains.annotations.NotNull()
    java.lang.String smsReference, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.AppTransaction> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId ORDER BY date DESC LIMIT :limit")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getRecentTransactions(long userId, int limit);
    
    @androidx.room.Query(value = "SELECT SUM(amount) FROM transactions WHERE userId = :userId AND type = \'EXPENSE\' AND categoryId = :categoryId AND date >= :startMs AND date <= :endMs")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSpentForCategoryMonth(long userId, long categoryId, long startMs, long endMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertAll(@org.jetbrains.annotations.NotNull()
    java.util.List<com.financetracker.data.models.AppTransaction> transactions, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM transactions")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "DELETE FROM transactions WHERE description LIKE \'%failed%\' OR description LIKE \'%insufficient funds%\' OR description LIKE \'%reversal%\' OR description LIKE \'%Use the M-PESA App%\' OR description LIKE \'%get rewarded%\' OR description LIKE \'%achieve your target%\'")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cleanupInvalidTransactions(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT smsReference FROM transactions WHERE userId = :userId AND smsReference IS NOT NULL")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllSmsReferences(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId AND category = :category AND date >= :startMs")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionsByCategorySince(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String category, long startMs, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.financetracker.data.models.AppTransaction>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE userId = :userId AND merchant = :merchant")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTransactionsByMerchant(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String merchant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.financetracker.data.models.AppTransaction>> $completion);
    
    @androidx.room.Query(value = "SELECT merchant, SUM(amount) as totalSpent, COUNT(*) as count FROM transactions WHERE userId = :userId AND type = \'EXPENSE\' GROUP BY merchant ORDER BY totalSpent DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.MerchantSummary>> getMerchantSummaries(long userId);
    
    @androidx.room.Query(value = "SELECT balanceAfter FROM transactions WHERE userId = :userId AND balanceAfter IS NOT NULL ORDER BY date DESC LIMIT 1")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getLatestAnyBalance(long userId);
}