package com.financetracker.data.models;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import androidx.room.Index;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/financetracker/data/models/TransactionSource;", "", "(Ljava/lang/String;I)V", "MANUAL", "SMS", "MPESA", "BANK", "AIRTEL", "app_release"})
public enum TransactionSource {
    /*public static final*/ MANUAL /* = new MANUAL() */,
    /*public static final*/ SMS /* = new SMS() */,
    /*public static final*/ MPESA /* = new MPESA() */,
    /*public static final*/ BANK /* = new BANK() */,
    /*public static final*/ AIRTEL /* = new AIRTEL() */;
    
    TransactionSource() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.financetracker.data.models.TransactionSource> getEntries() {
        return null;
    }
}