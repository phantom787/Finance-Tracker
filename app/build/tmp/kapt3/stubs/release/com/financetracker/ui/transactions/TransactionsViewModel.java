package com.financetracker.ui.transactions;

import android.app.Application;
import androidx.lifecycle.*;
import com.financetracker.FinanceApp;
import com.financetracker.data.models.*;
import com.financetracker.ui.dashboard.TransactionListItem;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.*;
import java.text.SimpleDateFormat;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007J\u000e\u0010)\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\u0010J\u001a\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u000f0\u00162\u0006\u0010#\u001a\u00020$J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u00100\u001a\u00020\t2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0002J\u0016\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0017J\u0016\u00107\u001a\u00020&2\u0006\u00105\u001a\u00020\u00102\u0006\u00108\u001a\u00020-J\u0010\u00109\u001a\u00020&2\b\u0010:\u001a\u0004\u0018\u00010\u0007J\u0015\u0010;\u001a\u00020&2\b\u0010<\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010=J\u000e\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020\u0007J\u0010\u0010@\u001a\u00020&2\b\u0010A\u001a\u0004\u0018\u00010\fR\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u000f0\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006B"}, d2 = {"Lcom/financetracker/ui/transactions/TransactionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_categoryFilter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_isSyncedFilter", "", "_searchQuery", "_typeFilter", "Lcom/financetracker/data/models/TransactionType;", "allTransactions", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/financetracker/data/models/AppTransaction;", "getAllTransactions$annotations", "()V", "getAllTransactions", "()Lkotlinx/coroutines/flow/StateFlow;", "categories", "Lkotlinx/coroutines/flow/Flow;", "Lcom/financetracker/data/models/Category;", "getCategories", "()Lkotlinx/coroutines/flow/Flow;", "filteredTransactions", "Lcom/financetracker/ui/dashboard/TransactionListItem;", "getFilteredTransactions", "financeApp", "Lcom/financetracker/FinanceApp;", "prefs", "Lcom/financetracker/utils/PrefsManager;", "repo", "Lcom/financetracker/data/repository/FinanceRepository;", "userId", "", "createChama", "", "name", "description", "createNewCategory", "deleteTransaction", "t", "getUserChamas", "Lcom/financetracker/data/models/Chama;", "groupTransactions", "transactions", "isSameDay", "cal1", "Ljava/util/Calendar;", "cal2", "recategorize", "transaction", "newCategory", "recategorizeToChama", "chama", "setCategoryFilter", "cat", "setIsSyncedFilter", "isSynced", "(Ljava/lang/Boolean;)V", "setSearch", "q", "setTypeFilter", "type", "app_release"})
public final class TransactionsViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.FinanceApp financeApp = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.repository.FinanceRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.utils.PrefsManager prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.financetracker.data.models.TransactionType> _typeFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _categoryFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _searchQuery = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isSyncedFilter = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> userId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.AppTransaction>> allTransactions = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.ui.dashboard.TransactionListItem>> filteredTransactions = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Category>> categories = null;
    
    public TransactionsViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.AppTransaction>> getAllTransactions() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getAllTransactions$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.ui.dashboard.TransactionListItem>> getFilteredTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Category>> getCategories() {
        return null;
    }
    
    private final java.util.List<com.financetracker.ui.dashboard.TransactionListItem> groupTransactions(java.util.List<com.financetracker.data.models.AppTransaction> transactions) {
        return null;
    }
    
    private final boolean isSameDay(java.util.Calendar cal1, java.util.Calendar cal2) {
        return false;
    }
    
    public final void setTypeFilter(@org.jetbrains.annotations.Nullable()
    com.financetracker.data.models.TransactionType type) {
    }
    
    public final void setCategoryFilter(@org.jetbrains.annotations.Nullable()
    java.lang.String cat) {
    }
    
    public final void setSearch(@org.jetbrains.annotations.NotNull()
    java.lang.String q) {
    }
    
    public final void setIsSyncedFilter(@org.jetbrains.annotations.Nullable()
    java.lang.Boolean isSynced) {
    }
    
    public final void deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction t) {
    }
    
    public final void recategorize(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction transaction, @org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Category newCategory) {
    }
    
    public final void recategorizeToChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction transaction, @org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Chama chama) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Chama>> getUserChamas(long userId) {
        return null;
    }
    
    public final void createChama(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
    }
    
    public final void createNewCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String name) {
    }
}