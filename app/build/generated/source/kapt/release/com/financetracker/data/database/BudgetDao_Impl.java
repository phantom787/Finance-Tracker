package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Budget;
import java.lang.Class;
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
public final class BudgetDao_Impl implements BudgetDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Budget> __insertAdapterOfBudget;

  private final EntityDeleteOrUpdateAdapter<Budget> __deleteAdapterOfBudget;

  private final EntityDeleteOrUpdateAdapter<Budget> __updateAdapterOfBudget;

  public BudgetDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfBudget = new EntityInsertAdapter<Budget>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `budgets` (`id`,`userId`,`categoryId`,`limitAmount`,`month`,`year`,`alertThreshold`,`isCrucial`,`minSpendAmount`,`rolloverFromPreviousMonth`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Budget entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getCategoryId());
        statement.bindDouble(4, entity.getLimitAmount());
        statement.bindLong(5, entity.getMonth());
        statement.bindLong(6, entity.getYear());
        statement.bindDouble(7, entity.getAlertThreshold());
        final int _tmp = entity.isCrucial() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindDouble(9, entity.getMinSpendAmount());
        statement.bindDouble(10, entity.getRolloverFromPreviousMonth());
      }
    };
    this.__deleteAdapterOfBudget = new EntityDeleteOrUpdateAdapter<Budget>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `budgets` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Budget entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfBudget = new EntityDeleteOrUpdateAdapter<Budget>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `budgets` SET `id` = ?,`userId` = ?,`categoryId` = ?,`limitAmount` = ?,`month` = ?,`year` = ?,`alertThreshold` = ?,`isCrucial` = ?,`minSpendAmount` = ?,`rolloverFromPreviousMonth` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Budget entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getCategoryId());
        statement.bindDouble(4, entity.getLimitAmount());
        statement.bindLong(5, entity.getMonth());
        statement.bindLong(6, entity.getYear());
        statement.bindDouble(7, entity.getAlertThreshold());
        final int _tmp = entity.isCrucial() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindDouble(9, entity.getMinSpendAmount());
        statement.bindDouble(10, entity.getRolloverFromPreviousMonth());
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object upsert(final Budget budget, final Continuation<? super Long> $completion) {
    if (budget == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfBudget.insertAndReturnId(_connection, budget);
    }, $completion);
  }

  @Override
  public Object delete(final Budget budget, final Continuation<? super Unit> $completion) {
    if (budget == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfBudget.handle(_connection, budget);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final Budget budget, final Continuation<? super Unit> $completion) {
    if (budget == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfBudget.handle(_connection, budget);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Budget>> getBudgetsByMonth(final int month, final int year) {
    final String _sql = "SELECT * FROM budgets WHERE month = ? AND year = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"budgets"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, month);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, year);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfLimitAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "limitAmount");
        final int _columnIndexOfMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "month");
        final int _columnIndexOfYear = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "year");
        final int _columnIndexOfAlertThreshold = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alertThreshold");
        final int _columnIndexOfIsCrucial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCrucial");
        final int _columnIndexOfMinSpendAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minSpendAmount");
        final int _columnIndexOfRolloverFromPreviousMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rolloverFromPreviousMonth");
        final List<Budget> _result = new ArrayList<Budget>();
        while (_stmt.step()) {
          final Budget _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final double _tmpLimitAmount;
          _tmpLimitAmount = _stmt.getDouble(_columnIndexOfLimitAmount);
          final int _tmpMonth;
          _tmpMonth = (int) (_stmt.getLong(_columnIndexOfMonth));
          final int _tmpYear;
          _tmpYear = (int) (_stmt.getLong(_columnIndexOfYear));
          final double _tmpAlertThreshold;
          _tmpAlertThreshold = _stmt.getDouble(_columnIndexOfAlertThreshold);
          final boolean _tmpIsCrucial;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCrucial));
          _tmpIsCrucial = _tmp != 0;
          final double _tmpMinSpendAmount;
          _tmpMinSpendAmount = _stmt.getDouble(_columnIndexOfMinSpendAmount);
          final double _tmpRolloverFromPreviousMonth;
          _tmpRolloverFromPreviousMonth = _stmt.getDouble(_columnIndexOfRolloverFromPreviousMonth);
          _item = new Budget(_tmpId,_tmpUserId,_tmpCategoryId,_tmpLimitAmount,_tmpMonth,_tmpYear,_tmpAlertThreshold,_tmpIsCrucial,_tmpMinSpendAmount,_tmpRolloverFromPreviousMonth);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<Budget>> getBudgetsByUserMonth(final long userId, final int month,
      final int year) {
    final String _sql = "SELECT * FROM budgets WHERE userId = ? AND month = ? AND year = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"budgets"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, month);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, year);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfLimitAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "limitAmount");
        final int _columnIndexOfMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "month");
        final int _columnIndexOfYear = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "year");
        final int _columnIndexOfAlertThreshold = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alertThreshold");
        final int _columnIndexOfIsCrucial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCrucial");
        final int _columnIndexOfMinSpendAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minSpendAmount");
        final int _columnIndexOfRolloverFromPreviousMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rolloverFromPreviousMonth");
        final List<Budget> _result = new ArrayList<Budget>();
        while (_stmt.step()) {
          final Budget _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final double _tmpLimitAmount;
          _tmpLimitAmount = _stmt.getDouble(_columnIndexOfLimitAmount);
          final int _tmpMonth;
          _tmpMonth = (int) (_stmt.getLong(_columnIndexOfMonth));
          final int _tmpYear;
          _tmpYear = (int) (_stmt.getLong(_columnIndexOfYear));
          final double _tmpAlertThreshold;
          _tmpAlertThreshold = _stmt.getDouble(_columnIndexOfAlertThreshold);
          final boolean _tmpIsCrucial;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCrucial));
          _tmpIsCrucial = _tmp != 0;
          final double _tmpMinSpendAmount;
          _tmpMinSpendAmount = _stmt.getDouble(_columnIndexOfMinSpendAmount);
          final double _tmpRolloverFromPreviousMonth;
          _tmpRolloverFromPreviousMonth = _stmt.getDouble(_columnIndexOfRolloverFromPreviousMonth);
          _item = new Budget(_tmpId,_tmpUserId,_tmpCategoryId,_tmpLimitAmount,_tmpMonth,_tmpYear,_tmpAlertThreshold,_tmpIsCrucial,_tmpMinSpendAmount,_tmpRolloverFromPreviousMonth);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<Budget>> getByMonth(final long userId, final int month, final int year) {
    final String _sql = "SELECT * FROM budgets WHERE userId = ? AND month = ? AND year = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"budgets"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, month);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, year);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfLimitAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "limitAmount");
        final int _columnIndexOfMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "month");
        final int _columnIndexOfYear = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "year");
        final int _columnIndexOfAlertThreshold = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alertThreshold");
        final int _columnIndexOfIsCrucial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCrucial");
        final int _columnIndexOfMinSpendAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minSpendAmount");
        final int _columnIndexOfRolloverFromPreviousMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rolloverFromPreviousMonth");
        final List<Budget> _result = new ArrayList<Budget>();
        while (_stmt.step()) {
          final Budget _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final double _tmpLimitAmount;
          _tmpLimitAmount = _stmt.getDouble(_columnIndexOfLimitAmount);
          final int _tmpMonth;
          _tmpMonth = (int) (_stmt.getLong(_columnIndexOfMonth));
          final int _tmpYear;
          _tmpYear = (int) (_stmt.getLong(_columnIndexOfYear));
          final double _tmpAlertThreshold;
          _tmpAlertThreshold = _stmt.getDouble(_columnIndexOfAlertThreshold);
          final boolean _tmpIsCrucial;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCrucial));
          _tmpIsCrucial = _tmp != 0;
          final double _tmpMinSpendAmount;
          _tmpMinSpendAmount = _stmt.getDouble(_columnIndexOfMinSpendAmount);
          final double _tmpRolloverFromPreviousMonth;
          _tmpRolloverFromPreviousMonth = _stmt.getDouble(_columnIndexOfRolloverFromPreviousMonth);
          _item = new Budget(_tmpId,_tmpUserId,_tmpCategoryId,_tmpLimitAmount,_tmpMonth,_tmpYear,_tmpAlertThreshold,_tmpIsCrucial,_tmpMinSpendAmount,_tmpRolloverFromPreviousMonth);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllBudgetsOnce(final long userId,
      final Continuation<? super List<Budget>> $completion) {
    final String _sql = "SELECT * FROM budgets WHERE userId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfLimitAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "limitAmount");
        final int _columnIndexOfMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "month");
        final int _columnIndexOfYear = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "year");
        final int _columnIndexOfAlertThreshold = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alertThreshold");
        final int _columnIndexOfIsCrucial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCrucial");
        final int _columnIndexOfMinSpendAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minSpendAmount");
        final int _columnIndexOfRolloverFromPreviousMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rolloverFromPreviousMonth");
        final List<Budget> _result = new ArrayList<Budget>();
        while (_stmt.step()) {
          final Budget _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final double _tmpLimitAmount;
          _tmpLimitAmount = _stmt.getDouble(_columnIndexOfLimitAmount);
          final int _tmpMonth;
          _tmpMonth = (int) (_stmt.getLong(_columnIndexOfMonth));
          final int _tmpYear;
          _tmpYear = (int) (_stmt.getLong(_columnIndexOfYear));
          final double _tmpAlertThreshold;
          _tmpAlertThreshold = _stmt.getDouble(_columnIndexOfAlertThreshold);
          final boolean _tmpIsCrucial;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCrucial));
          _tmpIsCrucial = _tmp != 0;
          final double _tmpMinSpendAmount;
          _tmpMinSpendAmount = _stmt.getDouble(_columnIndexOfMinSpendAmount);
          final double _tmpRolloverFromPreviousMonth;
          _tmpRolloverFromPreviousMonth = _stmt.getDouble(_columnIndexOfRolloverFromPreviousMonth);
          _item = new Budget(_tmpId,_tmpUserId,_tmpCategoryId,_tmpLimitAmount,_tmpMonth,_tmpYear,_tmpAlertThreshold,_tmpIsCrucial,_tmpMinSpendAmount,_tmpRolloverFromPreviousMonth);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getBudget(final long categoryId, final int month, final int year,
      final Continuation<? super Budget> $completion) {
    final String _sql = "SELECT * FROM budgets WHERE categoryId = ? AND month = ? AND year = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, categoryId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, month);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, year);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfLimitAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "limitAmount");
        final int _columnIndexOfMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "month");
        final int _columnIndexOfYear = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "year");
        final int _columnIndexOfAlertThreshold = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "alertThreshold");
        final int _columnIndexOfIsCrucial = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isCrucial");
        final int _columnIndexOfMinSpendAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "minSpendAmount");
        final int _columnIndexOfRolloverFromPreviousMonth = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "rolloverFromPreviousMonth");
        final Budget _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final double _tmpLimitAmount;
          _tmpLimitAmount = _stmt.getDouble(_columnIndexOfLimitAmount);
          final int _tmpMonth;
          _tmpMonth = (int) (_stmt.getLong(_columnIndexOfMonth));
          final int _tmpYear;
          _tmpYear = (int) (_stmt.getLong(_columnIndexOfYear));
          final double _tmpAlertThreshold;
          _tmpAlertThreshold = _stmt.getDouble(_columnIndexOfAlertThreshold);
          final boolean _tmpIsCrucial;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsCrucial));
          _tmpIsCrucial = _tmp != 0;
          final double _tmpMinSpendAmount;
          _tmpMinSpendAmount = _stmt.getDouble(_columnIndexOfMinSpendAmount);
          final double _tmpRolloverFromPreviousMonth;
          _tmpRolloverFromPreviousMonth = _stmt.getDouble(_columnIndexOfRolloverFromPreviousMonth);
          _result = new Budget(_tmpId,_tmpUserId,_tmpCategoryId,_tmpLimitAmount,_tmpMonth,_tmpYear,_tmpAlertThreshold,_tmpIsCrucial,_tmpMinSpendAmount,_tmpRolloverFromPreviousMonth);
        } else {
          _result = null;
        }
        return _result;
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
