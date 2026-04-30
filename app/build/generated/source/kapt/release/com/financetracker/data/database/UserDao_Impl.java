package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.User;
import java.lang.Class;
import java.lang.Long;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<User> __insertAdapterOfUser;

  private final EntityDeleteOrUpdateAdapter<User> __deleteAdapterOfUser;

  private final EntityDeleteOrUpdateAdapter<User> __updateAdapterOfUser;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfUser = new EntityInsertAdapter<User>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `users` (`id`,`name`,`email`,`phone`,`pin`,`useBiometric`,`currency`,`useZeroBasedBudgeting`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getPhone());
        }
        if (entity.getPin() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getPin());
        }
        final int _tmp = entity.getUseBiometric() ? 1 : 0;
        statement.bindLong(6, _tmp);
        if (entity.getCurrency() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCurrency());
        }
        final int _tmp_1 = entity.getUseZeroBasedBudgeting() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindLong(9, entity.getCreatedAt());
      }
    };
    this.__deleteAdapterOfUser = new EntityDeleteOrUpdateAdapter<User>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `users` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfUser = new EntityDeleteOrUpdateAdapter<User>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`name` = ?,`email` = ?,`phone` = ?,`pin` = ?,`useBiometric` = ?,`currency` = ?,`useZeroBasedBudgeting` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement, @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getPhone());
        }
        if (entity.getPin() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getPin());
        }
        final int _tmp = entity.getUseBiometric() ? 1 : 0;
        statement.bindLong(6, _tmp);
        if (entity.getCurrency() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCurrency());
        }
        final int _tmp_1 = entity.getUseZeroBasedBudgeting() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindLong(9, entity.getCreatedAt());
        statement.bindLong(10, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final User user, final Continuation<? super Long> $completion) {
    if (user == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfUser.insertAndReturnId(_connection, user);
    }, $completion);
  }

  @Override
  public Object delete(final User user, final Continuation<? super Unit> $completion) {
    if (user == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfUser.handle(_connection, user);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object update(final User user, final Continuation<? super Unit> $completion) {
    if (user == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfUser.handle(_connection, user);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getUserById(final long id, final Continuation<? super User> $completion) {
    final String _sql = "SELECT * FROM users WHERE id = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "email");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfPin = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pin");
        final int _columnIndexOfUseBiometric = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useBiometric");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfUseZeroBasedBudgeting = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useZeroBasedBudgeting");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final User _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpEmail;
          if (_stmt.isNull(_columnIndexOfEmail)) {
            _tmpEmail = null;
          } else {
            _tmpEmail = _stmt.getText(_columnIndexOfEmail);
          }
          final String _tmpPhone;
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _tmpPhone = null;
          } else {
            _tmpPhone = _stmt.getText(_columnIndexOfPhone);
          }
          final String _tmpPin;
          if (_stmt.isNull(_columnIndexOfPin)) {
            _tmpPin = null;
          } else {
            _tmpPin = _stmt.getText(_columnIndexOfPin);
          }
          final boolean _tmpUseBiometric;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfUseBiometric));
          _tmpUseBiometric = _tmp != 0;
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final boolean _tmpUseZeroBasedBudgeting;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfUseZeroBasedBudgeting));
          _tmpUseZeroBasedBudgeting = _tmp_1 != 0;
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _result = new User(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpPin,_tmpUseBiometric,_tmpCurrency,_tmpUseZeroBasedBudgeting,_tmpCreatedAt);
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
  public Object getUserByEmail(final String email, final Continuation<? super User> $completion) {
    final String _sql = "SELECT * FROM users WHERE email = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (email == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, email);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "email");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfPin = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pin");
        final int _columnIndexOfUseBiometric = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useBiometric");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfUseZeroBasedBudgeting = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useZeroBasedBudgeting");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final User _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpEmail;
          if (_stmt.isNull(_columnIndexOfEmail)) {
            _tmpEmail = null;
          } else {
            _tmpEmail = _stmt.getText(_columnIndexOfEmail);
          }
          final String _tmpPhone;
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _tmpPhone = null;
          } else {
            _tmpPhone = _stmt.getText(_columnIndexOfPhone);
          }
          final String _tmpPin;
          if (_stmt.isNull(_columnIndexOfPin)) {
            _tmpPin = null;
          } else {
            _tmpPin = _stmt.getText(_columnIndexOfPin);
          }
          final boolean _tmpUseBiometric;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfUseBiometric));
          _tmpUseBiometric = _tmp != 0;
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final boolean _tmpUseZeroBasedBudgeting;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfUseZeroBasedBudgeting));
          _tmpUseZeroBasedBudgeting = _tmp_1 != 0;
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _result = new User(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpPin,_tmpUseBiometric,_tmpCurrency,_tmpUseZeroBasedBudgeting,_tmpCreatedAt);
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
  public Object getFirstUser(final Continuation<? super User> $completion) {
    final String _sql = "SELECT * FROM users LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfEmail = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "email");
        final int _columnIndexOfPhone = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "phone");
        final int _columnIndexOfPin = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "pin");
        final int _columnIndexOfUseBiometric = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useBiometric");
        final int _columnIndexOfCurrency = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "currency");
        final int _columnIndexOfUseZeroBasedBudgeting = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "useZeroBasedBudgeting");
        final int _columnIndexOfCreatedAt = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "createdAt");
        final User _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpEmail;
          if (_stmt.isNull(_columnIndexOfEmail)) {
            _tmpEmail = null;
          } else {
            _tmpEmail = _stmt.getText(_columnIndexOfEmail);
          }
          final String _tmpPhone;
          if (_stmt.isNull(_columnIndexOfPhone)) {
            _tmpPhone = null;
          } else {
            _tmpPhone = _stmt.getText(_columnIndexOfPhone);
          }
          final String _tmpPin;
          if (_stmt.isNull(_columnIndexOfPin)) {
            _tmpPin = null;
          } else {
            _tmpPin = _stmt.getText(_columnIndexOfPin);
          }
          final boolean _tmpUseBiometric;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfUseBiometric));
          _tmpUseBiometric = _tmp != 0;
          final String _tmpCurrency;
          if (_stmt.isNull(_columnIndexOfCurrency)) {
            _tmpCurrency = null;
          } else {
            _tmpCurrency = _stmt.getText(_columnIndexOfCurrency);
          }
          final boolean _tmpUseZeroBasedBudgeting;
          final int _tmp_1;
          _tmp_1 = (int) (_stmt.getLong(_columnIndexOfUseZeroBasedBudgeting));
          _tmpUseZeroBasedBudgeting = _tmp_1 != 0;
          final long _tmpCreatedAt;
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt);
          _result = new User(_tmpId,_tmpName,_tmpEmail,_tmpPhone,_tmpPin,_tmpUseBiometric,_tmpCurrency,_tmpUseZeroBasedBudgeting,_tmpCreatedAt);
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
