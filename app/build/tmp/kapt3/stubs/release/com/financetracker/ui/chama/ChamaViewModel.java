package com.financetracker.ui.chama;

import android.app.Application;
import androidx.lifecycle.*;
import com.financetracker.FinanceApp;
import com.financetracker.data.models.*;
import com.financetracker.utils.NotificationHelper;
import kotlinx.coroutines.flow.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020\u0017J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001aJ\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u000fJ\u0016\u0010\'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0017J\u000e\u0010*\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001aR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R#\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u000e0\r\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013\u00a8\u0006+"}, d2 = {"Lcom/financetracker/ui/chama/ChamaViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "app", "Landroid/app/Application;", "(Landroid/app/Application;)V", "_userId", "Lkotlinx/coroutines/flow/Flow;", "", "financeApp", "Lcom/financetracker/FinanceApp;", "prefs", "Lcom/financetracker/utils/PrefsManager;", "recentContributions", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/financetracker/data/models/ChamaContribution;", "getRecentContributions$annotations", "()V", "getRecentContributions", "()Lkotlinx/coroutines/flow/StateFlow;", "repo", "Lcom/financetracker/data/repository/FinanceRepository;", "totalContributionAmount", "", "getTotalContributionAmount", "userChamas", "Lcom/financetracker/data/models/Chama;", "getUserChamas$annotations", "getUserChamas", "createChama", "", "name", "", "description", "goal", "deleteChama", "chama", "deleteContribution", "contribution", "makeContribution", "chamaId", "amount", "updateChama", "app_release"})
public final class ChamaViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.FinanceApp financeApp = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.data.repository.FinanceRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.financetracker.utils.PrefsManager prefs = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> _userId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.Chama>> userChamas = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.ChamaContribution>> recentContributions = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Double> totalContributionAmount = null;
    
    public ChamaViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application app) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.Chama>> getUserChamas() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getUserChamas$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.financetracker.data.models.ChamaContribution>> getRecentContributions() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.ExperimentalCoroutinesApi.class})
    @java.lang.Deprecated()
    public static void getRecentContributions$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Double> getTotalContributionAmount() {
        return null;
    }
    
    public final void createChama(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String description, double goal) {
    }
    
    public final void updateChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Chama chama) {
    }
    
    public final void deleteChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Chama chama) {
    }
    
    public final void makeContribution(long chamaId, double amount) {
    }
    
    public final void deleteContribution(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.ChamaContribution contribution) {
    }
}