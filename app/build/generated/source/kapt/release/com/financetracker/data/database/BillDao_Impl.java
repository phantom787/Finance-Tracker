package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Bill;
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
public final class BillDao_Impl implements BillDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Bill> __insertAdapterOfBill;

  private final EntityDeleteOrUpdateAdapter<Bill> __deleteAdapterOfBill;

  private final EntityDeleteOrUpdateAdapter<Bill> __updateAdapterOfBill;

  public BillDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfBill = new EntityInsertAdapter<Bill>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `bills` (`id`,`userId`,`name`,`amount`,`dueDate`,`category`,`isRecurring`,`recurrenceInterval`,`lastPaidDate`,`isPaid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Bill entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        statement.bindDouble(4, entity.getAmount());
        statement.bindLong(5, entity.getDueDate());
        if (entity.getCategory() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getCategory());
        }
        final int _tmp = entity.isRecurring() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getRecurrenceInterval() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getRecurrenceInterval());
        }
        if (entity.getLastPaidDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getLastPaidDate());
        }
        final int _tmp_1 = entity.isPaid() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
      }
    };
    this.__deleteAdapterOfBill = new EntityDeleteOrUpdateAdapter<Bill>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `bills` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Bill entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfBill = new EntityDeleteOrUpdateAdapter<Bill>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `bills` SET `id` = ?,`userId` = ?,`name` = ?,`amount` = ?,`dueDate` = ?,`category` = ?,`isRecurring` = ?,`recurrenceInterval` = ?,`lastPaidDate` = ?,`isPaid` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Bill entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        statement.bindDouble(4, entity.getAmount());
        statement.bindLong(5, entity.getDueDate());
        if (entity.getCategory() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getCategory());
        }
        final int _tmp = entity.isRecurring() ? 1 : 0;
        statement.bindLong(7, _tmp);
        if (entity.getRecurrenceInterval() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getRecurrenceInterval());
        }
        if (entity.getLastPaidDate() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getLastPaidDate());
        }
        final int _tmp_1 = entity.isPaid() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Bill bill, final Continuation<? super Long> $completion) {
    if (bill == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfBill.insertAndReturnId(_connection, bill);
    }, $completion);
  }

  @Override
  public Object delete(final Bill bill, final Continuation<? super Unit> $completion) {
    if (bill == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfBill.handle(_connection, bill);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final Bill bill, final Continuation<? super Unit> $completion) {
    if (bill == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfBill.handle(_connection, bill);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Bill>> getBills(final long userId) {
    final String _sql = "SELECT * FROM bills WHERE userId = ? ORDER BY dueDate ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"bills"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDueDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "dueDate");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfIsRecurring = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isRecurring");
        final int _columnIndexOfRecurrenceInterval = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrenceInterval");
        final int _columnIndexOfLastPaidDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastPaidDate");
        final int _columnIndexOfIsPaid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPaid");
        final List<Bill> _result = new ArrayList<Bill>();
        while (_stmt.step()) {
          final Bill _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final long _tmpDueDate;
          _tmpDueDate = _stmt.getLong(_columnIndexOfDueDate);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final boolean _tmpIsRecurring;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsRecurring));
          _tmpIsRecurring = _tmp != 0;
          final String _tmpRecurrenceInterval;
          if (_stmt.isNull(_columnIndexOfRecurrenceInterval)) {
            _tmpRecurrenceInterval = null;
          } else {
            _tmpRecurrenceInterval = _stmt.getText(_columnIndexOfRecurrenceInterval);
          }
          final Long _tmpLastPaidDate;
          if (_stmt.isNull(_columnIndexOfLastPaidDate)) {
            _tmpLastPaidDate = null;
          } else {
            _tmpLastPaidDate = _stmt.getLong(_columnIndexOfLastPaidDate);
          }
          final boolean _tmpIsPaid;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfIsPaid));
          _tmpIsPaid = _tmp_1 != 0;
          _item = new Bill(_tmpId,_tmpUserId,_tmpName,_tmpAmount,_tmpDueDate,_tmpCategory,_tmpIsRecurring,_tmpRecurrenceInterval,_tmpLastPaidDate,_tmpIsPaid);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getUpcomingBills(final long userId, final long timestamp,
      final Continuation<? super List<Bill>> $completion) {
    final String _sql = "SELECT * FROM bills WHERE userId = ? AND isPaid = 0 AND dueDate <= ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, timestamp);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDueDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "dueDate");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfIsRecurring = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isRecurring");
        final int _columnIndexOfRecurrenceInterval = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "recurrenceInterval");
        final int _columnIndexOfLastPaidDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastPaidDate");
        final int _columnIndexOfIsPaid = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isPaid");
        final List<Bill> _result = new ArrayList<Bill>();
        while (_stmt.step()) {
          final Bill _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final long _tmpDueDate;
          _tmpDueDate = _stmt.getLong(_columnIndexOfDueDate);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final boolean _tmpIsRecurring;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsRecurring));
          _tmpIsRecurring = _tmp != 0;
          final String _tmpRecurrenceInterval;
          if (_stmt.isNull(_columnIndexOfRecurrenceInterval)) {
            _tmpRecurrenceInterval = null;
          } else {
            _tmpRecurrenceInterval = _stmt.getText(_columnIndexOfRecurrenceInterval);
          }
          final Long _tmpLastPaidDate;
          if (_stmt.isNull(_columnIndexOfLastPaidDate)) {
            _tmpLastPaidDate = null;
          } else {
            _tmpLastPaidDate = _stmt.getLong(_columnIndexOfLastPaidDate);
          }
          final boolean _tmpIsPaid;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfIsPaid));
          _tmpIsPaid = _tmp_1 != 0;
          _item = new Bill(_tmpId,_tmpUserId,_tmpName,_tmpAmount,_tmpDueDate,_tmpCategory,_tmpIsRecurring,_tmpRecurrenceInterval,_tmpLastPaidDate,_tmpIsPaid);
          _result.add(_item);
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
