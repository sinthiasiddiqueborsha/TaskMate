package com.smarttask.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TaskReminderDao_Impl implements TaskReminderDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TaskReminderEntity> __insertionAdapterOfTaskReminderEntity;

  private final EntityDeletionOrUpdateAdapter<TaskReminderEntity> __deletionAdapterOfTaskReminderEntity;

  private final EntityDeletionOrUpdateAdapter<TaskReminderEntity> __updateAdapterOfTaskReminderEntity;

  private final SharedSQLiteStatement __preparedStmtOfSetReminderFired;

  public TaskReminderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTaskReminderEntity = new EntityInsertionAdapter<TaskReminderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `task_reminders` (`id`,`task_id`,`trigger_time_millis`,`label`,`is_fired`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskReminderEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTaskId());
        statement.bindLong(3, entity.getTriggerTimeMillis());
        if (entity.getLabel() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getLabel());
        }
        final int _tmp = entity.isFired() ? 1 : 0;
        statement.bindLong(5, _tmp);
      }
    };
    this.__deletionAdapterOfTaskReminderEntity = new EntityDeletionOrUpdateAdapter<TaskReminderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `task_reminders` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskReminderEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTaskReminderEntity = new EntityDeletionOrUpdateAdapter<TaskReminderEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `task_reminders` SET `id` = ?,`task_id` = ?,`trigger_time_millis` = ?,`label` = ?,`is_fired` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskReminderEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTaskId());
        statement.bindLong(3, entity.getTriggerTimeMillis());
        if (entity.getLabel() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getLabel());
        }
        final int _tmp = entity.isFired() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.getId());
      }
    };
    this.__preparedStmtOfSetReminderFired = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE task_reminders SET is_fired = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertReminder(final TaskReminderEntity reminder,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTaskReminderEntity.insertAndReturnId(reminder);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteReminder(final TaskReminderEntity reminder,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTaskReminderEntity.handle(reminder);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateReminder(final TaskReminderEntity reminder,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTaskReminderEntity.handle(reminder);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object setReminderFired(final int id, final boolean isFired,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetReminderFired.acquire();
        int _argIndex = 1;
        final int _tmp = isFired ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfSetReminderFired.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<TaskReminderEntity>> getRemindersForTask(final int taskId) {
    final String _sql = "SELECT * FROM task_reminders WHERE task_id = ? ORDER BY trigger_time_millis ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, taskId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"task_reminders"}, new Callable<List<TaskReminderEntity>>() {
      @Override
      @NonNull
      public List<TaskReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "task_id");
          final int _cursorIndexOfTriggerTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "trigger_time_millis");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final int _cursorIndexOfIsFired = CursorUtil.getColumnIndexOrThrow(_cursor, "is_fired");
          final List<TaskReminderEntity> _result = new ArrayList<TaskReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskReminderEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpTaskId;
            _tmpTaskId = _cursor.getInt(_cursorIndexOfTaskId);
            final long _tmpTriggerTimeMillis;
            _tmpTriggerTimeMillis = _cursor.getLong(_cursorIndexOfTriggerTimeMillis);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            final boolean _tmpIsFired;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFired);
            _tmpIsFired = _tmp != 0;
            _item = new TaskReminderEntity(_tmpId,_tmpTaskId,_tmpTriggerTimeMillis,_tmpLabel,_tmpIsFired);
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
  public Object getRemindersForTaskDirect(final int taskId,
      final Continuation<? super List<TaskReminderEntity>> $completion) {
    final String _sql = "SELECT * FROM task_reminders WHERE task_id = ? ORDER BY trigger_time_millis ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, taskId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TaskReminderEntity>>() {
      @Override
      @NonNull
      public List<TaskReminderEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTaskId = CursorUtil.getColumnIndexOrThrow(_cursor, "task_id");
          final int _cursorIndexOfTriggerTimeMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "trigger_time_millis");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final int _cursorIndexOfIsFired = CursorUtil.getColumnIndexOrThrow(_cursor, "is_fired");
          final List<TaskReminderEntity> _result = new ArrayList<TaskReminderEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskReminderEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpTaskId;
            _tmpTaskId = _cursor.getInt(_cursorIndexOfTaskId);
            final long _tmpTriggerTimeMillis;
            _tmpTriggerTimeMillis = _cursor.getLong(_cursorIndexOfTriggerTimeMillis);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            final boolean _tmpIsFired;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFired);
            _tmpIsFired = _tmp != 0;
            _item = new TaskReminderEntity(_tmpId,_tmpTaskId,_tmpTriggerTimeMillis,_tmpLabel,_tmpIsFired);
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
}
