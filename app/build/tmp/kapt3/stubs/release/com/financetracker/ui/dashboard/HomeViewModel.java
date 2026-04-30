package com.financetracker.ui.dashboard;

import androidx.lifecycle.*;
import com.financetracker.data.models.*;
import com.financetracker.data.repository.FinanceRepository;
import com.financetracker.utils.PrefsManager;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.*;
import java.util.*;
import java.util.concurrent.TimeUnit;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J \u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002J\u0016\u0010L\u001a\u00020\u00122\f\u0010M\u001a\b\u0012\u0004\u0012\u00020.0\u0011H\u0002J\u001c\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010M\u001a\b\u0012\u0004\u0012\u00020.0\u0011H\u0002J\u0006\u0010O\u001a\u00020PJ\u0006\u0010Q\u001a\u00020RJ\u000e\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\tJ\u000e\u0010U\u001a\u00020R2\u0006\u0010V\u001a\u00020\rJ\u0016\u0010W\u001a\u00020R2\u0006\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rJ\u0016\u0010Z\u001a\u00020R2\u0006\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rJ\u000e\u0010[\u001a\u00020R2\u0006\u0010\\\u001a\u00020\rR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010\u000b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R/\u0010\u000f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\f0\u00110\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R%\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\f0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00110\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0017R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u00110\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u0015\u001a\u0004\b0\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0017R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0017R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0017R\u001d\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u001108\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0017R%\u0010=\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0017R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\b@\u0010\u0015\u001a\u0004\bA\u0010\u0017R\u001f\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0010\u00a2\u0006\u000e\n\u0000\u0012\u0004\bC\u0010\u0015\u001a\u0004\bD\u0010\u0017R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u001108X\u0082\u0004\u00a2\u0006\b\n\u0000\u0012\u0004\bF\u0010\u0015R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\t0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0017\u00a8\u0006]"}, d2 = {"Lcom/financetracker/ui/dashboard/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/financetracker/data/repository/FinanceRepository;", "prefs", "Lcom/financetracker/utils/PrefsManager;", "(Lcom/financetracker/data/repository/FinanceRepository;Lcom/financetracker/utils/PrefsManager;)V", "_endDate", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_selectedDate", "_selectedMonthSearch", "Lkotlin/Pair;", "", "_startDate", "categorySpending", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "", "getCategorySpending$annotations", "()V", "getCategorySpending", "()Lkotlinx/coroutines/flow/StateFlow;", "dateRange", "getDateRange", "expenditureSummary", "getExpenditureSummary", "insights", "getInsights", "latestMpesaBalance", "getLatestMpesaBalance$annotations", "getLatestMpesaBalance", "monthlyBudget", "Lcom/financetracker/data/models/Budget;", "getMonthlyBudget$annotations", "getMonthlyBudget", "netWorth", "getNetWorth", "overallBalance", "getOverallBalance", "overallExpense", "getOverallExpense", "overallIncome", "getOverallIncome", "recentTransactions", "Lcom/financetracker/data/models/AppTransaction;", "getRecentTransactions$annotations", "getRecentTransactions", "rollingBalance", "getRollingBalance", "rollingExpense", "getRollingExpense", "rollingIncome", "getRollingIncome", "rollingTransactions", "Lkotlinx/coroutines/flow/SharedFlow;", "getRollingTransactions", "()Lkotlinx/coroutines/flow/SharedFlow;", "selectedDate", "getSelectedDate", "selectedMonthSearch", "getSelectedMonthSearch", "spendingForSelectedDate", "getSpendingForSelectedDate$annotations", "getSpendingForSelectedDate", "spendingForSelectedMonth", "getSpendingForSelectedMonth$annotations", "getSpendingForSelectedMonth", "transactionsFlow", "getTransactionsFlow$annotations", "userId", "getUserId", "calculateHealthScore", "income", "expense", "generateDetailedSummary", "txns", "generateInsights", "isTourShown", "", "markTourShown", "", "setSelectedDate", "timestamp", "setSelectedDaysRange", "daysBack", "setSelectedMonthSearch", "month", "year", "setSelectedPeriod", "setSelectedRange", "monthsBack", "app_release"})
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.repository.FinanceRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.utils.PrefsManager prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Long> userId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _startDate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _endDate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Long> _selectedDate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Long> selectedDate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<kotlin.Pair<java.lang.Integer, java.lang.Integer>> _selectedMonthSearch = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<kotlin.Pair<java.lang.Integer, java.lang.Integer>> selectedMonthSearch = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<java.util.List<com.financetracker.data.models.AppTransaction>> transactionsFlow = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> overallBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> overallIncome = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> overallExpense = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> latestMpesaBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> netWorth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<kotlin.Pair<java.lang.Long, java.lang.Long>> dateRange = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<java.util.List<com.financetracker.data.models.AppTransaction>> rollingTransactions = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> rollingIncome = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> rollingExpense = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> rollingBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> expenditureSummary = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<java.lang.String>> insights = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<kotlin.Pair<java.lang.String, java.lang.Double>>> categorySpending = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> spendingForSelectedDate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> spendingForSelectedMonth = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.Budget>> monthlyBudget = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.AppTransaction>> recentTransactions = null;
    
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.repository.FinanceRepository repo, @org.jetbrains.annotations.NotNull()
    com.financetracker.utils.PrefsManager prefs) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Long> getUserId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Long> getSelectedDate() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getSelectedMonthSearch() {
        return null;
    }
    
    public final void setSelectedPeriod(int month, int year) {
    }
    
    public final void setSelectedRange(int monthsBack) {
    }
    
    public final void setSelectedDaysRange(int daysBack) {
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    private static void getTransactionsFlow$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getOverallBalance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getOverallIncome() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getOverallExpense() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getLatestMpesaBalance() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getLatestMpesaBalance$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getNetWorth() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<kotlin.Pair<java.lang.Long, java.lang.Long>> getDateRange() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<java.util.List<com.financetracker.data.models.AppTransaction>> getRollingTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getRollingIncome() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getRollingExpense() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getRollingBalance() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getExpenditureSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<java.lang.String>> getInsights() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<kotlin.Pair<java.lang.String, java.lang.Double>>> getCategorySpending() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getCategorySpending$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getSpendingForSelectedDate() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getSpendingForSelectedDate$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getSpendingForSelectedMonth() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getSpendingForSelectedMonth$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.Budget>> getMonthlyBudget() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getMonthlyBudget$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.AppTransaction>> getRecentTransactions() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getRecentTransactions$annotations() {
    }
    
    public final void setSelectedDate(long timestamp) {
    }
    
    public final void setSelectedMonthSearch(int month, int year) {
    }
    
    public final boolean isTourShown() {
        return false;
    }
    
    public final void markTourShown() {
    }
    
    private final java.lang.String generateDetailedSummary(java.util.List<com.financetracker.data.models.AppTransaction> txns) {
        return null;
    }
    
    private final java.util.List<java.lang.String> generateInsights(java.util.List<com.financetracker.data.models.AppTransaction> txns) {
        return null;
    }
    
    private final int calculateHealthScore(double income, double expense, double netWorth) {
        return 0;
    }
}