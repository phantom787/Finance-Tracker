package com.financetracker.ui.budgets;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.financetracker.data.models.Budget;
import com.financetracker.databinding.ItemBudgetBinding;
import com.financetracker.utils.CurrencyFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0017B;\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001c\u0010\u0010\u001a\u00020\f2\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u001c\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/financetracker/ui/budgets/BudgetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/financetracker/ui/budgets/BudgetAdapter$VH;", "budgets", "", "Lcom/financetracker/data/models/Budget;", "spending", "", "", "", "onDelete", "Lkotlin/Function1;", "", "(Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "h", "i", "onCreateViewHolder", "p", "Landroid/view/ViewGroup;", "t", "VH", "app_release"})
public final class BudgetAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.financetracker.ui.budgets.BudgetAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.financetracker.data.models.Budget> budgets = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.Long, java.lang.Double> spending = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.financetracker.data.models.Budget, kotlin.Unit> onDelete = null;
    
    public BudgetAdapter(@org.jetbrains.annotations.NotNull()
    java.util.List<com.financetracker.data.models.Budget> budgets, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.Long, java.lang.Double> spending, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.financetracker.data.models.Budget, kotlin.Unit> onDelete) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.financetracker.ui.budgets.BudgetAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup p, int t) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.financetracker.ui.budgets.BudgetAdapter.VH h, int i) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/financetracker/ui/budgets/BudgetAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/financetracker/databinding/ItemBudgetBinding;", "(Lcom/financetracker/ui/budgets/BudgetAdapter;Lcom/financetracker/databinding/ItemBudgetBinding;)V", "getB", "()Lcom/financetracker/databinding/ItemBudgetBinding;", "app_release"})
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
    }
}