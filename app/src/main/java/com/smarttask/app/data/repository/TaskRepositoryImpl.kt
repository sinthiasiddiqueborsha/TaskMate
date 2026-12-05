package com.smarttask.app.data.repository

import com.smarttask.app.data.local.TaskDao
import com.smarttask.app.data.local.TaskEntity
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class TaskRepositoryImpl(
    private val taskDao: TaskDao,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : TaskRepository {

    override fun getTodoTasks(): Flow<List<TaskEntity>> = taskDao.getTodoTasks()

    override fun getCompletedTasks(): Flow<List<TaskEntity>> = taskDao.getCompletedTasks()

    override fun getArchivedTasks(): Flow<List<TaskEntity>> = taskDao.getArchivedTasks()

    override fun getNextPendingTask(): Flow<TaskEntity?> = taskDao.getNextPendingTask()

    override fun searchTasks(query: String): Flow<List<TaskEntity>> = taskDao.searchTasks(query)

    override fun getTasksByPriority(priority: Int): Flow<List<TaskEntity>> = taskDao.getTasksByPriority(priority)

    override fun getTasksByCategory(category: String): Flow<List<TaskEntity>> = taskDao.getTasksByCategory(category)

    override fun getAllCategories(): Flow<List<String>> = taskDao.getAllCategories()

    override fun getOverdueTasks(currentTimeMillis: Long): Flow<List<TaskEntity>> = taskDao.getOverdueTasks(currentTimeMillis)

    override fun getAllActiveTasks(): Flow<List<TaskEntity>> = taskDao.getAllActiveTasks()

    override fun getTaskById(id: Int): Flow<TaskEntity?> = taskDao.getTaskById(id)

    override suspend fun getTaskByIdDirect(id: Int): TaskEntity? = withContext(ioDispatcher) {
        taskDao.getTaskByIdDirect(id)
    }

    override suspend fun insertTask(task: TaskEntity): Long = withContext(ioDispatcher) {
        taskDao.insertTask(task)
    }

    override suspend fun updateTask(task: TaskEntity) = withContext(ioDispatcher) {
        taskDao.updateTask(task)
    }

    override suspend fun deleteTask(task: TaskEntity) = withContext(ioDispatcher) {
        taskDao.deleteTask(task)
    }

    override suspend fun deleteTaskById(id: Int) = withContext(ioDispatcher) {
        taskDao.deleteTaskById(id)
    }

    override suspend fun setTaskDone(id: Int, isDone: Boolean) = withContext(ioDispatcher) {
        val completedAt = if (isDone) System.currentTimeMillis() else null
        taskDao.updateTaskStatus(id, isDone, completedAt)
    }

    override suspend fun setTaskArchived(id: Int, isArchived: Boolean) = withContext(ioDispatcher) {
        taskDao.updateTaskArchiveStatus(id, isArchived)
    }

    override suspend fun deleteCompletedTasks() = withContext(ioDispatcher) {
        taskDao.deleteCompletedTasks()
    }

    override suspend fun deleteArchivedTasks() = withContext(ioDispatcher) {
        taskDao.deleteArchivedTasks()
    }

    override suspend fun deleteAllTasks() = withContext(ioDispatcher) {
        taskDao.deleteAllTasks()
    }
}
