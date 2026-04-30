package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Goal;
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
public final class GoalDao_Impl implements GoalDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Goal> __insertAdapterOfGoal;

  private final EntityDeleteOrUpdateAdapter<Goal> __deleteAdapterOfGoal;

  private final EntityDeleteOrUpdateAdapter<Goal> __updateAdapterOfGoal;

  public GoalDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfGoal = new EntityInsertAdapter<Goal>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `goals` (`id`,`userId`,`name`,`targetAmount`,`savedAmount`,`deadline`,`category`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Goal entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        statement.bindDouble(4, entity.getTargetAmount());
        statement.bindDouble(5, entity.getSavedAmount());
        statement.bindLong(6, entity.getDeadline());
        if (entity.getCategory() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCategory());
        }
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__deleteAdapterOfGoal = new EntityDeleteOrUpdateAdapter<Goal>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `goals` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Goal entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfGoal = new EntityDeleteOrUpdateAdapter<Goal>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `goals` SET `id` = ?,`userId` = ?,`name` = ?,`targetAmount` = ?,`savedAmount` = ?,`deadline` = ?,`category` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Goal entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getName() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getName());
        }
        statement.bindDouble(4, entity.getTargetAmount());
        statement.bindDouble(5, entity.getSavedAmount());
        statement.bindLong(6, entity.getDeadline());
        if (entity.getCategory() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCategory());
        }
        statement.bindLong(8, entity.getCreatedAt());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Goal goal, final Continuation<? super Long> $completion) {
    if (goal == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfGoal.insertAndReturnId(_connection, goal);
    }, $completion);
  }

  @Override
  public Object delete(final Goal goal, final Continuation<? super Unit> $completion) {
    if (goal == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfGoal.handle(_connection, goal);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final Goal goal, final Continuation<? super Unit> $completion) {
    if (goal == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfGoal.handle(_connection, goal);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Goal>> getGoals(final long userId) {
    final String _sql = "SELECT * FROM goals WHERE userId = ? ORDER BY deadline ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"goals"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfTargetAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "targetAmount");
        final int _columnIndexOfSavedAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "savedAmount");
        final int _columnIndexOfDeadline = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "deadline");
        final int _columnIndexOfCategory = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "category");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<Goal> _result = new ArrayList<Goal>();
        while (_stmt.step()) {
          final Goal _item;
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
          final double _tmpTargetAmount;
          _tmpTargetAmount = _stmt.getDouble(_columnIndexOfTargetAmount);
          final double _tmpSavedAmount;
          _tmpSavedAmount = _stmt.getDouble(_columnIndexOfSavedAmount);
          final long _tmpDeadline;
          _tmpDeadline = _stmt.getLong(_columnIndexOfDeadline);
          final String _tmpCategory;
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null;
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory);
          }
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new Goal(_tmpId,_tmpUserId,_tmpName,_tmpTargetAmount,_tmpSavedAmount,_tmpDeadline,_tmpCategory,_tmpCreatedAt);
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
