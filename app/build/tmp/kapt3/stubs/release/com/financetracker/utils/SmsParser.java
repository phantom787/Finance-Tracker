package com.financetracker.utils;

import com.financetracker.data.models.TransactionType;
import com.financetracker.data.models.TransactionSource;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J(\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J%\u0010\u001a\u001a\u00020\u0010*\u00020\u00042\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u001c\"\u00020\u0004H\u0002\u00a2\u0006\u0002\u0010\u001dJ\f\u0010\u001e\u001a\u00020\u001f*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/financetracker/utils/SmsParser;", "", "()V", "AMOUNT_PATTERN", "", "BALANCE_REGEX", "Lkotlin/text/Regex;", "COST_REGEX", "CURRENCY_PREFIX", "TAG", "TX_CODE_PATTERN", "categorize", "merchant", "body", "default", "isFinancialSms", "", "sender", "normalizeMerchant", "name", "parse", "Lcom/financetracker/utils/ParsedSms;", "address", "date", "", "smsId", "containsAny", "keywords", "", "(Ljava/lang/String;[Ljava/lang/String;)Z", "toAmount", "", "app_release"})
public final class SmsParser {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "SmsParser";
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex TX_CODE_PATTERN = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CURRENCY_PREFIX = "(?:Ksh|KES)\\.?\\s*";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String AMOUNT_PATTERN = "([\\d,]+(?:\\.\\d{2})?)";
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex BALANCE_REGEX = null;
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.text.Regex COST_REGEX = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.financetracker.utils.SmsParser INSTANCE = null;
    
    private SmsParser() {
        super();
    }
    
    public final boolean isFinancialSms(@org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.financetracker.utils.ParsedSms parse(@org.jetbrains.annotations.NotNull()
    java.lang.String body, @org.jetbrains.annotations.NotNull()
    java.lang.String address, long date, long smsId) {
        return null;
    }
    
    private final double toAmount(java.lang.String $this$toAmount) {
        return 0.0;
    }
    
    private final java.lang.String normalizeMerchant(java.lang.String name) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String categorize(@org.jetbrains.annotations.NotNull()
    java.lang.String merchant, @org.jetbrains.annotations.NotNull()
    java.lang.String body, @org.jetbrains.annotations.NotNull()
    java.lang.String p2_772401952) {
        return null;
    }
    
    private final boolean containsAny(java.lang.String $this$containsAny, java.lang.String... keywords) {
        return false;
    }
}