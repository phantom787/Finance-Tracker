package com.financetracker.data.repository;

import com.financetracker.data.database.AppDatabase;
import com.financetracker.data.models.*;
import kotlinx.coroutines.flow.Flow;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"H\u0086@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\'H\u0086@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020/H\u0086@\u00a2\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u000203H\u0086@\u00a2\u0006\u0002\u00104J\u0016\u00105\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0016\u00106\u001a\u00020%2\u0006\u00107\u001a\u000208H\u0086@\u00a2\u0006\u0002\u00109J\u0016\u0010:\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,J\u0016\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010>J\u0012\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0A0@J\u0012\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0A0@J\u0012\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0A0@J\u001a\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u001a\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u001a\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0A0@2\u0006\u0010D\u001a\u00020\u001cJ*\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080A0@2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JJ\"\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080A0@2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JJ\u0018\u0010M\u001a\u0004\u0018\u00010\"2\u0006\u0010N\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010PJ*\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0A0@2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001c2\u0006\u0010T\u001a\u00020\u001cJ\u0010\u0010U\u001a\u0004\u0018\u000103H\u0086@\u00a2\u0006\u0002\u0010VJ\u001a\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u0016\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0@2\u0006\u0010D\u001a\u00020\u001cJ\u001a\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0A0@2\u0006\u0010D\u001a\u00020\u001cJ \u0010\\\u001a\u0004\u0018\u00010]2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010_J\u001a\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0A0@2\u0006\u0010D\u001a\u00020\u001cJ$\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0c2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JH\u0002J5\u0010d\u001a\b\u0012\u0004\u0012\u00020e0@2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020J2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010g\u00a2\u0006\u0002\u0010hJ\u001a\u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020j0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020Y0@2\u0006\u0010D\u001a\u00020\u001cJ\u001a\u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u0014\u0010n\u001a\b\u0012\u0004\u0012\u00020Y0@2\u0006\u0010D\u001a\u00020\u001cJ\u0016\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0@2\u0006\u0010D\u001a\u00020\u001cJ\u0016\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Y0@2\u0006\u0010D\u001a\u00020\u001cJ$\u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0A0@2\u0006\u0010D\u001a\u00020\u001c2\b\b\u0002\u0010r\u001a\u00020JJ.\u0010s\u001a\u00020Y2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010t\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JH\u0086@\u00a2\u0006\u0002\u0010uJ\"\u0010v\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010c0@2\u0006\u0010D\u001a\u00020\u001cJ*\u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0A0@2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020JJ*\u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0A0@2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010S\u001a\u00020\u001c2\u0006\u0010T\u001a\u00020\u001cJ\u0014\u0010y\u001a\b\u0012\u0004\u0012\u00020J0@2\u0006\u0010D\u001a\u00020\u001cJ$\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001e0A2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010|J\u0018\u0010}\u001a\u0004\u0018\u0001032\u0006\u0010~\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u007fJ\u001a\u0010\u0080\u0001\u001a\u0004\u0018\u0001032\u0007\u0010\u0081\u0001\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010PJ\u001b\u0010\u0082\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u001b\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\'0A0@2\u0006\u0010D\u001a\u00020\u001cJ\u0017\u0010\u0084\u0001\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010>J\u001f\u0010\u0085\u0001\u001a\u00020%2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020=0AH\u0086@\u00a2\u0006\u0003\u0010\u0087\u0001J\u0018\u0010\u0088\u0001\u001a\u00020g2\u0007\u0010\u0089\u0001\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010PJ\u001a\u0010\u008a\u0001\u001a\u00020g2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010OH\u0086@\u00a2\u0006\u0002\u0010PJ\u0018\u0010\u008c\u0001\u001a\u00020g2\u0007\u0010\u0089\u0001\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010PJ\u001a\u0010\u008d\u0001\u001a\u00020%2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0086@\u00a2\u0006\u0003\u0010\u0090\u0001J\u0017\u0010\u0091\u0001\u001a\u00020%2\u0006\u0010D\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u007fJ\u0017\u0010\u0092\u0001\u001a\u00020%2\u0006\u0010~\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010\u007fJ)\u0010\u0093\u0001\u001a\u00020%2\u0006\u0010D\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020O2\u0007\u0010\u0094\u0001\u001a\u00020\"H\u0086@\u00a2\u0006\u0003\u0010\u0095\u0001J\u0017\u0010\u0096\u0001\u001a\u00020\u001c2\u0006\u00107\u001a\u000208H\u0086@\u00a2\u0006\u0002\u00109J\u0017\u0010\u0097\u0001\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0017\u0010\u0098\u0001\u001a\u00020%2\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,J\u0017\u0010\u0099\u0001\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010>J\u0017\u0010\u009a\u0001\u001a\u00020%2\u0006\u00102\u001a\u000203H\u0086@\u00a2\u0006\u0002\u00104R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u009b\u0001"}, d2 = {"Lcom/financetracker/data/repository/FinanceRepository;", "", "db", "Lcom/financetracker/data/database/AppDatabase;", "(Lcom/financetracker/data/database/AppDatabase;)V", "assetDao", "Lcom/financetracker/data/database/AssetDao;", "billDao", "Lcom/financetracker/data/database/BillDao;", "budgetDao", "Lcom/financetracker/data/database/BudgetDao;", "categoryDao", "Lcom/financetracker/data/database/CategoryDao;", "categoryMapDao", "Lcom/financetracker/data/database/CategoryMapDao;", "chamaDao", "Lcom/financetracker/data/database/ChamaDao;", "goalDao", "Lcom/financetracker/data/database/GoalDao;", "liabilityDao", "Lcom/financetracker/data/database/LiabilityDao;", "notificationLogDao", "Lcom/financetracker/data/database/NotificationLogDao;", "txnDao", "Lcom/financetracker/data/database/TransactionDao;", "userDao", "Lcom/financetracker/data/database/UserDao;", "addBill", "", "bill", "Lcom/financetracker/data/models/Bill;", "(Lcom/financetracker/data/models/Bill;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCategory", "category", "Lcom/financetracker/data/models/Category;", "(Lcom/financetracker/data/models/Category;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addContribution", "", "contribution", "Lcom/financetracker/data/models/ChamaContribution;", "(Lcom/financetracker/data/models/ChamaContribution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addGoal", "goal", "Lcom/financetracker/data/models/Goal;", "(Lcom/financetracker/data/models/Goal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createChama", "chama", "Lcom/financetracker/data/models/Chama;", "(Lcom/financetracker/data/models/Chama;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createUser", "user", "Lcom/financetracker/data/models/User;", "(Lcom/financetracker/data/models/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBill", "deleteBudget", "budget", "Lcom/financetracker/data/models/Budget;", "(Lcom/financetracker/data/models/Budget;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGoal", "deleteTransaction", "t", "Lcom/financetracker/data/models/AppTransaction;", "(Lcom/financetracker/data/models/AppTransaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllCategories", "Lkotlinx/coroutines/flow/Flow;", "", "getAllChamas", "getAllTransactions", "userId", "getAssets", "Lcom/financetracker/data/models/Asset;", "getBills", "getBudgetsByMonth", "month", "", "year", "getBudgetsForMonth", "getCategoryByName", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDailyTrends", "Lcom/financetracker/data/models/DailyTrend;", "start", "end", "getFirstUser", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGoals", "getLatestMpesaBalance", "", "getLiabilities", "Lcom/financetracker/data/models/Liability;", "getMapForMerchant", "Lcom/financetracker/data/models/CategoryMap;", "merchant", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMerchantSummaries", "Lcom/financetracker/data/models/MerchantSummary;", "getMonthRange", "Lkotlin/Pair;", "getMonthlyInsightFlow", "Lcom/financetracker/data/models/MonthlyInsight;", "isSynced", "", "(JIILjava/lang/Boolean;)Lkotlinx/coroutines/flow/Flow;", "getMonthlyTrends", "Lcom/financetracker/data/models/MonthlyTrend;", "getNetWorth", "getNotifications", "Lcom/financetracker/data/models/NotificationLog;", "getOverallBalance", "getOverallExpense", "getOverallIncome", "getRecentTransactions", "limit", "getSpentForCategory", "categoryId", "(JJIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionDateRange", "getTransactionsByMonth", "getTransactionsByRange", "getUnreadCount", "getUpcomingBills", "timestamp", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserByEmail", "email", "getUserChamas", "getUserContributions", "insertTransaction", "insertTransactions", "list", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDuplicate", "rawSms", "isDuplicateReference", "smsReference", "isDuplicateSms", "joinChama", "member", "Lcom/financetracker/data/models/ChamaMember;", "(Lcom/financetracker/data/models/ChamaMember;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAllRead", "markRead", "recategorizeMerchant", "newCategory", "(JLjava/lang/String;Lcom/financetracker/data/models/Category;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBudget", "updateBill", "updateGoal", "updateTransaction", "updateUser", "app_release"})
public final class FinanceRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.TransactionDao txnDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.BudgetDao budgetDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.CategoryDao categoryDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.NotificationLogDao notificationLogDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.AssetDao assetDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.LiabilityDao liabilityDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.GoalDao goalDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.BillDao billDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.CategoryMapDao categoryMapDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.database.ChamaDao chamaDao = null;
    
    public FinanceRepository(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.database.AppDatabase db) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUser(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserByEmail(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createUser(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.User user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getFirstUser(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateUser(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.User user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertTransaction(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction t, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertTransactions(@org.jetbrains.annotations.NotNull()
    java.util.List<com.financetracker.data.models.AppTransaction> list, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTransaction(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction t, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.AppTransaction t, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getAllTransactions() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getAllTransactions(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getRecentTransactions(long userId, int limit) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getTransactionsByMonth(long userId, int month, int year) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object isDuplicateSms(@org.jetbrains.annotations.NotNull()
    java.lang.String rawSms, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object isDuplicate(@org.jetbrains.annotations.NotNull()
    java.lang.String rawSms, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object isDuplicateReference(@org.jetbrains.annotations.Nullable()
    java.lang.String smsReference, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSpentForCategory(long userId, long categoryId, int month, int year, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Double> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> getOverallBalance(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> getOverallIncome(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> getOverallExpense(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> getLatestMpesaBalance(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.MerchantSummary>> getMerchantSummaries(long userId) {
        return null;
    }
    
    /**
     * Updates a transaction's category and LEARN this pattern for future/past transactions.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object recategorizeMerchant(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String merchant, @org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Category newCategory, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Category>> getAllCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategoryByName(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.Category> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCategory(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Category category, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMapForMerchant(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String merchant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.CategoryMap> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object setBudget(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Budget budget, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteBudget(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Budget budget, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Budget>> getBudgetsForMonth(int month, int year) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Budget>> getBudgetsByMonth(long userId, int month, int year) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Asset>> getAssets(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Liability>> getLiabilities(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Double> getNetWorth(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Goal>> getGoals(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addGoal(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Goal goal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateGoal(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Goal goal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteGoal(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Goal goal, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Bill>> getBills(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addBill(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Bill bill, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateBill(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Bill bill, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteBill(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Bill bill, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUpcomingBills(long userId, long timestamp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.financetracker.data.models.Bill>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.NotificationLog>> getNotifications(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getUnreadCount(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markRead(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markAllRead(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Chama>> getAllChamas() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Chama>> getUserChamas(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.ChamaContribution>> getUserContributions(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Chama chama, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object joinChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.ChamaMember member, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addContribution(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.ChamaContribution contribution, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<com.financetracker.data.models.MonthlyInsight> getMonthlyInsightFlow(long userId, int month, int year, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean isSynced) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<kotlin.Pair<java.lang.Long, java.lang.Long>> getTransactionDateRange(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.AppTransaction>> getTransactionsByRange(long userId, long start, long end) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.MonthlyTrend>> getMonthlyTrends(long userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.DailyTrend>> getDailyTrends(long userId, long start, long end) {
        return null;
    }
    
    private final kotlin.Pair<java.lang.Long, java.lang.Long> getMonthRange(int month, int year) {
        return null;
    }
}