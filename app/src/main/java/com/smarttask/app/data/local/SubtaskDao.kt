package com.smarttask.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SubtaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubtask(subtask: SubtaskEntity): Long

    @Update
    suspend fun updateSubtask(subtask: SubtaskEntity)

    @Delete
    suspend fun deleteSubtask(subtask: SubtaskEntity)

    @Query("SELECT * FROM subtasks WHERE parent_task_id = :taskId ORDER BY position ASC, id ASC")
    fun getSubtasksForTask(taskId: Int): Flow<List<SubtaskEntity>>

    @Query("SELECT * FROM subtasks WHERE parent_task_id = :taskId ORDER BY position ASC, id ASC")
    suspend fun getSubtasksForTaskDirect(taskId: Int): List<SubtaskEntity>

    @Query("UPDATE subtasks SET is_completed = :isCompleted WHERE id = :id")
    suspend fun updateSubtaskStatus(id: Int, isCompleted: Boolean)
}
