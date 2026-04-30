package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Chama;
import com.financetracker.data.models.ChamaContribution;
import com.financetracker.data.models.ChamaMember;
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
public final class ChamaDao_Impl implements ChamaDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Chama> __insertAdapterOfChama;

  private final EntityInsertAdapter<ChamaMember> __insertAdapterOfChamaMember;

  private final EntityInsertAdapter<ChamaContribution> __insertAdapterOfChamaContribution;

  public ChamaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfChama = new EntityInsertAdapter<Chama>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chamas` (`id`,`name`,`description`,`adminId`,`goalAmount`,`totalContribution`,`memberCount`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final Chama entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getDescription());
        }
        statement.bindLong(4, entity.getAdminId());
        statement.bindDouble(5, entity.getGoalAmount());
        statement.bindDouble(6, entity.getTotalContribution());
        statement.bindLong(7, entity.getMemberCount());
        statement.bindLong(8, entity.getCreatedAt());
      }
    };
    this.__insertAdapterOfChamaMember = new EntityInsertAdapter<ChamaMember>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chama_members` (`chamaId`,`userId`,`role`,`joinedAt`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ChamaMember entity) {
        statement.bindLong(1, entity.getChamaId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getRole() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getRole());
        }
        statement.bindLong(4, entity.getJoinedAt());
      }
    };
    this.__insertAdapterOfChamaContribution = new EntityInsertAdapter<ChamaContribution>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chama_contributions` (`id`,`chamaId`,`userId`,`amount`,`date`,`reference`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final ChamaContribution entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getChamaId());
        statement.bindLong(3, entity.getUserId());
        statement.bindDouble(4, entity.getAmount());
        statement.bindLong(5, entity.getDate());
        if (entity.getReference() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getReference());
        }
      }
    };
  }

  @Override
  public Object insertChama(final Chama chama, final Continuation<? super Long> $completion) {
    if (chama == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfChama.insertAndReturnId(_connection, chama);
    }, $completion);
  }

  @Override
  public Object insertMember(final ChamaMember member,
      final Continuation<? super Unit> $completion) {
    if (member == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfChamaMember.insert(_connection, member);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insertContribution(final ChamaContribution contribution,
      final Continuation<? super Unit> $completion) {
    if (contribution == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfChamaContribution.insert(_connection, contribution);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Chama>> getAllChamas() {
    final String _sql = "SELECT * FROM chamas";
    return FlowUtil.createFlow(__db, false, new String[] {"chamas"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfAdminId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "adminId");
        final int _columnIndexOfGoalAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "goalAmount");
        final int _columnIndexOfTotalContribution = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalContribution");
        final int _columnIndexOfMemberCount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "memberCount");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<Chama> _result = new ArrayList<Chama>();
        while (_stmt.step()) {
          final Chama _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final long _tmpAdminId;
          _tmpAdminId = _stmt.getLong(_columnIndexOfAdminId);
          final double _tmpGoalAmount;
          _tmpGoalAmount = _stmt.getDouble(_columnIndexOfGoalAmount);
          final double _tmpTotalContribution;
          _tmpTotalContribution = _stmt.getDouble(_columnIndexOfTotalContribution);
          final int _tmpMemberCount;
          _tmpMemberCount = (int) (_stmt.getLong(_columnIndexOfMemberCount));
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new Chama(_tmpId,_tmpName,_tmpDescription,_tmpAdminId,_tmpGoalAmount,_tmpTotalContribution,_tmpMemberCount,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<Chama>> getUserChamas(final long userId) {
    final String _sql = "SELECT * FROM chamas WHERE id IN (SELECT chamaId FROM chama_members WHERE userId = ?)";
    return FlowUtil.createFlow(__db, false, new String[] {"chamas",
        "chama_members"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfDescription = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "description");
        final int _columnIndexOfAdminId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "adminId");
        final int _columnIndexOfGoalAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "goalAmount");
        final int _columnIndexOfTotalContribution = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalContribution");
        final int _columnIndexOfMemberCount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "memberCount");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final List<Chama> _result = new ArrayList<Chama>();
        while (_stmt.step()) {
          final Chama _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpDescription;
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null;
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription);
          }
          final long _tmpAdminId;
          _tmpAdminId = _stmt.getLong(_columnIndexOfAdminId);
          final double _tmpGoalAmount;
          _tmpGoalAmount = _stmt.getDouble(_columnIndexOfGoalAmount);
          final double _tmpTotalContribution;
          _tmpTotalContribution = _stmt.getDouble(_columnIndexOfTotalContribution);
          final int _tmpMemberCount;
          _tmpMemberCount = (int) (_stmt.getLong(_columnIndexOfMemberCount));
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _item = new Chama(_tmpId,_tmpName,_tmpDescription,_tmpAdminId,_tmpGoalAmount,_tmpTotalContribution,_tmpMemberCount,_tmpCreatedAt);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<ChamaContribution>> getUserContributions(final long userId) {
    final String _sql = "SELECT * FROM chama_contributions WHERE userId = ?";
    return FlowUtil.createFlow(__db, false, new String[] {"chama_contributions"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfChamaId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "chamaId");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfAmount = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "amount");
        final int _columnIndexOfDate = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "date");
        final int _columnIndexOfReference = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "reference");
        final List<ChamaContribution> _result = new ArrayList<ChamaContribution>();
        while (_stmt.step()) {
          final ChamaContribution _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpChamaId;
          _tmpChamaId = _stmt.getLong(_columnIndexOfChamaId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final double _tmpAmount;
          _tmpAmount = _stmt.getDouble(_columnIndexOfAmount);
          final long _tmpDate;
          _tmpDate = _stmt.getLong(_columnIndexOfDate);
          final String _tmpReference;
          if (_stmt.isNull(_columnIndexOfReference)) {
            _tmpReference = null;
          } else {
            _tmpReference = _stmt.getText(_columnIndexOfReference);
          }
          _item = new ChamaContribution(_tmpId,_tmpChamaId,_tmpUserId,_tmpAmount,_tmpDate,_tmpReference);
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
