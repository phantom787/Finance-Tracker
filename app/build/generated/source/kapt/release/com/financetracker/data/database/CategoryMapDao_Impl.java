package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.CategoryMap;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class CategoryMapDao_Impl implements CategoryMapDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<CategoryMap> __insertAdapterOfCategoryMap;

  private final EntityDeleteOrUpdateAdapter<CategoryMap> __deleteAdapterOfCategoryMap;

  public CategoryMapDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCategoryMap = new EntityInsertAdapter<CategoryMap>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `category_maps` (`id`,`userId`,`merchant`,`categoryId`,`categoryName`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CategoryMap entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getMerchant() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getMerchant());
        }
        statement.bindLong(4, entity.getCategoryId());
        if (entity.getCategoryName() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getCategoryName());
        }
      }
    };
    this.__deleteAdapterOfCategoryMap = new EntityDeleteOrUpdateAdapter<CategoryMap>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `category_maps` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final CategoryMap entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final CategoryMap map, final Continuation<? super Long> $completion) {
    if (map == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfCategoryMap.insertAndReturnId(_connection, map);
    }, $completion);
  }

  @Override
  public Object delete(final CategoryMap map, final Continuation<? super Unit> $completion) {
    if (map == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfCategoryMap.handle(_connection, map);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object getAllMaps(final long userId,
      final Continuation<? super List<CategoryMap>> $completion) {
    final String _sql = "SELECT * FROM category_maps WHERE userId = ?";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, userId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategoryName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryName");
        final List<CategoryMap> _result = new ArrayList<CategoryMap>();
        while (_stmt.step()) {
          final CategoryMap _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final String _tmpCategoryName;
          if (_stmt.isNull(_columnIndexOfCategoryName)) {
            _tmpCategoryName = null;
          } else {
            _tmpCategoryName = _stmt.getText(_columnIndexOfCategoryName);
          }
          _item = new CategoryMap(_tmpId,_tmpUserId,_tmpMerchant,_tmpCategoryId,_tmpCategoryName);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getMapForMerchant(final long userId, final String merchant,
      final Continuation<? super CategoryMap> $completion) {
    final String _sql = "SELECT * FROM category_maps WHERE userId = ? AND merchant = ? LIMIT 1";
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
        final int _columnIndexOfMerchant = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "merchant");
        final int _columnIndexOfCategoryId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryId");
        final int _columnIndexOfCategoryName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoryName");
        final CategoryMap _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final long _tmpUserId;
          _tmpUserId = _stmt.getLong(_columnIndexOfUserId);
          final String _tmpMerchant;
          if (_stmt.isNull(_columnIndexOfMerchant)) {
            _tmpMerchant = null;
          } else {
            _tmpMerchant = _stmt.getText(_columnIndexOfMerchant);
          }
          final long _tmpCategoryId;
          _tmpCategoryId = _stmt.getLong(_columnIndexOfCategoryId);
          final String _tmpCategoryName;
          if (_stmt.isNull(_columnIndexOfCategoryName)) {
            _tmpCategoryName = null;
          } else {
            _tmpCategoryName = _stmt.getText(_columnIndexOfCategoryName);
          }
          _result = new CategoryMap(_tmpId,_tmpUserId,_tmpMerchant,_tmpCategoryId,_tmpCategoryName);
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
