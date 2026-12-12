package com.smarttask.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskReminderDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: TaskReminderEntity): Long

    @Update
    suspend fun updateReminder(reminder: TaskReminderEntity)

    @Delete
    suspend fun deleteReminder(reminder: TaskReminderEntity)

    @Query("SELECT * FROM task_reminders WHERE task_id = :taskId ORDER BY trigger_time_millis ASC")
    fun getRemindersForTask(taskId: Int): Flow<List<TaskReminderEntity>>

    @Query("SELECT * FROM task_reminders WHERE task_id = :taskId ORDER BY trigger_time_millis ASC")
    suspend fun getRemindersForTaskDirect(taskId: Int): List<TaskReminderEntity>

    @Query("UPDATE task_reminders SET is_fired = :isFired WHERE id = :id")
    suspend fun setReminderFired(id: Int, isFired: Boolean)
}
