package com.financetracker.ui.insights;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.financetracker.data.models.CategorySummary;
import com.financetracker.databinding.ItemCategoryBreakdownBinding;
import com.financetracker.utils.CurrencyFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0002\u0010\nJ\b\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\rH\u0016J\u001c\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/financetracker/ui/insights/CategoryBreakdownAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/financetracker/ui/insights/CategoryBreakdownAdapter$VH;", "items", "", "Lcom/financetracker/data/models/CategorySummary;", "onCategoryClick", "Lkotlin/Function1;", "", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "colors", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "VH", "app_release"})
public final class CategoryBreakdownAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.financetracker.ui.insights.CategoryBreakdownAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.financetracker.data.models.CategorySummary> items = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onCategoryClick = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> colors = null;
    
    public CategoryBreakdownAdapter(@org.jetbrains.annotations.NotNull()
    java.util.List<com.financetracker.data.models.CategorySummary> items, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onCategoryClick) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.financetracker.ui.insights.CategoryBreakdownAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public int getItemCount() {
        return 0;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.financetracker.ui.insights.CategoryBreakdownAdapter.VH holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/financetracker/ui/insights/CategoryBreakdownAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/financetracker/databinding/ItemCategoryBreakdownBinding;", "(Lcom/financetracker/ui/insights/CategoryBreakdownAdapter;Lcom/financetracker/databinding/ItemCategoryBreakdownBinding;)V", "getB", "()Lcom/financetracker/databinding/ItemCategoryBreakdownBinding;", "app_release"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.financetracker.databinding.ItemCategoryBreakdownBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.financetracker.databinding.ItemCategoryBreakdownBinding b) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.financetracker.databinding.ItemCategoryBreakdownBinding getB() {
            return null;
        }
    }
}