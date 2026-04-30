package com.financetracker.ui.transactions;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.*;
import android.widget.*;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.financetracker.FinanceApp;
import com.financetracker.R;
import com.financetracker.data.models.AppTransaction;
import com.financetracker.data.models.Category;
import com.financetracker.data.models.Chama;
import com.financetracker.data.models.TransactionType;
import com.financetracker.databinding.DialogCreateChamaBinding;
import com.financetracker.databinding.FragmentTransactionsBinding;
import com.financetracker.ui.dashboard.TransactionAdapter;
import com.financetracker.ui.dashboard.TransactionListItem;
import com.google.android.material.chip.Chip;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputLayout;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0016H\u0016J\u001a\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u001d2\b\u0010\'\u001a\u0004\u0018\u00010#H\u0016J\b\u0010(\u001a\u00020\u0016H\u0002J\b\u0010)\u001a\u00020\u0016H\u0002J\b\u0010*\u001a\u00020\u0016H\u0002J\u0010\u0010+\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010,\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u001e\u0010.\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u00a8\u00061"}, d2 = {"Lcom/financetracker/ui/transactions/TransactionsFragment;", "Landroidx/fragment/app/Fragment;", "()V", "_b", "Lcom/financetracker/databinding/FragmentTransactionsBinding;", "adapter", "Lcom/financetracker/ui/dashboard/TransactionAdapter;", "allCategories", "", "Lcom/financetracker/data/models/Category;", "b", "getB", "()Lcom/financetracker/databinding/FragmentTransactionsBinding;", "searchJob", "Lkotlinx/coroutines/Job;", "vm", "Lcom/financetracker/ui/transactions/TransactionsViewModel;", "getVm", "()Lcom/financetracker/ui/transactions/TransactionsViewModel;", "vm$delegate", "Lkotlin/Lazy;", "buildCategoryChips", "", "selectedCategory", "", "handleChamaCategorization", "transaction", "Lcom/financetracker/data/models/AppTransaction;", "onCreateView", "Landroid/view/View;", "i", "Landroid/view/LayoutInflater;", "c", "Landroid/view/ViewGroup;", "s", "Landroid/os/Bundle;", "onDestroyView", "onViewCreated", "view", "savedInstanceState", "setupSearch", "setupTypeChips", "showCreateCategoryDialog", "showCreateChamaAndLinkDialog", "showNoChamaDialog", "showRecategorizeDialog", "showSelectChamaDialog", "chamas", "Lcom/financetracker/data/models/Chama;", "app_release"})
public final class TransactionsFragment extends androidx.fragment.app.Fragment {
    @org.jetbrains.annotations.Nullable()
    private com.financetracker.databinding.FragmentTransactionsBinding _b;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy vm$delegate = null;
    private com.financetracker.ui.dashboard.TransactionAdapter adapter;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job searchJob;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.financetracker.data.models.Category> allCategories;
    
    public TransactionsFragment() {
        super();
    }
    
    private final com.financetracker.databinding.FragmentTransactionsBinding getB() {
        return null;
    }
    
    private final com.financetracker.ui.transactions.TransactionsViewModel getVm() {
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
    
    private final void showRecategorizeDialog(com.financetracker.data.models.AppTransaction transaction) {
    }
    
    private final void handleChamaCategorization(com.financetracker.data.models.AppTransaction transaction) {
    }
    
    private final void showSelectChamaDialog(com.financetracker.data.models.AppTransaction transaction, java.util.List<com.financetracker.data.models.Chama> chamas) {
    }
    
    private final void showNoChamaDialog(com.financetracker.data.models.AppTransaction transaction) {
    }
    
    private final void showCreateChamaAndLinkDialog(com.financetracker.data.models.AppTransaction transaction) {
    }
    
    private final void showCreateCategoryDialog() {
    }
    
    private final void buildCategoryChips(java.lang.String selectedCategory) {
    }
    
    private final void setupTypeChips() {
    }
    
    private final void setupSearch() {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
}