package com.financetracker.data.sms;

import android.content.Context;
import android.util.Log;
import com.financetracker.data.models.TransactionSource;
import com.financetracker.data.models.TransactionType;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\"\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u0007H\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007J(\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020&J\"\u0010(\u001a\u0004\u0018\u00010$2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020\u0007H\u0002J\f\u0010)\u001a\u00020\u0007*\u00020\u0007H\u0002J\f\u0010*\u001a\u00020+*\u00020\u0007H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/financetracker/data/sms/SmsParser;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "IGNORE_KEYWORDS", "", "", "TAG", "genericAmount", "Lkotlin/text/Regex;", "genericRefPattern", "initialCategoryMap", "", "mpesaAirtime", "mpesaBalance", "mpesaDeposit", "mpesaPaybill", "mpesaPayment", "mpesaReceived", "mpesaSent", "mpesaTxCost", "mpesaWithdraw", "pochiReceive", "pochiSend", "pochiToMpesaMove", "transferFromMpesa", "transferToMpesa", "guessCategory", "merchant", "body", "default", "isFinancialSms", "", "sender", "parse", "Lcom/financetracker/data/sms/ParsedSms;", "date", "", "smsId", "parseMpesa", "normalizemerchant", "toAmount", "", "app_release"})
public final class SmsParser {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String TAG = "SmsParser";
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> IGNORE_KEYWORDS = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex genericRefPattern = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex genericAmount = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaBalance = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaTxCost = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaSent = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaReceived = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaPayment = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaPaybill = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaWithdraw = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaAirtime = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex transferToMpesa = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex transferFromMpesa = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex pochiSend = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex pochiReceive = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex pochiToMpesaMove = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex mpesaDeposit = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, java.util.List<java.lang.String>> initialCategoryMap = null;
    
    public SmsParser(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    public final boolean isFinancialSms(@org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.financetracker.data.sms.ParsedSms parse(@org.jetbrains.annotations.NotNull()
    java.lang.String sender, @org.jetbrains.annotations.NotNull()
    java.lang.String body, long date, long smsId) {
        return null;
    }
    
    private final com.financetracker.data.sms.ParsedSms parseMpesa(java.lang.String body, long date, java.lang.String smsId) {
        return null;
    }
    
    private final java.lang.String guessCategory(java.lang.String merchant, java.lang.String body, java.lang.String p2_772401952) {
        return null;
    }
    
    private final java.lang.String normalizemerchant(java.lang.String $this$normalizemerchant) {
        return null;
    }
    
    private final double toAmount(java.lang.String $this$toAmount) {
        return 0.0;
    }
}