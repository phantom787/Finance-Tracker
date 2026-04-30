package com.financetracker.data.database;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile TransactionDao _transactionDao;

  private volatile BudgetDao _budgetDao;

  private volatile CategoryDao _categoryDao;

  private volatile UserDao _userDao;

  private volatile NotificationLogDao _notificationLogDao;

  private volatile AssetDao _assetDao;

  private volatile LiabilityDao _liabilityDao;

  private volatile GoalDao _goalDao;

  private volatile BillDao _billDao;

  private volatile CategoryMapDao _categoryMapDao;

  private volatile ChamaDao _chamaDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(13, "08b367df1f8945d381f62a6bc94c11c6", "e0e00abd9fa1c9dfc7d39478d4efdfe7") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `email` TEXT NOT NULL, `phone` TEXT NOT NULL, `pin` TEXT NOT NULL, `useBiometric` INTEGER NOT NULL, `currency` TEXT NOT NULL, `useZeroBasedBudgeting` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `categories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `icon` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `type` TEXT NOT NULL, `isSystem` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_categories_name` ON `categories` (`name`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `transactions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `categoryId` INTEGER, `category` TEXT NOT NULL, `amount` REAL NOT NULL, `type` TEXT NOT NULL, `description` TEXT NOT NULL, `merchant` TEXT NOT NULL, `smsSender` TEXT, `date` INTEGER NOT NULL, `source` TEXT NOT NULL, `rawSms` TEXT NOT NULL, `isDeleted` INTEGER NOT NULL, `accountNumber` TEXT, `balance` REAL, `reference` TEXT, `smsReference` TEXT, `isAutoImported` INTEGER NOT NULL, `isSynced` INTEGER NOT NULL, `balanceAfter` REAL, `transactionCost` REAL, `isPersonTransfer` INTEGER NOT NULL, FOREIGN KEY(`categoryId`) REFERENCES `categories`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL , FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_categoryId` ON `transactions` (`categoryId`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_userId` ON `transactions` (`userId`)");
        SQLite.execSQL(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_transactions_smsReference` ON `transactions` (`smsReference`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `budgets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `categoryId` INTEGER NOT NULL, `limitAmount` REAL NOT NULL, `month` INTEGER NOT NULL, `year` INTEGER NOT NULL, `alertThreshold` REAL NOT NULL, `isCrucial` INTEGER NOT NULL, `minSpendAmount` REAL NOT NULL, `rolloverFromPreviousMonth` REAL NOT NULL, FOREIGN KEY(`categoryId`) REFERENCES `categories`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_budgets_categoryId` ON `budgets` (`categoryId`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_budgets_userId` ON `budgets` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `notification_logs` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `title` TEXT NOT NULL, `message` TEXT NOT NULL, `type` TEXT NOT NULL, `isRead` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `assets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `value` REAL NOT NULL, `lastUpdated` INTEGER NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_assets_userId` ON `assets` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `liabilities` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `amount` REAL NOT NULL, `lastUpdated` INTEGER NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_liabilities_userId` ON `liabilities` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `goals` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `name` TEXT NOT NULL, `targetAmount` REAL NOT NULL, `savedAmount` REAL NOT NULL, `deadline` INTEGER NOT NULL, `category` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_goals_userId` ON `goals` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `bills` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `name` TEXT NOT NULL, `amount` REAL NOT NULL, `dueDate` INTEGER NOT NULL, `category` TEXT NOT NULL, `isRecurring` INTEGER NOT NULL, `recurrenceInterval` TEXT NOT NULL, `lastPaidDate` INTEGER, `isPaid` INTEGER NOT NULL, FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_bills_userId` ON `bills` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `category_maps` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `merchant` TEXT NOT NULL, `categoryId` INTEGER NOT NULL, `categoryName` TEXT NOT NULL)");
        SQLite.execSQL(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_category_maps_userId_merchant` ON `category_maps` (`userId`, `merchant`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `chamas` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `adminId` INTEGER NOT NULL, `goalAmount` REAL NOT NULL, `totalContribution` REAL NOT NULL, `memberCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, FOREIGN KEY(`adminId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_chamas_adminId` ON `chamas` (`adminId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `chama_members` (`chamaId` INTEGER NOT NULL, `userId` INTEGER NOT NULL, `role` TEXT NOT NULL, `joinedAt` INTEGER NOT NULL, PRIMARY KEY(`chamaId`, `userId`), FOREIGN KEY(`chamaId`) REFERENCES `chamas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_chama_members_userId` ON `chama_members` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `chama_contributions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `chamaId` INTEGER NOT NULL, `userId` INTEGER NOT NULL, `amount` REAL NOT NULL, `date` INTEGER NOT NULL, `reference` TEXT, FOREIGN KEY(`chamaId`) REFERENCES `chamas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`userId`) REFERENCES `users`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_chama_contributions_chamaId` ON `chama_contributions` (`chamaId`)");
        SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_chama_contributions_userId` ON `chama_contributions` (`userId`)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b367df1f8945d381f62a6bc94c11c6')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `users`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `categories`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `transactions`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `budgets`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `notification_logs`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `assets`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `liabilities`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `goals`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `bills`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `category_maps`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `chamas`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `chama_members`");
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `chama_contributions`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(9);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("pin", new TableInfo.Column("pin", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("useBiometric", new TableInfo.Column("useBiometric", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("currency", new TableInfo.Column("currency", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("useZeroBasedBudgeting", new TableInfo.Column("useZeroBasedBudgeting", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(connection, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenDelegate.ValidationResult(false, "users(com.financetracker.data.models.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final Map<String, TableInfo.Column> _columnsCategories = new HashMap<String, TableInfo.Column>(6);
        _columnsCategories.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("icon", new TableInfo.Column("icon", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategories.put("isSystem", new TableInfo.Column("isSystem", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCategories = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCategories = new HashSet<TableInfo.Index>(1);
        _indicesCategories.add(new TableInfo.Index("index_categories_name", true, Arrays.asList("name"), Arrays.asList("ASC")));
        final TableInfo _infoCategories = new TableInfo("categories", _columnsCategories, _foreignKeysCategories, _indicesCategories);
        final TableInfo _existingCategories = TableInfo.read(connection, "categories");
        if (!_infoCategories.equals(_existingCategories)) {
          return new RoomOpenDelegate.ValidationResult(false, "categories(com.financetracker.data.models.Category).\n"
                  + " Expected:\n" + _infoCategories + "\n"
                  + " Found:\n" + _existingCategories);
        }
        final Map<String, TableInfo.Column> _columnsTransactions = new HashMap<String, TableInfo.Column>(22);
        _columnsTransactions.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("merchant", new TableInfo.Column("merchant", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("smsSender", new TableInfo.Column("smsSender", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("source", new TableInfo.Column("source", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("rawSms", new TableInfo.Column("rawSms", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isDeleted", new TableInfo.Column("isDeleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("accountNumber", new TableInfo.Column("accountNumber", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("balance", new TableInfo.Column("balance", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("reference", new TableInfo.Column("reference", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("smsReference", new TableInfo.Column("smsReference", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isAutoImported", new TableInfo.Column("isAutoImported", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isSynced", new TableInfo.Column("isSynced", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("balanceAfter", new TableInfo.Column("balanceAfter", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("transactionCost", new TableInfo.Column("transactionCost", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransactions.put("isPersonTransfer", new TableInfo.Column("isPersonTransfer", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysTransactions = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysTransactions.add(new TableInfo.ForeignKey("categories", "SET NULL", "NO ACTION", Arrays.asList("categoryId"), Arrays.asList("id")));
        _foreignKeysTransactions.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesTransactions = new HashSet<TableInfo.Index>(3);
        _indicesTransactions.add(new TableInfo.Index("index_transactions_categoryId", false, Arrays.asList("categoryId"), Arrays.asList("ASC")));
        _indicesTransactions.add(new TableInfo.Index("index_transactions_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        _indicesTransactions.add(new TableInfo.Index("index_transactions_smsReference", true, Arrays.asList("smsReference"), Arrays.asList("ASC")));
        final TableInfo _infoTransactions = new TableInfo("transactions", _columnsTransactions, _foreignKeysTransactions, _indicesTransactions);
        final TableInfo _existingTransactions = TableInfo.read(connection, "transactions");
        if (!_infoTransactions.equals(_existingTransactions)) {
          return new RoomOpenDelegate.ValidationResult(false, "transactions(com.financetracker.data.models.AppTransaction).\n"
                  + " Expected:\n" + _infoTransactions + "\n"
                  + " Found:\n" + _existingTransactions);
        }
        final Map<String, TableInfo.Column> _columnsBudgets = new HashMap<String, TableInfo.Column>(10);
        _columnsBudgets.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("limitAmount", new TableInfo.Column("limitAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("month", new TableInfo.Column("month", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("year", new TableInfo.Column("year", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("alertThreshold", new TableInfo.Column("alertThreshold", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("isCrucial", new TableInfo.Column("isCrucial", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("minSpendAmount", new TableInfo.Column("minSpendAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBudgets.put("rolloverFromPreviousMonth", new TableInfo.Column("rolloverFromPreviousMonth", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysBudgets = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysBudgets.add(new TableInfo.ForeignKey("categories", "CASCADE", "NO ACTION", Arrays.asList("categoryId"), Arrays.asList("id")));
        _foreignKeysBudgets.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesBudgets = new HashSet<TableInfo.Index>(2);
        _indicesBudgets.add(new TableInfo.Index("index_budgets_categoryId", false, Arrays.asList("categoryId"), Arrays.asList("ASC")));
        _indicesBudgets.add(new TableInfo.Index("index_budgets_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoBudgets = new TableInfo("budgets", _columnsBudgets, _foreignKeysBudgets, _indicesBudgets);
        final TableInfo _existingBudgets = TableInfo.read(connection, "budgets");
        if (!_infoBudgets.equals(_existingBudgets)) {
          return new RoomOpenDelegate.ValidationResult(false, "budgets(com.financetracker.data.models.Budget).\n"
                  + " Expected:\n" + _infoBudgets + "\n"
                  + " Found:\n" + _existingBudgets);
        }
        final Map<String, TableInfo.Column> _columnsNotificationLogs = new HashMap<String, TableInfo.Column>(7);
        _columnsNotificationLogs.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("isRead", new TableInfo.Column("isRead", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNotificationLogs.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysNotificationLogs = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesNotificationLogs = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNotificationLogs = new TableInfo("notification_logs", _columnsNotificationLogs, _foreignKeysNotificationLogs, _indicesNotificationLogs);
        final TableInfo _existingNotificationLogs = TableInfo.read(connection, "notification_logs");
        if (!_infoNotificationLogs.equals(_existingNotificationLogs)) {
          return new RoomOpenDelegate.ValidationResult(false, "notification_logs(com.financetracker.data.models.NotificationLog).\n"
                  + " Expected:\n" + _infoNotificationLogs + "\n"
                  + " Found:\n" + _existingNotificationLogs);
        }
        final Map<String, TableInfo.Column> _columnsAssets = new HashMap<String, TableInfo.Column>(6);
        _columnsAssets.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssets.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssets.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssets.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssets.put("value", new TableInfo.Column("value", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsAssets.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysAssets = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysAssets.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesAssets = new HashSet<TableInfo.Index>(1);
        _indicesAssets.add(new TableInfo.Index("index_assets_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoAssets = new TableInfo("assets", _columnsAssets, _foreignKeysAssets, _indicesAssets);
        final TableInfo _existingAssets = TableInfo.read(connection, "assets");
        if (!_infoAssets.equals(_existingAssets)) {
          return new RoomOpenDelegate.ValidationResult(false, "assets(com.financetracker.data.models.Asset).\n"
                  + " Expected:\n" + _infoAssets + "\n"
                  + " Found:\n" + _existingAssets);
        }
        final Map<String, TableInfo.Column> _columnsLiabilities = new HashMap<String, TableInfo.Column>(6);
        _columnsLiabilities.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLiabilities.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLiabilities.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLiabilities.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLiabilities.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLiabilities.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysLiabilities = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysLiabilities.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesLiabilities = new HashSet<TableInfo.Index>(1);
        _indicesLiabilities.add(new TableInfo.Index("index_liabilities_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoLiabilities = new TableInfo("liabilities", _columnsLiabilities, _foreignKeysLiabilities, _indicesLiabilities);
        final TableInfo _existingLiabilities = TableInfo.read(connection, "liabilities");
        if (!_infoLiabilities.equals(_existingLiabilities)) {
          return new RoomOpenDelegate.ValidationResult(false, "liabilities(com.financetracker.data.models.Liability).\n"
                  + " Expected:\n" + _infoLiabilities + "\n"
                  + " Found:\n" + _existingLiabilities);
        }
        final Map<String, TableInfo.Column> _columnsGoals = new HashMap<String, TableInfo.Column>(8);
        _columnsGoals.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("targetAmount", new TableInfo.Column("targetAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("savedAmount", new TableInfo.Column("savedAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("deadline", new TableInfo.Column("deadline", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGoals.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysGoals = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysGoals.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesGoals = new HashSet<TableInfo.Index>(1);
        _indicesGoals.add(new TableInfo.Index("index_goals_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoGoals = new TableInfo("goals", _columnsGoals, _foreignKeysGoals, _indicesGoals);
        final TableInfo _existingGoals = TableInfo.read(connection, "goals");
        if (!_infoGoals.equals(_existingGoals)) {
          return new RoomOpenDelegate.ValidationResult(false, "goals(com.financetracker.data.models.Goal).\n"
                  + " Expected:\n" + _infoGoals + "\n"
                  + " Found:\n" + _existingGoals);
        }
        final Map<String, TableInfo.Column> _columnsBills = new HashMap<String, TableInfo.Column>(10);
        _columnsBills.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("isRecurring", new TableInfo.Column("isRecurring", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("recurrenceInterval", new TableInfo.Column("recurrenceInterval", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("lastPaidDate", new TableInfo.Column("lastPaidDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBills.put("isPaid", new TableInfo.Column("isPaid", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysBills = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysBills.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesBills = new HashSet<TableInfo.Index>(1);
        _indicesBills.add(new TableInfo.Index("index_bills_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoBills = new TableInfo("bills", _columnsBills, _foreignKeysBills, _indicesBills);
        final TableInfo _existingBills = TableInfo.read(connection, "bills");
        if (!_infoBills.equals(_existingBills)) {
          return new RoomOpenDelegate.ValidationResult(false, "bills(com.financetracker.data.models.Bill).\n"
                  + " Expected:\n" + _infoBills + "\n"
                  + " Found:\n" + _existingBills);
        }
        final Map<String, TableInfo.Column> _columnsCategoryMaps = new HashMap<String, TableInfo.Column>(5);
        _columnsCategoryMaps.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoryMaps.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoryMaps.put("merchant", new TableInfo.Column("merchant", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoryMaps.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCategoryMaps.put("categoryName", new TableInfo.Column("categoryName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysCategoryMaps = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesCategoryMaps = new HashSet<TableInfo.Index>(1);
        _indicesCategoryMaps.add(new TableInfo.Index("index_category_maps_userId_merchant", true, Arrays.asList("userId", "merchant"), Arrays.asList("ASC", "ASC")));
        final TableInfo _infoCategoryMaps = new TableInfo("category_maps", _columnsCategoryMaps, _foreignKeysCategoryMaps, _indicesCategoryMaps);
        final TableInfo _existingCategoryMaps = TableInfo.read(connection, "category_maps");
        if (!_infoCategoryMaps.equals(_existingCategoryMaps)) {
          return new RoomOpenDelegate.ValidationResult(false, "category_maps(com.financetracker.data.models.CategoryMap).\n"
                  + " Expected:\n" + _infoCategoryMaps + "\n"
                  + " Found:\n" + _existingCategoryMaps);
        }
        final Map<String, TableInfo.Column> _columnsChamas = new HashMap<String, TableInfo.Column>(8);
        _columnsChamas.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("adminId", new TableInfo.Column("adminId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("goalAmount", new TableInfo.Column("goalAmount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("totalContribution", new TableInfo.Column("totalContribution", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("memberCount", new TableInfo.Column("memberCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamas.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysChamas = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysChamas.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("adminId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesChamas = new HashSet<TableInfo.Index>(1);
        _indicesChamas.add(new TableInfo.Index("index_chamas_adminId", false, Arrays.asList("adminId"), Arrays.asList("ASC")));
        final TableInfo _infoChamas = new TableInfo("chamas", _columnsChamas, _foreignKeysChamas, _indicesChamas);
        final TableInfo _existingChamas = TableInfo.read(connection, "chamas");
        if (!_infoChamas.equals(_existingChamas)) {
          return new RoomOpenDelegate.ValidationResult(false, "chamas(com.financetracker.data.models.Chama).\n"
                  + " Expected:\n" + _infoChamas + "\n"
                  + " Found:\n" + _existingChamas);
        }
        final Map<String, TableInfo.Column> _columnsChamaMembers = new HashMap<String, TableInfo.Column>(4);
        _columnsChamaMembers.put("chamaId", new TableInfo.Column("chamaId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaMembers.put("userId", new TableInfo.Column("userId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaMembers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaMembers.put("joinedAt", new TableInfo.Column("joinedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysChamaMembers = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysChamaMembers.add(new TableInfo.ForeignKey("chamas", "CASCADE", "NO ACTION", Arrays.asList("chamaId"), Arrays.asList("id")));
        _foreignKeysChamaMembers.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesChamaMembers = new HashSet<TableInfo.Index>(1);
        _indicesChamaMembers.add(new TableInfo.Index("index_chama_members_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoChamaMembers = new TableInfo("chama_members", _columnsChamaMembers, _foreignKeysChamaMembers, _indicesChamaMembers);
        final TableInfo _existingChamaMembers = TableInfo.read(connection, "chama_members");
        if (!_infoChamaMembers.equals(_existingChamaMembers)) {
          return new RoomOpenDelegate.ValidationResult(false, "chama_members(com.financetracker.data.models.ChamaMember).\n"
                  + " Expected:\n" + _infoChamaMembers + "\n"
                  + " Found:\n" + _existingChamaMembers);
        }
        final Map<String, TableInfo.Column> _columnsChamaContributions = new HashMap<String, TableInfo.Column>(6);
        _columnsChamaContributions.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaContributions.put("chamaId", new TableInfo.Column("chamaId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaContributions.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaContributions.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaContributions.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChamaContributions.put("reference", new TableInfo.Column("reference", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysChamaContributions = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysChamaContributions.add(new TableInfo.ForeignKey("chamas", "CASCADE", "NO ACTION", Arrays.asList("chamaId"), Arrays.asList("id")));
        _foreignKeysChamaContributions.add(new TableInfo.ForeignKey("users", "CASCADE", "NO ACTION", Arrays.asList("userId"), Arrays.asList("id")));
        final Set<TableInfo.Index> _indicesChamaContributions = new HashSet<TableInfo.Index>(2);
        _indicesChamaContributions.add(new TableInfo.Index("index_chama_contributions_chamaId", false, Arrays.asList("chamaId"), Arrays.asList("ASC")));
        _indicesChamaContributions.add(new TableInfo.Index("index_chama_contributions_userId", false, Arrays.asList("userId"), Arrays.asList("ASC")));
        final TableInfo _infoChamaContributions = new TableInfo("chama_contributions", _columnsChamaContributions, _foreignKeysChamaContributions, _indicesChamaContributions);
        final TableInfo _existingChamaContributions = TableInfo.read(connection, "chama_contributions");
        if (!_infoChamaContributions.equals(_existingChamaContributions)) {
          return new RoomOpenDelegate.ValidationResult(false, "chama_contributions(com.financetracker.data.models.ChamaContribution).\n"
                  + " Expected:\n" + _infoChamaContributions + "\n"
                  + " Found:\n" + _existingChamaContributions);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users", "categories", "transactions", "budgets", "notification_logs", "assets", "liabilities", "goals", "bills", "category_maps", "chamas", "chama_members", "chama_contributions");
  }

  @Override
  public void clearAllTables() {
    super.performClear(true, "users", "categories", "transactions", "budgets", "notification_logs", "assets", "liabilities", "goals", "bills", "category_maps", "chamas", "chama_members", "chama_contributions");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TransactionDao.class, TransactionDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BudgetDao.class, BudgetDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CategoryDao.class, CategoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NotificationLogDao.class, NotificationLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(AssetDao.class, AssetDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(LiabilityDao.class, LiabilityDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GoalDao.class, GoalDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BillDao.class, BillDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CategoryMapDao.class, CategoryMapDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ChamaDao.class, ChamaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TransactionDao transactionDao() {
    if (_transactionDao != null) {
      return _transactionDao;
    } else {
      synchronized(this) {
        if(_transactionDao == null) {
          _transactionDao = new TransactionDao_Impl(this);
        }
        return _transactionDao;
      }
    }
  }

  @Override
  public BudgetDao budgetDao() {
    if (_budgetDao != null) {
      return _budgetDao;
    } else {
      synchronized(this) {
        if(_budgetDao == null) {
          _budgetDao = new BudgetDao_Impl(this);
        }
        return _budgetDao;
      }
    }
  }

  @Override
  public CategoryDao categoryDao() {
    if (_categoryDao != null) {
      return _categoryDao;
    } else {
      synchronized(this) {
        if(_categoryDao == null) {
          _categoryDao = new CategoryDao_Impl(this);
        }
        return _categoryDao;
      }
    }
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public NotificationLogDao notificationLogDao() {
    if (_notificationLogDao != null) {
      return _notificationLogDao;
    } else {
      synchronized(this) {
        if(_notificationLogDao == null) {
          _notificationLogDao = new NotificationLogDao_Impl(this);
        }
        return _notificationLogDao;
      }
    }
  }

  @Override
  public AssetDao assetDao() {
    if (_assetDao != null) {
      return _assetDao;
    } else {
      synchronized(this) {
        if(_assetDao == null) {
          _assetDao = new AssetDao_Impl(this);
        }
        return _assetDao;
      }
    }
  }

  @Override
  public LiabilityDao liabilityDao() {
    if (_liabilityDao != null) {
      return _liabilityDao;
    } else {
      synchronized(this) {
        if(_liabilityDao == null) {
          _liabilityDao = new LiabilityDao_Impl(this);
        }
        return _liabilityDao;
      }
    }
  }

  @Override
  public GoalDao goalDao() {
    if (_goalDao != null) {
      return _goalDao;
    } else {
      synchronized(this) {
        if(_goalDao == null) {
          _goalDao = new GoalDao_Impl(this);
        }
        return _goalDao;
      }
    }
  }

  @Override
  public BillDao billDao() {
    if (_billDao != null) {
      return _billDao;
    } else {
      synchronized(this) {
        if(_billDao == null) {
          _billDao = new BillDao_Impl(this);
        }
        return _billDao;
      }
    }
  }

  @Override
  public CategoryMapDao categoryMapDao() {
    if (_categoryMapDao != null) {
      return _categoryMapDao;
    } else {
      synchronized(this) {
        if(_categoryMapDao == null) {
          _categoryMapDao = new CategoryMapDao_Impl(this);
        }
        return _categoryMapDao;
      }
    }
  }

  @Override
  public ChamaDao chamaDao() {
    if (_chamaDao != null) {
      return _chamaDao;
    } else {
      synchronized(this) {
        if(_chamaDao == null) {
          _chamaDao = new ChamaDao_Impl(this);
        }
        return _chamaDao;
      }
    }
  }
}
