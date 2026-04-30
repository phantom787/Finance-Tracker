package com.financetracker.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.Glide;
import com.financetracker.FinanceApp;
import com.financetracker.R;
import com.financetracker.data.models.User;
import com.financetracker.databinding.ActivityAuthBinding;
import com.financetracker.ui.MainActivity;
import java.security.MessageDigest;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\tH\u0002J\b\u0010\u0013\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\tH\u0002J\u0012\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0006H\u0002J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\fH\u0002J\b\u0010\u0019\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/financetracker/ui/auth/AuthActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/financetracker/databinding/ActivityAuthBinding;", "isLoginMode", "", "isReAuth", "goToMain", "", "justRegistered", "hashPassword", "", "password", "isPasswordValid", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "performLogin", "performRegister", "setupListeners", "showBiometricPrompt", "isAutoStart", "showTopError", "message", "updateUiMode", "app_release"})
public final class AuthActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.financetracker.databinding.ActivityAuthBinding binding;
    private boolean isLoginMode = true;
    private boolean isReAuth = false;
    
    public AuthActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupListeners() {
    }
    
    private final void updateUiMode() {
    }
    
    private final void showTopError(java.lang.String message) {
    }
    
    private final void performLogin() {
    }
    
    private final boolean isPasswordValid(java.lang.String password) {
        return false;
    }
    
    private final void performRegister() {
    }
    
    private final void showBiometricPrompt(boolean isAutoStart) {
    }
    
    private final void goToMain(boolean justRegistered) {
    }
    
    private final java.lang.String hashPassword(java.lang.String password) {
        return null;
    }
}