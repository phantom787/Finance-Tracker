package com.financetracker.ui.addtransaction;

import android.os.Bundle;
import android.view.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.financetracker.FinanceApp;
import com.financetracker.data.models.AppTransaction;
import com.financetracker.data.models.Chama;
import com.financetracker.data.models.ChamaContribution;
import com.financetracker.data.models.TransactionSource;
import com.financetracker.data.models.TransactionType;
import com.financetracker.databinding.DialogCreateChamaBinding;
import com.financetracker.databinding.FragmentAddTransactionBinding;
import com.financetracker.utils.AiEngine;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0011H\u0016J\u001a\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/financetracker/ui/addtransaction/AddTransactionFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_b", "Lcom/financetracker/databinding/FragmentAddTransactionBinding;", "b", "getB", "()Lcom/financetracker/databinding/FragmentAddTransactionBinding;", "categories", "", "", "selectedChamaId", "", "Ljava/lang/Long;", "userChamas", "Lcom/financetracker/data/models/Chama;", "createChamaAndSelect", "", "name", "desc", "loadChamas", "onCreateView", "Landroid/view/View;", "i", "Landroid/view/LayoutInflater;", "c", "Landroid/view/ViewGroup;", "s", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "savedInstanceState", "save", "showCreateChamaDialog", "showNoChamaDialog", "updateChamaVisibility", "category", "app_release"})
public final class AddTransactionFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.financetracker.databinding.FragmentAddTransactionBinding _b;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> categories = null;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.financetracker.data.models.Chama> userChamas;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long selectedChamaId;
    
    public AddTransactionFragment() {
        super();
    }
    
    private final com.financetracker.databinding.FragmentAddTransactionBinding getB() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater i, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup c, @org.jetbrains.annotations.Nullable()
    android.os.Bundle s) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void updateChamaVisibility(java.lang.String category) {
    }
    
    private final void showNoChamaDialog() {
    }
    
    private final void showCreateChamaDialog() {
    }
    
    private final void createChamaAndSelect(java.lang.String name, java.lang.String desc) {
    }
    
    private final void loadChamas() {
    }
    
    private final void save() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}