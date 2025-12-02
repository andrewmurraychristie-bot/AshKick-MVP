package com.example.ashkicker.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class UserBioProfileDao_Impl implements UserBioProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserBioProfile> __insertionAdapterOfUserBioProfile;

  public UserBioProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserBioProfile = new EntityInsertionAdapter<UserBioProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_bio_profile` (`id`,`currentKe`,`mecFloor`,`cToxCeiling`,`baselineDailyCapMg`,`isCalibrationMode`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserBioProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getCurrentKe());
        statement.bindDouble(3, entity.getMecFloor());
        statement.bindDouble(4, entity.getCToxCeiling());
        statement.bindDouble(5, entity.getBaselineDailyCapMg());
        final int _tmp = entity.isCalibrationMode() ? 1 : 0;
        statement.bindLong(6, _tmp);
      }
    };
  }

  @Override
  public Object insert(final UserBioProfile profile, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserBioProfile.insert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserBioProfile> getProfile() {
    final String _sql = "SELECT * FROM user_bio_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_bio_profile"}, new Callable<UserBioProfile>() {
      @Override
      @Nullable
      public UserBioProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCurrentKe = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKe");
          final int _cursorIndexOfMecFloor = CursorUtil.getColumnIndexOrThrow(_cursor, "mecFloor");
          final int _cursorIndexOfCToxCeiling = CursorUtil.getColumnIndexOrThrow(_cursor, "cToxCeiling");
          final int _cursorIndexOfBaselineDailyCapMg = CursorUtil.getColumnIndexOrThrow(_cursor, "baselineDailyCapMg");
          final int _cursorIndexOfIsCalibrationMode = CursorUtil.getColumnIndexOrThrow(_cursor, "isCalibrationMode");
          final UserBioProfile _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final double _tmpCurrentKe;
            _tmpCurrentKe = _cursor.getDouble(_cursorIndexOfCurrentKe);
            final double _tmpMecFloor;
            _tmpMecFloor = _cursor.getDouble(_cursorIndexOfMecFloor);
            final double _tmpCToxCeiling;
            _tmpCToxCeiling = _cursor.getDouble(_cursorIndexOfCToxCeiling);
            final double _tmpBaselineDailyCapMg;
            _tmpBaselineDailyCapMg = _cursor.getDouble(_cursorIndexOfBaselineDailyCapMg);
            final boolean _tmpIsCalibrationMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCalibrationMode);
            _tmpIsCalibrationMode = _tmp != 0;
            _result = new UserBioProfile(_tmpId,_tmpCurrentKe,_tmpMecFloor,_tmpCToxCeiling,_tmpBaselineDailyCapMg,_tmpIsCalibrationMode);
          } else {
            _result = null;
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
  public Object getProfileSnapshot(final Continuation<? super UserBioProfile> $completion) {
    final String _sql = "SELECT * FROM user_bio_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserBioProfile>() {
      @Override
      @Nullable
      public UserBioProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCurrentKe = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKe");
          final int _cursorIndexOfMecFloor = CursorUtil.getColumnIndexOrThrow(_cursor, "mecFloor");
          final int _cursorIndexOfCToxCeiling = CursorUtil.getColumnIndexOrThrow(_cursor, "cToxCeiling");
          final int _cursorIndexOfBaselineDailyCapMg = CursorUtil.getColumnIndexOrThrow(_cursor, "baselineDailyCapMg");
          final int _cursorIndexOfIsCalibrationMode = CursorUtil.getColumnIndexOrThrow(_cursor, "isCalibrationMode");
          final UserBioProfile _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final double _tmpCurrentKe;
            _tmpCurrentKe = _cursor.getDouble(_cursorIndexOfCurrentKe);
            final double _tmpMecFloor;
            _tmpMecFloor = _cursor.getDouble(_cursorIndexOfMecFloor);
            final double _tmpCToxCeiling;
            _tmpCToxCeiling = _cursor.getDouble(_cursorIndexOfCToxCeiling);
            final double _tmpBaselineDailyCapMg;
            _tmpBaselineDailyCapMg = _cursor.getDouble(_cursorIndexOfBaselineDailyCapMg);
            final boolean _tmpIsCalibrationMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCalibrationMode);
            _tmpIsCalibrationMode = _tmp != 0;
            _result = new UserBioProfile(_tmpId,_tmpCurrentKe,_tmpMecFloor,_tmpCToxCeiling,_tmpBaselineDailyCapMg,_tmpIsCalibrationMode);
          } else {
            _result = null;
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
}
