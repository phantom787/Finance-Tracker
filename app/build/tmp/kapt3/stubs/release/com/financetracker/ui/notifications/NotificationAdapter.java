package com.financetracker.ui.notifications;

import android.os.Bundle;
import android.view.*;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.financetracker.FinanceApp;
import com.financetracker.data.models.NotificationLog;
import com.financetracker.databinding.FragmentNotificationsBinding;
import com.financetracker.databinding.ItemNotificationBinding;
import com.financetracker.utils.DateUtils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0010\u0011B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00062\n\u0010\t\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/financetracker/ui/notifications/NotificationAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/financetracker/data/models/NotificationLog;", "Lcom/financetracker/ui/notifications/NotificationAdapter$VH;", "onClick", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "h", "pos", "", "onCreateViewHolder", "p", "Landroid/view/ViewGroup;", "t", "DiffCB", "VH", "app_release"})
public final class NotificationAdapter extends androidx.recyclerview.widget.ListAdapter<com.financetracker.data.models.NotificationLog, com.financetracker.ui.notifications.NotificationAdapter.VH> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.financetracker.data.models.NotificationLog, kotlin.Unit> onClick = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.ui.notifications.NotificationAdapter.DiffCB DiffCB = null;
    
    public NotificationAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.financetracker.data.models.NotificationLog, kotlin.Unit> onClick) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.financetracker.ui.notifications.NotificationAdapter.VH onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup p, int t) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.financetracker.ui.notifications.NotificationAdapter.VH h, int pos) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/financetracker/ui/notifications/NotificationAdapter$DiffCB;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/financetracker/data/models/NotificationLog;", "()V", "areContentsTheSame", "", "a", "b", "areItemsTheSame", "app_release"})
    public static final class DiffCB extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.financetracker.data.models.NotificationLog> {
        
        private DiffCB() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.financetracker.data.models.NotificationLog a, @org.jetbrains.annotations.NotNull()
        com.financetracker.data.models.NotificationLog b) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.financetracker.data.models.NotificationLog a, @org.jetbrains.annotations.NotNull()
        com.financetracker.data.models.NotificationLog b) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b"}, d2 = {"Lcom/financetracker/ui/notifications/NotificationAdapter$VH;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/financetracker/databinding/ItemNotificationBinding;", "(Lcom/financetracker/ui/notifications/NotificationAdapter;Lcom/financetracker/databinding/ItemNotificationBinding;)V", "getB", "()Lcom/financetracker/databinding/ItemNotificationBinding;", "bind", "", "n", "Lcom/financetracker/data/models/NotificationLog;", "app_release"})
    public final class VH extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.financetracker.databinding.ItemNotificationBinding b = null;
        
        public VH(@org.jetbrains.annotations.NotNull()
        com.financetracker.databinding.ItemNotificationBinding b) {
            super(null);
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.financetracker.databinding.ItemNotificationBinding getB() {
            return null;
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.financetracker.data.models.NotificationLog n) {
        }
    }
}