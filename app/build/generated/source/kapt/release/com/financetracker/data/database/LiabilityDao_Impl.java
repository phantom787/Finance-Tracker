package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Liability;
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
public final class LiabilityDao_Impl implements LiabilityDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Liability> __insertAdapterOfLiability;

  private final EntityDeleteOrUpdateAdapter<Liability> __deleteAdapterOfLiability;

  public LiabilityDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfLiability = new EntityInsertAdapter<Liability>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `liabilities` (`id`,`userId`,`name`,`type`,`amount`,`lastUpdated`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Liability entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        if (entity.getType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getType());
        }
        statement.bindDouble(5, entity.getAmount());
        statement.bindLong(6, entity.getLastUpdated());
      }
    };
    this.__deleteAdapterOfLiability = new EntityDeleteOrUpdateAdapter<Liability>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `liabilities` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Liability entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Liability liability, final Continuation<? super Long> $completion) {
    if (liability == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfLiability.insertAndReturnId(_connection, liability);
    }, $completion);
  }

  @Override
  public Object delete(final Liability liability, final Continuation<? super Unit> $completion) {
    if (liability == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfLiability.handle(_connection, liability);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Liability>> getLiabilities(final long userId) {
    final String _sql = "SELECT * FROM liabilities WHERE userId = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"liabilities"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfLastUpdated = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "lastUpdated");
        final List<Liability> _result = new ArrayList<Liability>();
        while (_stmt.step()) {
          final Liability _item;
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
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final long _tmpLastUpdated;
          _tmpLastUpdated = _stmt.getLong(_columnIndexOfLastUpdated);
          _item = new Liability(_tmpId,_tmpUserId,_tmpName,_tmpType,_tmpAmount,_tmpLastUpdated);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
