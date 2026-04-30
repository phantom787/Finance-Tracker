package com.financetracker.utils;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.FileProvider;
import com.financetracker.data.models.AppTransaction;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002\u00a8\u0006\r"}, d2 = {"Lcom/financetracker/utils/DataExportHelper;", "", "()V", "exportTransactionsToCsv", "", "context", "Landroid/content/Context;", "transactions", "", "Lcom/financetracker/data/models/AppTransaction;", "shareFile", "file", "Ljava/io/File;", "app_release"})
public final class DataExportHelper {
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.utils.DataExportHelper INSTANCE = null;
    
    private DataExportHelper() {
        super();
    }
    
    public final void exportTransactionsToCsv(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.util.List<com.financetracker.data.models.AppTransaction> transactions) {
    }
    
    private final void shareFile(android.content.Context context, java.io.File file) {
    }
}