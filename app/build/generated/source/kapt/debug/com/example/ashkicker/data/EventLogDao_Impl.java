package com.example.ashkicker.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.IllegalArgumentException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class EventLogDao_Impl implements EventLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<EventLog> __insertionAdapterOfEventLog;

  private final EntityDeletionOrUpdateAdapter<EventLog> __updateAdapterOfEventLog;

  public EventLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEventLog = new EntityInsertionAdapter<EventLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `event_log` (`id`,`timestamp`,`secondsFromWeekStart`,`type`,`bioavailabilityScalar`,`paradoxReason`,`predictedCpAtEvent`,`residualError`,`latitude`,`longitude`,`wifiSsidHash`,`stepCountLast10m`,`batteryLevel`,`label`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventLog entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindLong(3, entity.getSecondsFromWeekStart());
        statement.bindString(4, __EventType_enumToString(entity.getType()));
        statement.bindDouble(5, entity.getBioavailabilityScalar());
        statement.bindString(6, __ParadoxReason_enumToString(entity.getParadoxReason()));
        statement.bindDouble(7, entity.getPredictedCpAtEvent());
        statement.bindDouble(8, entity.getResidualError());
        if (entity.getLatitude() == null) {
          statement.bindNull(9);
        } else {
          statement.bindDouble(9, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getLongitude());
        }
        if (entity.getWifiSsidHash() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getWifiSsidHash());
        }
        statement.bindLong(12, entity.getStepCountLast10m());
        statement.bindLong(13, entity.getBatteryLevel());
        if (entity.getLabel() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getLabel());
        }
      }
    };
    this.__updateAdapterOfEventLog = new EntityDeletionOrUpdateAdapter<EventLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `event_log` SET `id` = ?,`timestamp` = ?,`secondsFromWeekStart` = ?,`type` = ?,`bioavailabilityScalar` = ?,`paradoxReason` = ?,`predictedCpAtEvent` = ?,`residualError` = ?,`latitude` = ?,`longitude` = ?,`wifiSsidHash` = ?,`stepCountLast10m` = ?,`batteryLevel` = ?,`label` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventLog entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindLong(3, entity.getSecondsFromWeekStart());
        statement.bindString(4, __EventType_enumToString(entity.getType()));
        statement.bindDouble(5, entity.getBioavailabilityScalar());
        statement.bindString(6, __ParadoxReason_enumToString(entity.getParadoxReason()));
        statement.bindDouble(7, entity.getPredictedCpAtEvent());
        statement.bindDouble(8, entity.getResidualError());
        if (entity.getLatitude() == null) {
          statement.bindNull(9);
        } else {
          statement.bindDouble(9, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getLongitude());
        }
        if (entity.getWifiSsidHash() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getWifiSsidHash());
        }
        statement.bindLong(12, entity.getStepCountLast10m());
        statement.bindLong(13, entity.getBatteryLevel());
        if (entity.getLabel() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getLabel());
        }
        statement.bindLong(15, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final EventLog event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfEventLog.insert(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final EventLog event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEventLog.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAll(final List<EventLog> events,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEventLog.handleMultiple(events);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<EventLog>> getAllEvents() {
    final String _sql = "SELECT * FROM event_log ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"event_log"}, new Callable<List<EventLog>>() {
      @Override
      @NonNull
      public List<EventLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSecondsFromWeekStart = CursorUtil.getColumnIndexOrThrow(_cursor, "secondsFromWeekStart");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfBioavailabilityScalar = CursorUtil.getColumnIndexOrThrow(_cursor, "bioavailabilityScalar");
          final int _cursorIndexOfParadoxReason = CursorUtil.getColumnIndexOrThrow(_cursor, "paradoxReason");
          final int _cursorIndexOfPredictedCpAtEvent = CursorUtil.getColumnIndexOrThrow(_cursor, "predictedCpAtEvent");
          final int _cursorIndexOfResidualError = CursorUtil.getColumnIndexOrThrow(_cursor, "residualError");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfWifiSsidHash = CursorUtil.getColumnIndexOrThrow(_cursor, "wifiSsidHash");
          final int _cursorIndexOfStepCountLast10m = CursorUtil.getColumnIndexOrThrow(_cursor, "stepCountLast10m");
          final int _cursorIndexOfBatteryLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryLevel");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<EventLog> _result = new ArrayList<EventLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventLog _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final long _tmpSecondsFromWeekStart;
            _tmpSecondsFromWeekStart = _cursor.getLong(_cursorIndexOfSecondsFromWeekStart);
            final EventType _tmpType;
            _tmpType = __EventType_stringToEnum(_cursor.getString(_cursorIndexOfType));
            final double _tmpBioavailabilityScalar;
            _tmpBioavailabilityScalar = _cursor.getDouble(_cursorIndexOfBioavailabilityScalar);
            final ParadoxReason _tmpParadoxReason;
            _tmpParadoxReason = __ParadoxReason_stringToEnum(_cursor.getString(_cursorIndexOfParadoxReason));
            final double _tmpPredictedCpAtEvent;
            _tmpPredictedCpAtEvent = _cursor.getDouble(_cursorIndexOfPredictedCpAtEvent);
            final double _tmpResidualError;
            _tmpResidualError = _cursor.getDouble(_cursorIndexOfResidualError);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final String _tmpWifiSsidHash;
            if (_cursor.isNull(_cursorIndexOfWifiSsidHash)) {
              _tmpWifiSsidHash = null;
            } else {
              _tmpWifiSsidHash = _cursor.getString(_cursorIndexOfWifiSsidHash);
            }
            final int _tmpStepCountLast10m;
            _tmpStepCountLast10m = _cursor.getInt(_cursorIndexOfStepCountLast10m);
            final int _tmpBatteryLevel;
            _tmpBatteryLevel = _cursor.getInt(_cursorIndexOfBatteryLevel);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new EventLog(_tmpId,_tmpTimestamp,_tmpSecondsFromWeekStart,_tmpType,_tmpBioavailabilityScalar,_tmpParadoxReason,_tmpPredictedCpAtEvent,_tmpResidualError,_tmpLatitude,_tmpLongitude,_tmpWifiSsidHash,_tmpStepCountLast10m,_tmpBatteryLevel,_tmpLabel);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getAllEventsSnapshot(final Continuation<? super List<EventLog>> $completion) {
    final String _sql = "SELECT * FROM event_log ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<EventLog>>() {
      @Override
      @NonNull
      public List<EventLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfSecondsFromWeekStart = CursorUtil.getColumnIndexOrThrow(_cursor, "secondsFromWeekStart");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfBioavailabilityScalar = CursorUtil.getColumnIndexOrThrow(_cursor, "bioavailabilityScalar");
          final int _cursorIndexOfParadoxReason = CursorUtil.getColumnIndexOrThrow(_cursor, "paradoxReason");
          final int _cursorIndexOfPredictedCpAtEvent = CursorUtil.getColumnIndexOrThrow(_cursor, "predictedCpAtEvent");
          final int _cursorIndexOfResidualError = CursorUtil.getColumnIndexOrThrow(_cursor, "residualError");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfWifiSsidHash = CursorUtil.getColumnIndexOrThrow(_cursor, "wifiSsidHash");
          final int _cursorIndexOfStepCountLast10m = CursorUtil.getColumnIndexOrThrow(_cursor, "stepCountLast10m");
          final int _cursorIndexOfBatteryLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryLevel");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<EventLog> _result = new ArrayList<EventLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventLog _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final long _tmpSecondsFromWeekStart;
            _tmpSecondsFromWeekStart = _cursor.getLong(_cursorIndexOfSecondsFromWeekStart);
            final EventType _tmpType;
            _tmpType = __EventType_stringToEnum(_cursor.getString(_cursorIndexOfType));
            final double _tmpBioavailabilityScalar;
            _tmpBioavailabilityScalar = _cursor.getDouble(_cursorIndexOfBioavailabilityScalar);
            final ParadoxReason _tmpParadoxReason;
            _tmpParadoxReason = __ParadoxReason_stringToEnum(_cursor.getString(_cursorIndexOfParadoxReason));
            final double _tmpPredictedCpAtEvent;
            _tmpPredictedCpAtEvent = _cursor.getDouble(_cursorIndexOfPredictedCpAtEvent);
            final double _tmpResidualError;
            _tmpResidualError = _cursor.getDouble(_cursorIndexOfResidualError);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final String _tmpWifiSsidHash;
            if (_cursor.isNull(_cursorIndexOfWifiSsidHash)) {
              _tmpWifiSsidHash = null;
            } else {
              _tmpWifiSsidHash = _cursor.getString(_cursorIndexOfWifiSsidHash);
            }
            final int _tmpStepCountLast10m;
            _tmpStepCountLast10m = _cursor.getInt(_cursorIndexOfStepCountLast10m);
            final int _tmpBatteryLevel;
            _tmpBatteryLevel = _cursor.getInt(_cursorIndexOfBatteryLevel);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new EventLog(_tmpId,_tmpTimestamp,_tmpSecondsFromWeekStart,_tmpType,_tmpBioavailabilityScalar,_tmpParadoxReason,_tmpPredictedCpAtEvent,_tmpResidualError,_tmpLatitude,_tmpLongitude,_tmpWifiSsidHash,_tmpStepCountLast10m,_tmpBatteryLevel,_tmpLabel);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private String __EventType_enumToString(@NonNull final EventType _value) {
    switch (_value) {
      case SMOKE: return "SMOKE";
      case NRT: return "NRT";
      case AUTO_PROMPT: return "AUTO_PROMPT";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private String __ParadoxReason_enumToString(@NonNull final ParadoxReason _value) {
    switch (_value) {
      case TECHNIQUE: return "TECHNIQUE";
      case HABIT: return "HABIT";
      case RUSH: return "RUSH";
      case NONE: return "NONE";
      default: throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: " + _value);
    }
  }

  private EventType __EventType_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "SMOKE": return EventType.SMOKE;
      case "NRT": return EventType.NRT;
      case "AUTO_PROMPT": return EventType.AUTO_PROMPT;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }

  private ParadoxReason __ParadoxReason_stringToEnum(@NonNull final String _value) {
    switch (_value) {
      case "TECHNIQUE": return ParadoxReason.TECHNIQUE;
      case "HABIT": return ParadoxReason.HABIT;
      case "RUSH": return ParadoxReason.RUSH;
      case "NONE": return ParadoxReason.NONE;
      default: throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + _value);
    }
  }
}
