package com.example.ashkicker.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile EventDao _eventDao;

  private volatile EventLogDao _eventLogDao;

  private volatile UserBioProfileDao _userBioProfileDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `doseMg` REAL NOT NULL, `ka` REAL NOT NULL, `lagMin` INTEGER NOT NULL, `label` TEXT NOT NULL, `latitude` REAL, `longitude` REAL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_bio_profile` (`id` INTEGER NOT NULL, `currentKe` REAL NOT NULL, `mecFloor` REAL NOT NULL, `cToxCeiling` REAL NOT NULL, `baselineDailyCapMg` REAL NOT NULL, `isCalibrationMode` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `event_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `secondsFromWeekStart` INTEGER NOT NULL, `type` TEXT NOT NULL, `bioavailabilityScalar` REAL NOT NULL, `paradoxReason` TEXT NOT NULL, `predictedCpAtEvent` REAL NOT NULL, `residualError` REAL NOT NULL, `latitude` REAL, `longitude` REAL, `wifiSsidHash` TEXT, `stepCountLast10m` INTEGER NOT NULL, `batteryLevel` INTEGER NOT NULL, `label` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `spatio_temporal_clusters` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `lat` REAL NOT NULL, `lon` REAL NOT NULL, `radiusMeters` REAL NOT NULL, `timeSecondsStart` INTEGER NOT NULL, `timeSecondsEnd` INTEGER NOT NULL, `maverickScore` REAL NOT NULL, `isMorningRoutine` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4d296d77911905963f23ca9c99991d84')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `events`");
        db.execSQL("DROP TABLE IF EXISTS `user_bio_profile`");
        db.execSQL("DROP TABLE IF EXISTS `event_log`");
        db.execSQL("DROP TABLE IF EXISTS `spatio_temporal_clusters`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsEvents = new HashMap<String, TableInfo.Column>(9);
        _columnsEvents.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("doseMg", new TableInfo.Column("doseMg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("ka", new TableInfo.Column("ka", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("lagMin", new TableInfo.Column("lagMin", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("latitude", new TableInfo.Column("latitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEvents.put("longitude", new TableInfo.Column("longitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEvents = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEvents = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEvents = new TableInfo("events", _columnsEvents, _foreignKeysEvents, _indicesEvents);
        final TableInfo _existingEvents = TableInfo.read(db, "events");
        if (!_infoEvents.equals(_existingEvents)) {
          return new RoomOpenHelper.ValidationResult(false, "events(com.example.ashkicker.data.EventEntity).\n"
                  + " Expected:\n" + _infoEvents + "\n"
                  + " Found:\n" + _existingEvents);
        }
        final HashMap<String, TableInfo.Column> _columnsUserBioProfile = new HashMap<String, TableInfo.Column>(6);
        _columnsUserBioProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("currentKe", new TableInfo.Column("currentKe", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("mecFloor", new TableInfo.Column("mecFloor", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("cToxCeiling", new TableInfo.Column("cToxCeiling", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("baselineDailyCapMg", new TableInfo.Column("baselineDailyCapMg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("isCalibrationMode", new TableInfo.Column("isCalibrationMode", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserBioProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserBioProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserBioProfile = new TableInfo("user_bio_profile", _columnsUserBioProfile, _foreignKeysUserBioProfile, _indicesUserBioProfile);
        final TableInfo _existingUserBioProfile = TableInfo.read(db, "user_bio_profile");
        if (!_infoUserBioProfile.equals(_existingUserBioProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_bio_profile(com.example.ashkicker.data.UserBioProfile).\n"
                  + " Expected:\n" + _infoUserBioProfile + "\n"
                  + " Found:\n" + _existingUserBioProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsEventLog = new HashMap<String, TableInfo.Column>(14);
        _columnsEventLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("secondsFromWeekStart", new TableInfo.Column("secondsFromWeekStart", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("bioavailabilityScalar", new TableInfo.Column("bioavailabilityScalar", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("paradoxReason", new TableInfo.Column("paradoxReason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("predictedCpAtEvent", new TableInfo.Column("predictedCpAtEvent", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("residualError", new TableInfo.Column("residualError", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("latitude", new TableInfo.Column("latitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("longitude", new TableInfo.Column("longitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("wifiSsidHash", new TableInfo.Column("wifiSsidHash", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("stepCountLast10m", new TableInfo.Column("stepCountLast10m", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("batteryLevel", new TableInfo.Column("batteryLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEventLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEventLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEventLog = new TableInfo("event_log", _columnsEventLog, _foreignKeysEventLog, _indicesEventLog);
        final TableInfo _existingEventLog = TableInfo.read(db, "event_log");
        if (!_infoEventLog.equals(_existingEventLog)) {
          return new RoomOpenHelper.ValidationResult(false, "event_log(com.example.ashkicker.data.EventLog).\n"
                  + " Expected:\n" + _infoEventLog + "\n"
                  + " Found:\n" + _existingEventLog);
        }
        final HashMap<String, TableInfo.Column> _columnsSpatioTemporalClusters = new HashMap<String, TableInfo.Column>(8);
        _columnsSpatioTemporalClusters.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("lat", new TableInfo.Column("lat", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("lon", new TableInfo.Column("lon", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("radiusMeters", new TableInfo.Column("radiusMeters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("timeSecondsStart", new TableInfo.Column("timeSecondsStart", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("timeSecondsEnd", new TableInfo.Column("timeSecondsEnd", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("maverickScore", new TableInfo.Column("maverickScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("isMorningRoutine", new TableInfo.Column("isMorningRoutine", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSpatioTemporalClusters = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSpatioTemporalClusters = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSpatioTemporalClusters = new TableInfo("spatio_temporal_clusters", _columnsSpatioTemporalClusters, _foreignKeysSpatioTemporalClusters, _indicesSpatioTemporalClusters);
        final TableInfo _existingSpatioTemporalClusters = TableInfo.read(db, "spatio_temporal_clusters");
        if (!_infoSpatioTemporalClusters.equals(_existingSpatioTemporalClusters)) {
          return new RoomOpenHelper.ValidationResult(false, "spatio_temporal_clusters(com.example.ashkicker.data.SpatioTemporalCluster).\n"
                  + " Expected:\n" + _infoSpatioTemporalClusters + "\n"
                  + " Found:\n" + _existingSpatioTemporalClusters);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "4d296d77911905963f23ca9c99991d84", "e8f7458088dfa2bdf2d11dcae5319174");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "events","user_bio_profile","event_log","spatio_temporal_clusters");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `events`");
      _db.execSQL("DELETE FROM `user_bio_profile`");
      _db.execSQL("DELETE FROM `event_log`");
      _db.execSQL("DELETE FROM `spatio_temporal_clusters`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(EventDao.class, EventDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(EventLogDao.class, EventLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserBioProfileDao.class, UserBioProfileDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
  public EventDao eventDao() {
    if (_eventDao != null) {
      return _eventDao;
    } else {
      synchronized(this) {
        if(_eventDao == null) {
          _eventDao = new EventDao_Impl(this);
        }
        return _eventDao;
      }
    }
  }

  @Override
  public EventLogDao eventLogDao() {
    if (_eventLogDao != null) {
      return _eventLogDao;
    } else {
      synchronized(this) {
        if(_eventLogDao == null) {
          _eventLogDao = new EventLogDao_Impl(this);
        }
        return _eventLogDao;
      }
    }
  }

  @Override
  public UserBioProfileDao bioProfileDao() {
    if (_userBioProfileDao != null) {
      return _userBioProfileDao;
    } else {
      synchronized(this) {
        if(_userBioProfileDao == null) {
          _userBioProfileDao = new UserBioProfileDao_Impl(this);
        }
        return _userBioProfileDao;
      }
    }
  }
}
