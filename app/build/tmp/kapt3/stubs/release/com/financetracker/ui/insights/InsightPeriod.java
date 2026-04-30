package com.financetracker.ui.insights;

import android.app.Application;
import androidx.lifecycle.*;
import com.financetracker.FinanceApp;
import com.financetracker.data.models.*;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.*;
import java.util.Calendar;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"Lcom/financetracker/ui/insights/InsightPeriod;", "", "(Ljava/lang/String;I)V", "THIS_MONTH", "LAST_3_MONTHS", "LAST_6_MONTHS", "THIS_YEAR", "ALL_TIME", "app_release"})
public enum InsightPeriod {
    /*public static final*/ THIS_MONTH /* = new THIS_MONTH() */,
    /*public static final*/ LAST_3_MONTHS /* = new LAST_3_MONTHS() */,
    /*public static final*/ LAST_6_MONTHS /* = new LAST_6_MONTHS() */,
    /*public static final*/ THIS_YEAR /* = new THIS_YEAR() */,
    /*public static final*/ ALL_TIME /* = new ALL_TIME() */;
    
    InsightPeriod() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.financetracker.ui.insights.InsightPeriod> getEntries() {
        return null;
    }
}