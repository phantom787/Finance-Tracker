package com.financetracker.ui.categories;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.financetracker.FinanceApp;
import com.financetracker.R;
import com.financetracker.data.models.Budget;
import com.financetracker.data.models.Category;
import com.financetracker.databinding.FragmentBudgetsBinding;
import com.financetracker.databinding.ItemBudgetBinding;
import com.financetracker.utils.CurrencyFormatter;
import java.util.Calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000e\u000fB\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/financetracker/ui/categories/BudgetAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/financetracker/ui/categories/BudgetItem;", "Lcom/financetracker/ui/categories/BudgetAdapter$VH;", "()V", "onBindViewHolder", "", "h", "pos", "", "onCreateViewHolder", "p", "Landroid/view/ViewGroup;", "t", "DiffCB", "VH", "app_release"})
public final class BudgetAdapter extends androidx.recyclerview.widget.ListAdapter<com.financetracker.ui.categories.BudgetItem, com.financetracker.ui.categories.BudgetAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.ui.categories.BudgetAdapter.DiffCB DiffCB = null;
    
    public BudgetAdapter() {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.financetracker.ui.categories.BudgetAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup p, int t) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.financetracker.ui.categories.BudgetAdapter.VH h, int pos) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/financetracker/ui/categories/BudgetAdapter$DiffCB;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/financetracker/ui/categories/BudgetItem;", "()V", "areContentsTheSame", "", "a", "b", "areItemsTheSame", "app_release"})
    public static final class DiffCB extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.financetracker.ui.categories.BudgetItem> {
        
        private DiffCB() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.financetracker.ui.categories.BudgetItem a, @org.jetbrains.annotations.NotNull()
        com.financetracker.ui.categories.BudgetItem b) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.financetracker.ui.categories.BudgetItem a, @org.jetbrains.annotations.NotNull()
        com.financetracker.ui.categories.BudgetItem b) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lcom/financetracker/ui/categories/BudgetAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/financetracker/databinding/ItemBudgetBinding;", "(Lcom/financetracker/ui/categories/BudgetAdapter;Lcom/financetracker/databinding/ItemBudgetBinding;)V", "getB", "()Lcom/financetracker/databinding/ItemBudgetBinding;", "bind", "", "item", "Lcom/financetracker/ui/categories/BudgetItem;", "app_release"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.financetracker.databinding.ItemBudgetBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.financetracker.databinding.ItemBudgetBinding b) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.financetracker.databinding.ItemBudgetBinding getB() {
            return null;
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.financetracker.ui.categories.BudgetItem item) {
        }
    }
}