package com.financetracker.data.database;

import androidx.room.*;
import com.financetracker.data.models.*;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ \u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/financetracker/data/database/CategoryMapDao;", "", "delete", "", "map", "Lcom/financetracker/data/models/CategoryMap;", "(Lcom/financetracker/data/models/CategoryMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllMaps", "", "userId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMapForMerchant", "merchant", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "app_release"})
@androidx.room.Dao()
public abstract interface CategoryMapDao {
    
    @androidx.room.Query(value = "SELECT * FROM category_maps WHERE userId = :userId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAllMaps(long userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.financetracker.data.models.CategoryMap>> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM category_maps WHERE userId = :userId AND merchant = :merchant LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMapForMerchant(long userId, @org.jetbrains.annotations.NotNull()
    java.lang.String merchant, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.financetracker.data.models.CategoryMap> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.CategoryMap map, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.financetracker.data.models.CategoryMap map, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}