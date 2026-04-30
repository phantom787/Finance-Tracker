package com.financetracker.data.database;

import androidx.room.*;
import com.financetracker.data.models.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u001c\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH\'J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH\'J\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2 = {"Lcom/financetracker/data/database/ChamaDao;", "", "getAllChamas", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/financetracker/data/models/Chama;", "getUserChamas", "userId", "", "getUserContributions", "Lcom/financetracker/data/models/ChamaContribution;", "insertChama", "chama", "(Lcom/financetracker/data/models/Chama;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertContribution", "", "contribution", "(Lcom/financetracker/data/models/ChamaContribution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMember", "member", "Lcom/financetracker/data/models/ChamaMember;", "(Lcom/financetracker/data/models/ChamaMember;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"})
@androidx.room.Dao()
public abstract interface ChamaDao {
    
    @androidx.room.Query(value = "SELECT * FROM chamas")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Chama>> getAllChamas();
    
    @androidx.room.Query(value = "SELECT * FROM chamas WHERE id IN (SELECT chamaId FROM chama_members WHERE userId = :userId)")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.Chama>> getUserChamas(long userId);
    
    @androidx.room.Query(value = "SELECT * FROM chama_contributions WHERE userId = :userId")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.financetracker.data.models.ChamaContribution>> getUserContributions(long userId);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertChama(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.Chama chama, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertMember(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.ChamaMember member, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertContribution(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.ChamaContribution contribution, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}