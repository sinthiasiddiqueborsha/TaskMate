package com.smarttask.app.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<TaskEntity>)

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Int)

    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskById(id: Int): Flow<TaskEntity?>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskByIdDirect(id: Int): TaskEntity?

    // 1. Todo tasks (Pending, not archived)
    @Query("SELECT * FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, position ASC, created_at DESC")
    fun getTodoTasks(): Flow<List<TaskEntity>>

    // 2. Completed tasks (Done, not archived)
    @Query("SELECT * FROM tasks WHERE is_done = 1 AND is_archived = 0 ORDER BY completed_at DESC, position ASC")
    fun getCompletedTasks(): Flow<List<TaskEntity>>

    // 3. Archived tasks
    @Query("SELECT * FROM tasks WHERE is_archived = 1 ORDER BY updated_at DESC")
    fun getArchivedTasks(): Flow<List<TaskEntity>>

    // 4. Next pending task (Highest priority, urgent due date, pending)
    @Query("SELECT * FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, CASE WHEN due_at IS NULL THEN 1 ELSE 0 END, due_at ASC, position ASC LIMIT 1")
    fun getNextPendingTask(): Flow<TaskEntity?>

    @Query("SELECT * FROM tasks WHERE is_done = 0 AND is_archived = 0 ORDER BY is_pinned DESC, priority DESC, CASE WHEN due_at IS NULL THEN 1 ELSE 0 END, due_at ASC, position ASC LIMIT 1")
    suspend fun getNextPendingTaskDirect(): TaskEntity?

    // 5. Search tasks (Title or Note match)
    @Query("SELECT * FROM tasks WHERE is_archived = 0 AND (title LIKE '%' || :query || '%' OR note LIKE '%' || :query || '%') ORDER BY is_done ASC, is_pinned DESC, priority DESC, created_at DESC")
    fun searchTasks(query: String): Flow<List<TaskEntity>>

    // 6. Priority filtering
    @Query("SELECT * FROM tasks WHERE priority = :priority AND is_archived = 0 ORDER BY is_done ASC, is_pinned DESC, position ASC, created_at DESC")
    fun getTasksByPriority(priority: Int): Flow<List<TaskEntity>>

    // 7. Overdue tasks
    @Query("SELECT * FROM tasks WHERE due_at IS NOT NULL AND due_at < :currentTimeMillis AND is_done = 0 AND is_archived = 0 ORDER BY due_at ASC")
    fun getOverdueTasks(currentTimeMillis: Long): Flow<List<TaskEntity>>

    // Category queries
    @Query("SELECT * FROM tasks WHERE category = :category AND is_archived = 0 ORDER BY is_done ASC, position ASC, created_at DESC")
    fun getTasksByCategory(category: String): Flow<List<TaskEntity>>

    @Query("SELECT DISTINCT category FROM tasks WHERE category IS NOT NULL AND category != '' AND is_archived = 0")
    fun getAllCategories(): Flow<List<String>>

    // Additional convenient batch queries
    @Query("SELECT * FROM tasks WHERE is_archived = 0 ORDER BY is_done ASC, is_pinned DESC, priority DESC, position ASC, created_at DESC")
    fun getAllActiveTasks(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE is_archived = 0 AND is_done = 0")
    suspend fun getAllActiveTasksDirect(): List<TaskEntity>

    @Query("UPDATE tasks SET is_done = :isDone, completed_at = :completedAt, updated_at = :updatedAt WHERE id = :id")
    suspend fun updateTaskStatus(id: Int, isDone: Boolean, completedAt: Long?, updatedAt: Long = System.currentTimeMillis())

    @Query("UPDATE tasks SET is_archived = :isArchived, updated_at = :updatedAt WHERE id = :id")
    suspend fun updateTaskArchiveStatus(id: Int, isArchived: Boolean, updatedAt: Long = System.currentTimeMillis())

    @Query("DELETE FROM tasks WHERE is_done = 1 AND is_archived = 0")
    suspend fun deleteCompletedTasks()

    @Query("DELETE FROM tasks WHERE is_archived = 1")
    suspend fun deleteArchivedTasks()

    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()
}
