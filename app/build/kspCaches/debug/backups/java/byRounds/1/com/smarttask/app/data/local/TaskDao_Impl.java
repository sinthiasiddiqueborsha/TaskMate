package com.smarttask.app.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import java.lang.Double;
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
public final class TaskDao_Impl implements TaskDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TaskEntity> __insertionAdapterOfTaskEntity;

  private final EntityDeletionOrUpdateAdapter<TaskEntity> __deletionAdapterOfTaskEntity;

  private final EntityDeletionOrUpdateAdapter<TaskEntity> __updateAdapterOfTaskEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteTaskById;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateTaskArchiveStatus;

  private final SharedSQLiteStatement __preparedStmtOfDeleteCompletedTasks;

  private final SharedSQLiteStatement __preparedStmtOfDeleteArchivedTasks;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllTasks;

  public TaskDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTaskEntity = new EntityInsertionAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tasks` (`id`,`title`,`note`,`priority`,`due_at`,`position`,`is_done`,`is_archived`,`created_at`,`completed_at`,`category`,`reminder_at`,`is_pinned`,`recurrence`,`estimated_minutes`,`spent_minutes`,`color_hex`,`subtasks_raw`,`attachment_uri`,`updated_at`,`recurrence_type`,`recurrence_interval`,`recurrence_days_of_week`,`alarm_lead_mins`,`alarm_repeat_interval_mins`,`alarm_snooze_mins`,`location_name`,`latitude`,`longitude`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getNote() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNote());
        }
        statement.bindLong(4, entity.getPriority());
        if (entity.getDueAt() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getDueAt());
        }
        statement.bindLong(6, entity.getPosition());
        final int _tmp = entity.isDone() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isArchived() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindLong(9, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getCompletedAt());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCategory());
        }
        if (entity.getReminderAt() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getReminderAt());
        }
        final int _tmp_2 = entity.isPinned() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        if (entity.getRecurrence() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getRecurrence());
        }
        statement.bindLong(15, entity.getEstimatedMinutes());
        statement.bindLong(16, entity.getSpentMinutes());
        if (entity.getColorHex() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getColorHex());
        }
        if (entity.getSubtasksRaw() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getSubtasksRaw());
        }
        if (entity.getAttachmentUri() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getAttachmentUri());
        }
        statement.bindLong(20, entity.getUpdatedAt());
        statement.bindString(21, entity.getRecurrenceType());
        statement.bindLong(22, entity.getRecurrenceInterval());
        if (entity.getRecurrenceDaysOfWeek() == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, entity.getRecurrenceDaysOfWeek());
        }
        statement.bindLong(24, entity.getAlarmLeadMins());
        statement.bindLong(25, entity.getAlarmRepeatIntervalMins());
        statement.bindLong(26, entity.getAlarmSnoozeMins());
        if (entity.getLocationName() == null) {
          statement.bindNull(27);
        } else {
          statement.bindString(27, entity.getLocationName());
        }
        if (entity.getLatitude() == null) {
          statement.bindNull(28);
        } else {
          statement.bindDouble(28, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(29);
        } else {
          statement.bindDouble(29, entity.getLongitude());
        }
      }
    };
    this.__deletionAdapterOfTaskEntity = new EntityDeletionOrUpdateAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `tasks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfTaskEntity = new EntityDeletionOrUpdateAdapter<TaskEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `tasks` SET `id` = ?,`title` = ?,`note` = ?,`priority` = ?,`due_at` = ?,`position` = ?,`is_done` = ?,`is_archived` = ?,`created_at` = ?,`completed_at` = ?,`category` = ?,`reminder_at` = ?,`is_pinned` = ?,`recurrence` = ?,`estimated_minutes` = ?,`spent_minutes` = ?,`color_hex` = ?,`subtasks_raw` = ?,`attachment_uri` = ?,`updated_at` = ?,`recurrence_type` = ?,`recurrence_interval` = ?,`recurrence_days_of_week` = ?,`alarm_lead_mins` = ?,`alarm_repeat_interval_mins` = ?,`alarm_snooze_mins` = ?,`location_name` = ?,`latitude` = ?,`longitude` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TaskEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getNote() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getNote());
        }
        statement.bindLong(4, entity.getPriority());
        if (entity.getDueAt() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getDueAt());
        }
        statement.bindLong(6, entity.getPosition());
        final int _tmp = entity.isDone() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isArchived() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindLong(9, entity.getCreatedAt());
        if (entity.getCompletedAt() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getCompletedAt());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCategory());
        }
        if (entity.getReminderAt() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getReminderAt());
        }
        final int _tmp_2 = entity.isPinned() ? 1 : 0;
        statement.bindLong(13, _tmp_2);
        if (entity.getRecurrence() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getRecurrence());
        }
        statement.bindLong(15, entity.getEstimatedMinutes());
        statement.bindLong(16, entity.getSpentMinutes());
        if (entity.getColorHex() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getColorHex());
        }
        if (entity.getSubtasksRaw() == null) {
          statement.bindNull(18);
        } else {
          statement.bindString(18, entity.getSubtasksRaw());
        }
        if (entity.getAttachmentUri() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getAttachmentUri());
        }
        statement.bindLong(20, entity.getUpdatedAt());
        statement.bindString(21, entity.getRecurrenceType());
        statement.bindLong(22, entity.getRecurrenceInterval());
        if (entity.getRecurrenceDaysOfWeek() == null) {
          statement.bindNull(23);
        } else {
          statement.bindString(23, entity.getRecurrenceDaysOfWeek());
        }
        statement.bindLong(24, entity.getAlarmLeadMins());
        statement.bindLong(25, entity.getAlarmRepeatIntervalMins());
        statement.bindLong(26, entity.getAlarmSnoozeMins());
        if (entity.getLocationName() == null) {
          statement.bindNull(27);
        } else {
          statement.bindString(27, entity.getLocationName());
        }
        if (entity.getLatitude() == null) {
          statement.bindNull(28);
        } else {
          statement.bindDouble(28, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(29);
        } else {
          statement.bindDouble(29, entity.getLongitude());
        }
        statement.bindLong(30, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteTaskById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTaskStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET is_done = ?, completed_at = ?, updated_at = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateTaskArchiveStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tasks SET is_archived = ?, updated_at = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteCompletedTasks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE is_done = 1 AND is_archived = 0";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteArchivedTasks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks WHERE is_archived = 1";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteAllTasks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tasks";
        return _query;
      }
    };
  }

  @Override
  public Object insertTask(final TaskEntity task, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTaskEntity.insertAndReturnId(task);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertTasks(final List<TaskEntity> tasks,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTaskEntity.insert(tasks);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTask(final TaskEntity task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfTaskEntity.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTask(final TaskEntity task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfTaskEntity.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTaskById(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteTaskById.acquire();
        int _argIndex = 1;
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
          __preparedStmtOfDeleteTaskById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskStatus(final int id, final boolean isDone, final Long completedAt,
      final long updatedAt, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskStatus.acquire();
        int _argIndex = 1;
        final int _tmp = isDone ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        if (completedAt == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindLong(_argIndex, completedAt);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, updatedAt);
        _argIndex = 4;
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
          __preparedStmtOfUpdateTaskStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTaskArchiveStatus(final int id, final boolean isArchived,
      final long updatedAt, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateTaskArchiveStatus.acquire();
        int _argIndex = 1;
        final int _tmp = isArchived ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, updatedAt);
        _argIndex = 3;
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
          __preparedStmtOfUpdateTaskArchiveStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteCompletedTasks(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteCompletedTasks.acquire();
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
          __preparedStmtOfDeleteCompletedTasks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteArchivedTasks(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteArchivedTasks.acquire();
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
          __preparedStmtOfDeleteArchivedTasks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllTasks(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllTasks.acquire();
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
          __preparedStmtOfDeleteAllTasks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<TaskEntity> getTaskById(final int id) {
    final String _sql = "SELECT * FROM tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<TaskEntity>() {
      @Override
      @Nullable
      public TaskEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final TaskEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _result = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Object getTaskByIdDirect(final int id,
      final Continuation<? super TaskEntity> $completion) {
    final String _sql = "SELECT * FROM tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TaskEntity>() {
      @Override
      @Nullable
      public TaskEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final TaskEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _result = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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

  @Override
  public Flow<List<TaskEntity>> getTodoTasks() {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, position ASC, created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<TaskEntity>> getCompletedTasks() {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_done = 1 AND is_archived = 0 ORDER BY completed_at DESC, position ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<TaskEntity>> getArchivedTasks() {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_archived = 1 ORDER BY updated_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<TaskEntity> getNextPendingTask() {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, CASE WHEN due_at IS NULL THEN 1 ELSE 0 END, due_at ASC, position ASC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<TaskEntity>() {
      @Override
      @Nullable
      public TaskEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final TaskEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _result = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Object getNextPendingTaskDirect(final Continuation<? super TaskEntity> $completion) {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, CASE WHEN due_at IS NULL THEN 1 ELSE 0 END, due_at ASC, position ASC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TaskEntity>() {
      @Override
      @Nullable
      public TaskEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final TaskEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _result = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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

  @Override
  public Flow<List<TaskEntity>> searchTasks(final String query) {
    final String _sql = "SELECT * FROM tasks WHERE is_archived = 0 AND (title LIKE '%' || ? || '%' OR note LIKE '%' || ? || '%') ORDER BY is_done ASC, is_pinned DESC, priority DESC, created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<TaskEntity>> getTasksByPriority(final int priority) {
    final String _sql = "SELECT * FROM tasks WHERE priority = ? AND is_archived = 0 ORDER BY is_done ASC, is_pinned DESC, position ASC, created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, priority);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<TaskEntity>> getOverdueTasks(final long currentTimeMillis) {
    final String _sql = "SELECT * FROM tasks WHERE due_at IS NOT NULL AND due_at < ? AND is_done = 0 AND is_archived = 0 ORDER BY due_at ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, currentTimeMillis);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<TaskEntity>> getTasksByCategory(final String category) {
    final String _sql = "SELECT * FROM tasks WHERE category = ? AND is_archived = 0 ORDER BY is_done ASC, position ASC, created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, category);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfNote = CursorUtil.getColumnIndexOrThrow(_cursor, "note");
          final int _cursorIndexOfPriority = CursorUtil.getColumnIndexOrThrow(_cursor, "priority");
          final int _cursorIndexOfDueAt = CursorUtil.getColumnIndexOrThrow(_cursor, "due_at");
          final int _cursorIndexOfPosition = CursorUtil.getColumnIndexOrThrow(_cursor, "position");
          final int _cursorIndexOfIsDone = CursorUtil.getColumnIndexOrThrow(_cursor, "is_done");
          final int _cursorIndexOfIsArchived = CursorUtil.getColumnIndexOrThrow(_cursor, "is_archived");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "created_at");
          final int _cursorIndexOfCompletedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "completed_at");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfReminderAt = CursorUtil.getColumnIndexOrThrow(_cursor, "reminder_at");
          final int _cursorIndexOfIsPinned = CursorUtil.getColumnIndexOrThrow(_cursor, "is_pinned");
          final int _cursorIndexOfRecurrence = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence");
          final int _cursorIndexOfEstimatedMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "estimated_minutes");
          final int _cursorIndexOfSpentMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "spent_minutes");
          final int _cursorIndexOfColorHex = CursorUtil.getColumnIndexOrThrow(_cursor, "color_hex");
          final int _cursorIndexOfSubtasksRaw = CursorUtil.getColumnIndexOrThrow(_cursor, "subtasks_raw");
          final int _cursorIndexOfAttachmentUri = CursorUtil.getColumnIndexOrThrow(_cursor, "attachment_uri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updated_at");
          final int _cursorIndexOfRecurrenceType = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_type");
          final int _cursorIndexOfRecurrenceInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_interval");
          final int _cursorIndexOfRecurrenceDaysOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "recurrence_days_of_week");
          final int _cursorIndexOfAlarmLeadMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_lead_mins");
          final int _cursorIndexOfAlarmRepeatIntervalMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_repeat_interval_mins");
          final int _cursorIndexOfAlarmSnoozeMins = CursorUtil.getColumnIndexOrThrow(_cursor, "alarm_snooze_mins");
          final int _cursorIndexOfLocationName = CursorUtil.getColumnIndexOrThrow(_cursor, "location_name");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Flow<List<String>> getAllCategories() {
    final String _sql = "SELECT DISTINCT category FROM tasks WHERE category IS NOT NULL AND category != '' AND is_archived = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            _item = _cursor.getString(0);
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
  public Flow<List<TaskEntity>> getAllActiveTasks() {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_archived = 0 ORDER BY is_done ASC, is_pinned DESC, priority DESC, position ASC, created_at DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tasks"}, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
  public Object getAllActiveTasksDirect(final Continuation<? super List<TaskEntity>> $completion) {
    final String _sql = "SELECT `tasks`.`id` AS `id`, `tasks`.`title` AS `title`, `tasks`.`note` AS `note`, `tasks`.`priority` AS `priority`, `tasks`.`due_at` AS `due_at`, `tasks`.`position` AS `position`, `tasks`.`is_done` AS `is_done`, `tasks`.`is_archived` AS `is_archived`, `tasks`.`created_at` AS `created_at`, `tasks`.`completed_at` AS `completed_at`, `tasks`.`category` AS `category`, `tasks`.`reminder_at` AS `reminder_at`, `tasks`.`is_pinned` AS `is_pinned`, `tasks`.`recurrence` AS `recurrence`, `tasks`.`estimated_minutes` AS `estimated_minutes`, `tasks`.`spent_minutes` AS `spent_minutes`, `tasks`.`color_hex` AS `color_hex`, `tasks`.`subtasks_raw` AS `subtasks_raw`, `tasks`.`attachment_uri` AS `attachment_uri`, `tasks`.`updated_at` AS `updated_at`, `tasks`.`recurrence_type` AS `recurrence_type`, `tasks`.`recurrence_interval` AS `recurrence_interval`, `tasks`.`recurrence_days_of_week` AS `recurrence_days_of_week`, `tasks`.`alarm_lead_mins` AS `alarm_lead_mins`, `tasks`.`alarm_repeat_interval_mins` AS `alarm_repeat_interval_mins`, `tasks`.`alarm_snooze_mins` AS `alarm_snooze_mins`, `tasks`.`location_name` AS `location_name`, `tasks`.`latitude` AS `latitude`, `tasks`.`longitude` AS `longitude` FROM tasks WHERE is_archived = 0 AND is_done = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TaskEntity>>() {
      @Override
      @NonNull
      public List<TaskEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfTitle = 1;
          final int _cursorIndexOfNote = 2;
          final int _cursorIndexOfPriority = 3;
          final int _cursorIndexOfDueAt = 4;
          final int _cursorIndexOfPosition = 5;
          final int _cursorIndexOfIsDone = 6;
          final int _cursorIndexOfIsArchived = 7;
          final int _cursorIndexOfCreatedAt = 8;
          final int _cursorIndexOfCompletedAt = 9;
          final int _cursorIndexOfCategory = 10;
          final int _cursorIndexOfReminderAt = 11;
          final int _cursorIndexOfIsPinned = 12;
          final int _cursorIndexOfRecurrence = 13;
          final int _cursorIndexOfEstimatedMinutes = 14;
          final int _cursorIndexOfSpentMinutes = 15;
          final int _cursorIndexOfColorHex = 16;
          final int _cursorIndexOfSubtasksRaw = 17;
          final int _cursorIndexOfAttachmentUri = 18;
          final int _cursorIndexOfUpdatedAt = 19;
          final int _cursorIndexOfRecurrenceType = 20;
          final int _cursorIndexOfRecurrenceInterval = 21;
          final int _cursorIndexOfRecurrenceDaysOfWeek = 22;
          final int _cursorIndexOfAlarmLeadMins = 23;
          final int _cursorIndexOfAlarmRepeatIntervalMins = 24;
          final int _cursorIndexOfAlarmSnoozeMins = 25;
          final int _cursorIndexOfLocationName = 26;
          final int _cursorIndexOfLatitude = 27;
          final int _cursorIndexOfLongitude = 28;
          final List<TaskEntity> _result = new ArrayList<TaskEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TaskEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpNote;
            if (_cursor.isNull(_cursorIndexOfNote)) {
              _tmpNote = null;
            } else {
              _tmpNote = _cursor.getString(_cursorIndexOfNote);
            }
            final int _tmpPriority;
            _tmpPriority = _cursor.getInt(_cursorIndexOfPriority);
            final Long _tmpDueAt;
            if (_cursor.isNull(_cursorIndexOfDueAt)) {
              _tmpDueAt = null;
            } else {
              _tmpDueAt = _cursor.getLong(_cursorIndexOfDueAt);
            }
            final int _tmpPosition;
            _tmpPosition = _cursor.getInt(_cursorIndexOfPosition);
            final boolean _tmpIsDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDone);
            _tmpIsDone = _tmp != 0;
            final boolean _tmpIsArchived;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsArchived);
            _tmpIsArchived = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final Long _tmpCompletedAt;
            if (_cursor.isNull(_cursorIndexOfCompletedAt)) {
              _tmpCompletedAt = null;
            } else {
              _tmpCompletedAt = _cursor.getLong(_cursorIndexOfCompletedAt);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final Long _tmpReminderAt;
            if (_cursor.isNull(_cursorIndexOfReminderAt)) {
              _tmpReminderAt = null;
            } else {
              _tmpReminderAt = _cursor.getLong(_cursorIndexOfReminderAt);
            }
            final boolean _tmpIsPinned;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsPinned);
            _tmpIsPinned = _tmp_2 != 0;
            final String _tmpRecurrence;
            if (_cursor.isNull(_cursorIndexOfRecurrence)) {
              _tmpRecurrence = null;
            } else {
              _tmpRecurrence = _cursor.getString(_cursorIndexOfRecurrence);
            }
            final int _tmpEstimatedMinutes;
            _tmpEstimatedMinutes = _cursor.getInt(_cursorIndexOfEstimatedMinutes);
            final int _tmpSpentMinutes;
            _tmpSpentMinutes = _cursor.getInt(_cursorIndexOfSpentMinutes);
            final String _tmpColorHex;
            if (_cursor.isNull(_cursorIndexOfColorHex)) {
              _tmpColorHex = null;
            } else {
              _tmpColorHex = _cursor.getString(_cursorIndexOfColorHex);
            }
            final String _tmpSubtasksRaw;
            if (_cursor.isNull(_cursorIndexOfSubtasksRaw)) {
              _tmpSubtasksRaw = null;
            } else {
              _tmpSubtasksRaw = _cursor.getString(_cursorIndexOfSubtasksRaw);
            }
            final String _tmpAttachmentUri;
            if (_cursor.isNull(_cursorIndexOfAttachmentUri)) {
              _tmpAttachmentUri = null;
            } else {
              _tmpAttachmentUri = _cursor.getString(_cursorIndexOfAttachmentUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            final String _tmpRecurrenceType;
            _tmpRecurrenceType = _cursor.getString(_cursorIndexOfRecurrenceType);
            final int _tmpRecurrenceInterval;
            _tmpRecurrenceInterval = _cursor.getInt(_cursorIndexOfRecurrenceInterval);
            final String _tmpRecurrenceDaysOfWeek;
            if (_cursor.isNull(_cursorIndexOfRecurrenceDaysOfWeek)) {
              _tmpRecurrenceDaysOfWeek = null;
            } else {
              _tmpRecurrenceDaysOfWeek = _cursor.getString(_cursorIndexOfRecurrenceDaysOfWeek);
            }
            final int _tmpAlarmLeadMins;
            _tmpAlarmLeadMins = _cursor.getInt(_cursorIndexOfAlarmLeadMins);
            final int _tmpAlarmRepeatIntervalMins;
            _tmpAlarmRepeatIntervalMins = _cursor.getInt(_cursorIndexOfAlarmRepeatIntervalMins);
            final int _tmpAlarmSnoozeMins;
            _tmpAlarmSnoozeMins = _cursor.getInt(_cursorIndexOfAlarmSnoozeMins);
            final String _tmpLocationName;
            if (_cursor.isNull(_cursorIndexOfLocationName)) {
              _tmpLocationName = null;
            } else {
              _tmpLocationName = _cursor.getString(_cursorIndexOfLocationName);
            }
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
            _item = new TaskEntity(_tmpId,_tmpTitle,_tmpNote,_tmpPriority,_tmpDueAt,_tmpPosition,_tmpIsDone,_tmpIsArchived,_tmpCreatedAt,_tmpCompletedAt,_tmpCategory,_tmpReminderAt,_tmpIsPinned,_tmpRecurrence,_tmpEstimatedMinutes,_tmpSpentMinutes,_tmpColorHex,_tmpSubtasksRaw,_tmpAttachmentUri,_tmpUpdatedAt,_tmpRecurrenceType,_tmpRecurrenceInterval,_tmpRecurrenceDaysOfWeek,_tmpAlarmLeadMins,_tmpAlarmRepeatIntervalMins,_tmpAlarmSnoozeMins,_tmpLocationName,_tmpLatitude,_tmpLongitude);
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
