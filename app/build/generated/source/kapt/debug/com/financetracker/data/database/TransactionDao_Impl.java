package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.AppTransaction;
import com.financetracker.data.models.CategoryTotal;
import com.financetracker.data.models.MerchantSummary;
import com.financetracker.data.models.TransactionSource;
import com.financetracker.data.models.TransactionType;
import java.lang.Class;
import java.lang.Double;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<AppTransaction> __insertAdapterOfAppTransaction;

  private final Converters __converters = new Converters();

  private final EntityDeleteOrUpdateAdapter<AppTransaction> __deleteAdapterOfAppTransaction;

  private final EntityDeleteOrUpdateAdapter<AppTransaction> __updateAdapterOfAppTransaction;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfAppTransaction = new EntityInsertAdapter<AppTransaction>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `transactions` (`id`,`userId`,`categoryId`,`category`,`amount`,`type`,`description`,`merchant`,`smsSender`,`date`,`source`,`rawSms`,`isDeleted`,`accountNumber`,`balance`,`reference`,`smsReference`,`isAutoImported`,`isSynced`,`balanceAfter`,`transactionCost`,`isPersonTransfer`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final AppTransaction entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getCategoryId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getCategoryId());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getCategory());
        }
        statement.bindDouble(5, entity.getAmount());
        final String _tmp = __converters.fromType(entity.getType());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, _tmp);
        }
        if (entity.getDescription() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getDescription());
        }
        if (entity.getMerchant() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getMerchant());
        }
        if (entity.getSmsSender() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getSmsSender());
        }
        statement.bindLong(10, entity.getDate());
        final String _tmp_1 = __converters.fromSource(entity.getSource());
        if (_tmp_1 == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, _tmp_1);
        }
        if (entity.getRawSms() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getRawSms());
        }
        final int _tmp_2 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        if (entity.getAccountNumber() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getAccountNumber());
        }
        if (entity.getBalance() == null) {
          statement.bindNull(15);
        } else {
          statement.bindDouble(15, entity.getBalance());
        }
        if (entity.getReference() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getReference());
        }
        if (entity.getSmsReference() == null) {
          statement.bindNull(17);
        } else {
          statement.bindText(17, entity.getSmsReference());
        }
        final int _tmp_3 = entity.isAutoImported() ? 1 : 0;
        statement.bindLong(18, _tmp_3);
        final int _tmp_4 = entity.isSynced() ? 1 : 0;
        statement.bindLong(19, _tmp_4);
        if (entity.getBalanceAfter() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getBalanceAfter());
        }
        if (entity.getTransactionCost() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getTransactionCost());
        }
        final int _tmp_5 = entity.isPersonTransfer() ? 1 : 0;
        statement.bindLong(22, _tmp_5);
      }
    };
    this.__deleteAdapterOfAppTransaction = new EntityDeleteOrUpdateAdapter<AppTransaction>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `transactions` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final AppTransaction entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfAppTransaction = new EntityDeleteOrUpdateAdapter<AppTransaction>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transactions` SET `id` = ?,`userId` = ?,`categoryId` = ?,`category` = ?,`amount` = ?,`type` = ?,`description` = ?,`merchant` = ?,`smsSender` = ?,`date` = ?,`source` = ?,`rawSms` = ?,`isDeleted` = ?,`accountNumber` = ?,`balance` = ?,`reference` = ?,`smsReference` = ?,`isAutoImported` = ?,`isSynced` = ?,`balanceAfter` = ?,`transactionCost` = ?,`isPersonTransfer` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final AppTransaction entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getCategoryId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getCategoryId());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getCategory());
        }
        statement.bindDouble(5, entity.getAmount());
        final String _tmp = __converters.fromType(entity.getType());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, _tmp);
        }
        if (entity.getDescription() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getDescription());
        }
        if (entity.getMerchant() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getMerchant());
        }
        if (entity.getSmsSender() == null) {
          statement.bindNull(9);
        } else {
          statement.bindText(9, entity.getSmsSender());
        }
        statement.bindLong(10, entity.getDate());
        final String _tmp_1 = __converters.fromSource(entity.getSource());
        if (_tmp_1 == null) {
          statement.bindNull(11);
        } else {
          statement.bindText(11, _tmp_1);
        }
        if (entity.getRawSms() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getRawSms());
        }
        final int _tmp_2 = entity.isDeleted() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        if (entity.getAccountNumber() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getAccountNumber());
        }
        if (entity.getBalance() == null) {
          statement.bindNull(15);
        } else {
          statement.bindDouble(15, entity.getBalance());
        }
        if (entity.getReference() == null) {
          statement.bindNull(16);
        } else {
          statement.bindText(16, entity.getReference());
        }
        if (entity.getSmsReference() == null) {
          statement.bindNull(17);
        } else {
          statement.bindText(17, entity.getSmsReference());
        }
        final int _tmp_3 = entity.isAutoImported() ? 1 : 0;
        statement.bindLong(18, _tmp_3);
        final int _tmp_4 = entity.isSynced() ? 1 : 0;
        statement.bindLong(19, _tmp_4);
        if (entity.getBalanceAfter() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getBalanceAfter());
        }
        if (entity.getTransactionCost() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getTransactionCost());
        }
        final int _tmp_5 = entity.isPersonTransfer() ? 1 : 0;
        statement.bindLong(22, _tmp_5);
        statement.bindLong(23, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final AppTransaction transaction,
      final Continuation<? super Long> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfAppTransaction.insertAndReturnId(_connection, transaction);
    }, $completion);
  }

  @Override
  public Object insertAll(final List<AppTransaction> transactions,
      final Continuation<? super Unit> $completion) {
    if (transactions == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfAppTransaction.insert(_connection, transactions);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object delete(final AppTransaction transaction,
      final Continuation<? super Unit> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfAppTransaction.handle(_connection, transaction);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final AppTransaction transaction,
      final Continuation<? super Unit> $completion) {
    if (transaction == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfAppTransaction.handle(_connection, transaction);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<AppTransaction>> getAllTransactions() {
    final String _sql = "SELECT * FROM transactions ORDER BY date DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<AppTransaction>> getTransactionsByUser(final long userId) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? ORDER BY date DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<AppTransaction>> getTransactionsByRange(final long userId, final long startMs,
      final long endMs) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? AND date >= ? AND date <= ? ORDER BY date DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, endMs);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getTransactionsByRangeOnce(final long userId, final long startMs, final long endMs,
      final Continuation<? super List<AppTransaction>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? AND date >= ? AND date <= ? ORDER BY date DESC";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, endMs);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalIncome(final long userId, final long startMs, final long endMs,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE userId = ? AND type = 'INCOME' AND date >= ? AND date <= ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, endMs);
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTotalExpense(final long userId, final long startMs, final long endMs,
      final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE userId = ? AND type = 'EXPENSE' AND date >= ? AND date <= ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, endMs);
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<Double> getOverallIncome(final long userId) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE userId = ? AND type = 'INCOME'";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<Double> getOverallExpense(final long userId) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE userId = ? AND type = 'EXPENSE'";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<CategoryTotal>> getCategoryTotals(final long userId, final long startMs,
      final long endMs) {
    final String _sql = "SELECT category, SUM(amount) as total FROM transactions WHERE userId = ? AND type = 'EXPENSE' AND date >= ? AND date <= ? GROUP BY category ORDER BY total DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, endMs);
        final int _columnIndexOfCategory = 0;
        final int _columnIndexOfTotal = 1;
        final List<CategoryTotal> _result = new ArrayList<CategoryTotal>();
        while (_stmt.step()) {
          final CategoryTotal _item;
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpTotal;
          _tmpTotal = _stmt.getDouble(_columnIndexOfTotal);
          _item = new CategoryTotal(_tmpCategory,_tmpTotal);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object findBySmsContent(final String rawSms,
      final Continuation<? super AppTransaction> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE rawSms = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (rawSms == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, rawSms);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final AppTransaction _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _result = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object findBySmsReference(final String smsReference,
      final Continuation<? super AppTransaction> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE smsReference = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (smsReference == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, smsReference);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final AppTransaction _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _result = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<AppTransaction>> getRecentTransactions(final long userId, final int limit) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? ORDER BY date DESC LIMIT ?";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, limit);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getSpentForCategoryMonth(final long userId, final long categoryId,
      final long startMs, final long endMs, final Continuation<? super Double> $completion) {
    final String _sql = "SELECT SUM(amount) FROM transactions WHERE userId = ? AND type = 'EXPENSE' AND categoryId = ? AND date >= ? AND date <= ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, categoryId);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, startMs);
        _argIndex = 4;
        _stmt.bindLong(_argIndex, endMs);
        final Double _result;
        if (_stmt.step()) {
          final Double _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getDouble(0);
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getAllSmsReferences(final long userId,
      final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT smsReference FROM transactions WHERE userId = ? AND smsReference IS NOT NULL";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final List<String> _result = new ArrayList<String>();
        while (_stmt.step()) {
          final String _item;
          if (_stmt.isNull(0)) {
            _item = null;
          } else {
            _item = _stmt.getText(0);
          }
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTransactionsByCategorySince(final long userId, final String category,
      final long startMs, final Continuation<? super List<AppTransaction>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? AND category = ? AND date >= ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        if (category == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, category);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, startMs);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getTransactionsByMerchant(final long userId, final String merchant,
      final Continuation<? super List<AppTransaction>> $completion) {
    final String _sql = "SELECT * FROM transactions WHERE userId = ? AND merchant = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        if (merchant == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, merchant);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfSmsSender = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsSender");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfSource = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "source");
        final int _columnIndexOfRawSms = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rawSms");
        final int _columnIndexOfIsDeleted = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isDeleted");
        final int _columnIndexOfAccountNumber = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "accountNumber");
        final int _columnIndexOfBalance = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balance");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final int _columnIndexOfSmsReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "smsReference");
        final int _columnIndexOfIsAutoImported = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isAutoImported");
        final int _columnIndexOfIsSynced = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSynced");
        final int _columnIndexOfBalanceAfter = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "balanceAfter");
        final int _columnIndexOfTransactionCost = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "transactionCost");
        final int _columnIndexOfIsPersonTransfer = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPersonTransfer");
        final List<AppTransaction> _result = new ArrayList<AppTransaction>();
        while (_stmt.step()) {
          final AppTransaction _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final Long _tmpCategoryId;
          if (_stmt.isNull(_columnIndexOfCategoryId)) {
            _tmpCategoryId = null;
          } else {
            _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          }
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final TransactionType _tmpType;
          final String _tmp;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmp = null;
          } else {
            _tmp = _stmt.getText(_columnIndexOfType);
          }
          _tmpType = __converters.toType(_tmp);
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final String _tmpSmsSender;
          if (_stmt.isNull(_columnIndexOfSmsSender)) {
            _tmpSmsSender = null;
          } else {
            _tmpSmsSender = _stmt.getText(_columnIndexOfSmsSender);
          }
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final TransactionSource _tmpSource;
          final String _tmp_1;
          if (_stmt.isNull(_columnIndexOfSource)) {
            _tmp_1 = null;
          } else {
            _tmp_1 = _stmt.getText(_columnIndexOfSource);
          }
          _tmpSource = __converters.toSource(_tmp_1);
          final String _tmpRawSms;
          if (_stmt.isNull(_columnIndexOfRawSms)) {
            _tmpRawSms = null;
          } else {
            _tmpRawSms = _stmt.getText(_columnIndexOfRawSms);
          }
          final boolean _tmpIsDeleted;
          final int _tmp_2;
          _tmp_2 = (int) (_stmt.getLong(_columnIndexOfIsDeleted));
          _tmpIsDeleted = _tmp_2 != 0;
          final String _tmpAccountNumber;
          if (_stmt.isNull(_columnIndexOfAccountNumber)) {
            _tmpAccountNumber = null;
          } else {
            _tmpAccountNumber = _stmt.getText(_columnIndexOfAccountNumber);
          }
          final Double _tmpBalance;
          if (_stmt.isNull(_columnIndexOfBalance)) {
            _tmpBalance = null;
          } else {
            _tmpBalance = _stmt.getDouble(_columnIndexOfBalance);
          }
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          final String _tmpSmsReference;
          if (_stmt.isNull(_columnIndexOfSmsReference)) {
            _tmpSmsReference = null;
          } else {
            _tmpSmsReference = _stmt.getText(_columnIndexOfSmsReference);
          }
          final boolean _tmpIsAutoImported;
          final int _tmp_3;
          _tmp_3 = (int) (_stmt.getLong(_columnIndexOfIsAutoImported));
          _tmpIsAutoImported = _tmp_3 != 0;
          final boolean _tmpIsSynced;
          final int _tmp_4;
          _tmp_4 = (int) (_stmt.getLong(_columnIndexOfIsSynced));
          _tmpIsSynced = _tmp_4 != 0;
          final Double _tmpBalanceAfter;
          if (_stmt.isNull(_columnIndexOfBalanceAfter)) {
            _tmpBalanceAfter = null;
          } else {
            _tmpBalanceAfter = _stmt.getDouble(_columnIndexOfBalanceAfter);
          }
          final Double _tmpTransactionCost;
          if (_stmt.isNull(_columnIndexOfTransactionCost)) {
            _tmpTransactionCost = null;
          } else {
            _tmpTransactionCost = _stmt.getDouble(_columnIndexOfTransactionCost);
          }
          final boolean _tmpIsPersonTransfer;
          final int _tmp_5;
          _tmp_5 = (int) (_stmt.getLong(_columnIndexOfIsPersonTransfer));
          _tmpIsPersonTransfer = _tmp_5 != 0;
          _item = new AppTransaction(_tmpId,_tmpUserId,_tmpCategoryId,_tmpCategory,_tmpAmount,_tmpType,_tmpDescription,_tmpMerchant,_tmpSmsSender,_tmpDate,_tmpSource,_tmpRawSms,_tmpIsDeleted,_tmpAccountNumber,_tmpBalance,_tmpReference,_tmpSmsReference,_tmpIsAutoImported,_tmpIsSynced,_tmpBalanceAfter,_tmpTransactionCost,_tmpIsPersonTransfer);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Flow<List<MerchantSummary>> getMerchantSummaries(final long userId) {
    final String _sql = "SELECT merchant, SUM(amount) as totalSpent, COUNT(*) as count FROM transactions WHERE userId = ? AND type = 'EXPENSE' GROUP BY merchant ORDER BY totalSpent DESC";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfMerchant = 0;
        final int _columnIndexOfTotalSpent = 1;
        final int _columnIndexOfCount = 2;
        final List<MerchantSummary> _result = new ArrayList<MerchantSummary>();
        while (_stmt.step()) {
          final MerchantSummary _item;
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final double _tmpTotalSpent;
          _tmpTotalSpent = _stmt.getDouble(_columnIndexOfTotalSpent);
          final long _tmpCount;
          _tmpCount = _stmt.getLong(_columnIndexOfCount);
          _item = new MerchantSummary(_tmpMerchant,_tmpTotalSpent,_tmpCount);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<Double> getLatestAnyBalance(final long userId) {
    final String _sql = "SELECT balanceAfter FROM transactions WHERE userId = ? AND balanceAfter IS NOT NULL ORDER BY date DESC LIMIT 1";
    return FlowUtil.createFlow(__db, false, new String[] {"transactions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final Double _result;
        if (_stmt.step()) {
          if (_stmt.isNull(0)) {
            _result = null;
          } else {
            _result = _stmt.getDouble(0);
          }
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object deleteAll(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM transactions";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object cleanupInvalidTransactions(final Continuation<? super Unit> $completion) {
    final String _sql = "DELETE FROM transactions WHERE description LIKE '%failed%' OR description LIKE '%insufficient funds%' OR description LIKE '%reversal%' OR description LIKE '%Use the M-PESA App%' OR description LIKE '%get rewarded%' OR description LIKE '%achieve your target%'";
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        _stmt.step();
        return Unit.INSTANCE;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
