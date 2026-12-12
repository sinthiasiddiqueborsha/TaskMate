package com.smarttask.app.data.repository

import com.smarttask.app.data.local.CategoryEntity
import com.smarttask.app.data.local.SubtaskEntity
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.data.local.TaskReminderEntity
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getTodoTasks(): Flow<List<TaskEntity>>
    fun getCompletedTasks(): Flow<List<TaskEntity>>
    fun getArchivedTasks(): Flow<List<TaskEntity>>
    fun getNextPendingTask(): Flow<TaskEntity?>
    fun searchTasks(query: String): Flow<List<TaskEntity>>
    fun getTasksByPriority(priority: Int): Flow<List<TaskEntity>>
    fun getTasksByCategory(category: String): Flow<List<TaskEntity>>
    fun getAllCategories(): Flow<List<String>>
    fun getOverdueTasks(currentTimeMillis: Long): Flow<List<TaskEntity>>
    fun getAllActiveTasks(): Flow<List<TaskEntity>>
    fun getTaskById(id: Int): Flow<TaskEntity?>

    suspend fun getTaskByIdDirect(id: Int): TaskEntity?
    suspend fun insertTask(task: TaskEntity): Long
    suspend fun updateTask(task: TaskEntity)
    suspend fun deleteTask(task: TaskEntity)
    suspend fun deleteTaskById(id: Int)
    suspend fun setTaskDone(id: Int, isDone: Boolean)
    suspend fun setTaskArchived(id: Int, isArchived: Boolean)
    suspend fun deleteCompletedTasks()
    suspend fun deleteArchivedTasks()
    suspend fun deleteAllTasks()

    // Subtasks
    fun getSubtasksForTask(taskId: Int): Flow<List<SubtaskEntity>>
    suspend fun getSubtasksForTaskDirect(taskId: Int): List<SubtaskEntity>
    suspend fun insertSubtask(subtask: SubtaskEntity): Long
    suspend fun updateSubtask(subtask: SubtaskEntity)
    suspend fun deleteSubtask(subtask: SubtaskEntity)
    suspend fun toggleSubtaskCompleted(subtask: SubtaskEntity)

    // Custom Categories
    fun getAllCustomCategories(): Flow<List<CategoryEntity>>
    suspend fun getAllCustomCategoriesDirect(): List<CategoryEntity>
    suspend fun insertCategory(category: CategoryEntity): Long
    suspend fun updateCategory(category: CategoryEntity)
    suspend fun deleteCategory(category: CategoryEntity)

    // Multiple Reminders
    fun getRemindersForTask(taskId: Int): Flow<List<TaskReminderEntity>>
    suspend fun getRemindersForTaskDirect(taskId: Int): List<TaskReminderEntity>
    suspend fun insertReminder(reminder: TaskReminderEntity): Long
    suspend fun deleteReminder(reminder: TaskReminderEntity)
}
