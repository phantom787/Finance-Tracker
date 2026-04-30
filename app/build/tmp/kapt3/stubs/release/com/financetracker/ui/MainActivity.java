package com.financetracker.ui;

import android.Manifest;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.financetracker.FinanceApp;
import com.financetracker.R;
import com.financetracker.data.sms.SmsImportWorker;
import com.financetracker.data.sms.SmsDirectImporter;
import com.financetracker.databinding.ActivityMainBinding;
import com.financetracker.ui.auth.AuthActivity;
import com.financetracker.utils.PrefsManager;
import com.financetracker.utils.SmsParser;
import com.financetracker.utils.SmsPermissionHelper;
import com.getkeepsafe.taptargetview.TapTarget;
import com.getkeepsafe.taptargetview.TapTargetSequence;
import com.getkeepsafe.taptargetview.TapTargetView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0002J\u001a\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\rH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010\'\u001a\u00020\u001aH\u0002J\b\u0010(\u001a\u00020\u001aH\u0002J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u001aH\u0002J\b\u0010+\u001a\u00020\u001aH\u0016J\u0012\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\b\u0010/\u001a\u00020\u001aH\u0014J\u0010\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\rH\u0002J\b\u00102\u001a\u00020\u001aH\u0002J\b\u00103\u001a\u00020\u001aH\u0002J\b\u00104\u001a\u00020\u001aH\u0002J\b\u00105\u001a\u00020\u001aH\u0002J\b\u00106\u001a\u00020\u001aH\u0002J\u0012\u00107\u001a\u00020\u001a2\b\b\u0002\u00108\u001a\u00020\bH\u0002J\b\u00109\u001a\u00020\u001aH\u0002J\b\u0010:\u001a\u00020\u001aH\u0002J\u0006\u0010;\u001a\u00020\u001aJ\b\u0010<\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/financetracker/ui/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "appLifecycleObserver", "Landroidx/lifecycle/DefaultLifecycleObserver;", "binding", "Lcom/financetracker/databinding/ActivityMainBinding;", "isAppInForeground", "", "navController", "Landroidx/navigation/NavController;", "navMap", "", "", "prefs", "Lcom/financetracker/utils/PrefsManager;", "getPrefs", "()Lcom/financetracker/utils/PrefsManager;", "prefs$delegate", "Lkotlin/Lazy;", "smsPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "smsSetupDone", "checkAndStartTour", "", "delay", "", "checkSecurityLock", "completeTour", "copyToClipboard", "label", "text", "findViewInHierarchy", "Landroid/view/View;", "root", "id", "navigateToBudgetsTour", "navigateToChamaTour", "navigateToInsightsTour", "navigateToTransactionsTour", "observeUnreadCount", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "openMpesaWithAmount", "amount", "openPayPal", "setupDarkModeToggle", "setupDonationSidebar", "setupNavigation", "setupNotificationBadge", "setupSmsImport", "forceShow", "showLogoutDialog", "startComprehensiveTour", "toggleDonationSidebar", "triggerSmsImport", "app_release"})
public final class MainActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.financetracker.databinding.ActivityMainBinding binding;
    private androidx.navigation.NavController navController;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy prefs$delegate = null;
    private boolean smsSetupDone = false;
    private boolean isAppInForeground = false;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.DefaultLifecycleObserver appLifecycleObserver = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.Integer, java.lang.Integer> navMap = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> smsPermissionLauncher = null;
    
    public MainActivity() {
        super();
    }
    
    private final com.financetracker.utils.PrefsManager getPrefs() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void checkAndStartTour(long delay) {
    }
    
    private final void startComprehensiveTour() {
    }
    
    private final void navigateToTransactionsTour() {
    }
    
    private final android.view.View findViewInHierarchy(android.view.View root, int id) {
        return null;
    }
    
    private final void navigateToInsightsTour() {
    }
    
    private final void navigateToBudgetsTour() {
    }
    
    private final void navigateToChamaTour() {
    }
    
    private final void completeTour() {
    }
    
    private final void checkSecurityLock() {
    }
    
    private final void showLogoutDialog() {
    }
    
    private final void setupSmsImport(boolean forceShow) {
    }
    
    private final void triggerSmsImport() {
    }
    
    private final void setupNavigation() {
    }
    
    private final void setupDarkModeToggle() {
    }
    
    private final void setupDonationSidebar() {
    }
    
    public final void toggleDonationSidebar() {
    }
    
    private final void copyToClipboard(java.lang.String label, java.lang.String text) {
    }
    
    private final void openMpesaWithAmount(int amount) {
    }
    
    private final void openPayPal() {
    }
    
    private final void setupNotificationBadge() {
    }
    
    private final void observeUnreadCount() {
    }
    
    @java.lang.Override()
    public void onBackPressed() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
}