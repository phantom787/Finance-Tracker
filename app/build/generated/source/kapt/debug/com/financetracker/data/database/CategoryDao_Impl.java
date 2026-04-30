package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.financetracker.data.models.Category;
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
public final class CategoryDao_Impl implements CategoryDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<Category> __insertAdapterOfCategory;

  private final EntityInsertAdapter<Category> __insertAdapterOfCategory_1;

  private final EntityDeleteOrUpdateAdapter<Category> __deleteAdapterOfCategory;

  public CategoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfCategory = new EntityInsertAdapter<Category>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `categories` (`id`,`name`,`icon`,`colorHex`,`type`,`isSystem`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Category entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getIcon() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getIcon());
        }
        if (entity.getColorHex() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getColorHex());
        }
        if (entity.getType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getType());
        }
        final int _tmp = entity.isSystem() ? 1 : 0;
        statement.bindLong(6, _tmp);
      }
    };
    this.__insertAdapterOfCategory_1 = new EntityInsertAdapter<Category>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `categories` (`id`,`name`,`icon`,`colorHex`,`type`,`isSystem`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Category entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindText(2, entity.getName());
        }
        if (entity.getIcon() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getIcon());
        }
        if (entity.getColorHex() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getColorHex());
        }
        if (entity.getType() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getType());
        }
        final int _tmp = entity.isSystem() ? 1 : 0;
        statement.bindLong(6, _tmp);
      }
    };
    this.__deleteAdapterOfCategory = new EntityDeleteOrUpdateAdapter<Category>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `categories` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final Category entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertAll(final List<Category> categories,
      final Continuation<? super Unit> $completion) {
    if (categories == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfCategory.insert(_connection, categories);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object insert(final Category category, final Continuation<? super Long> $completion) {
    if (category == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      return __insertAdapterOfCategory_1.insertAndReturnId(_connection, category);
    }, $completion);
  }

  @Override
  public Object delete(final Category category, final Continuation<? super Unit> $completion) {
    if (category == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfCategory.handle(_connection, category);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Flow<List<Category>> getAll() {
    final String _sql = "SELECT * FROM categories ORDER BY name ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"categories"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "icon");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfIsSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSystem");
        final List<Category> _result = new ArrayList<Category>();
        while (_stmt.step()) {
          final Category _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpIcon;
          if (_stmt.isNull(_columnIndexOfIcon)) {
            _tmpIcon = null;
          } else {
            _tmpIcon = _stmt.getText(_columnIndexOfIcon);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final boolean _tmpIsSystem;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsSystem));
          _tmpIsSystem = _tmp != 0;
          _item = new Category(_tmpId,_tmpName,_tmpIcon,_tmpColorHex,_tmpType,_tmpIsSystem);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Flow<List<Category>> getAllCategories() {
    final String _sql = "SELECT * FROM categories ORDER BY name ASC";
    return FlowUtil.createFlow(__db, false, new String[] {"categories"}, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "icon");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfIsSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSystem");
        final List<Category> _result = new ArrayList<Category>();
        while (_stmt.step()) {
          final Category _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpIcon;
          if (_stmt.isNull(_columnIndexOfIcon)) {
            _tmpIcon = null;
          } else {
            _tmpIcon = _stmt.getText(_columnIndexOfIcon);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final boolean _tmpIsSystem;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsSystem));
          _tmpIsSystem = _tmp != 0;
          _item = new Category(_tmpId,_tmpName,_tmpIcon,_tmpColorHex,_tmpType,_tmpIsSystem);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object getAllCategoriesOnce(final Continuation<? super List<Category>> $completion) {
    final String _sql = "SELECT * FROM categories";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "icon");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfIsSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSystem");
        final List<Category> _result = new ArrayList<Category>();
        while (_stmt.step()) {
          final Category _item;
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpIcon;
          if (_stmt.isNull(_columnIndexOfIcon)) {
            _tmpIcon = null;
          } else {
            _tmpIcon = _stmt.getText(_columnIndexOfIcon);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final boolean _tmpIsSystem;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsSystem));
          _tmpIsSystem = _tmp != 0;
          _item = new Category(_tmpId,_tmpName,_tmpIcon,_tmpColorHex,_tmpType,_tmpIsSystem);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @Override
  public Object getCategoryByName(final String name,
      final Continuation<? super Category> $completion) {
    final String _sql = "SELECT * FROM categories WHERE name = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (name == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, name);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "icon");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfIsSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSystem");
        final Category _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpIcon;
          if (_stmt.isNull(_columnIndexOfIcon)) {
            _tmpIcon = null;
          } else {
            _tmpIcon = _stmt.getText(_columnIndexOfIcon);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final boolean _tmpIsSystem;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsSystem));
          _tmpIsSystem = _tmp != 0;
          _result = new Category(_tmpId,_tmpName,_tmpIcon,_tmpColorHex,_tmpType,_tmpIsSystem);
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
  public Object getDefaultCategory(final Continuation<? super Category> $completion) {
    final String _sql = "SELECT * FROM categories WHERE name = 'Other' LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfName = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "name");
        final int _columnIndexOfIcon = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "icon");
        final int _columnIndexOfColorHex = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "colorHex");
        final int _columnIndexOfType = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "type");
        final int _columnIndexOfIsSystem = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isSystem");
        final Category _result;
        if (_stmt.step()) {
          final long _tmpId;
          _tmpId = _stmt.getLong(_columnIndexOfId);
          final String _tmpName;
          if (_stmt.isNull(_columnIndexOfName)) {
            _tmpName = null;
          } else {
            _tmpName = _stmt.getText(_columnIndexOfName);
          }
          final String _tmpIcon;
          if (_stmt.isNull(_columnIndexOfIcon)) {
            _tmpIcon = null;
          } else {
            _tmpIcon = _stmt.getText(_columnIndexOfIcon);
          }
          final String _tmpColorHex;
          if (_stmt.isNull(_columnIndexOfColorHex)) {
            _tmpColorHex = null;
          } else {
            _tmpColorHex = _stmt.getText(_columnIndexOfColorHex);
          }
          final String _tmpType;
          if (_stmt.isNull(_columnIndexOfType)) {
            _tmpType = null;
          } else {
            _tmpType = _stmt.getText(_columnIndexOfType);
          }
          final boolean _tmpIsSystem;
          final int _tmp;
          _tmp = (int) (_stmt.getLong(_columnIndexOfIsSystem));
          _tmpIsSystem = _tmp != 0;
          _result = new Category(_tmpId,_tmpName,_tmpIcon,_tmpColorHex,_tmpType,_tmpIsSystem);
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
