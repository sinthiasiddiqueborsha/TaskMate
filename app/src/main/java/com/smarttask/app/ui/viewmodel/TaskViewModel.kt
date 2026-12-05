package com.smarttask.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.data.repository.TaskRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    val todoTasks: StateFlow<List<TaskEntity>> = repository.getTodoTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val completedTasks: StateFlow<List<TaskEntity>> = repository.getCompletedTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val archivedTasks: StateFlow<List<TaskEntity>> = repository.getArchivedTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val nextPendingTask: StateFlow<TaskEntity?> = repository.getNextPendingTask()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val overdueTasks: StateFlow<List<TaskEntity>> = repository.getOverdueTasks(System.currentTimeMillis())
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allActiveTasks: StateFlow<List<TaskEntity>> = repository.getAllActiveTasks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<TaskEntity>> = _searchQuery.flatMapLatest { query ->
        if (query.isBlank()) {
            repository.getTodoTasks()
        } else {
            repository.searchTasks(query)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedPriorityFilter = MutableStateFlow<Int?>(null)
    val selectedPriorityFilter: StateFlow<Int?> = _selectedPriorityFilter.asStateFlow()

    val filteredByPriorityTasks: StateFlow<List<TaskEntity>> = _selectedPriorityFilter.flatMapLatest { priority ->
        if (priority == null) {
            repository.getTodoTasks()
        } else {
            repository.getTasksByPriority(priority)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setPriorityFilter(priority: Int?) {
        _selectedPriorityFilter.value = priority
    }

    fun updateTaskPositions(tasks: List<TaskEntity>) {
        viewModelScope.launch {
            tasks.forEachIndexed { index, task ->
                repository.updateTask(task.copy(position = index, updatedAt = System.currentTimeMillis()))
            }
        }
    }

    fun insertTask(
        title: String,
        note: String? = null,
        priority: Int = TaskEntity.PRIORITY_MEDIUM,
        dueAt: Long? = null,
        category: String? = null,
        reminderAt: Long? = null,
        isPinned: Boolean = false,
        estimatedMinutes: Int = 0
    ) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val newTask = TaskEntity(
                title = title.trim(),
                note = note?.trim()?.ifEmpty { null },
                priority = priority,
                dueAt = dueAt,
                category = category,
                reminderAt = reminderAt,
                isPinned = isPinned,
                estimatedMinutes = estimatedMinutes,
                createdAt = System.currentTimeMillis()
            )
            repository.insertTask(newTask)
        }
    }

    fun updateTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.updateTask(task.copy(updatedAt = System.currentTimeMillis()))
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    fun toggleTaskDone(task: TaskEntity) {
        viewModelScope.launch {
            repository.setTaskDone(task.id, !task.isDone)
        }
    }

    fun toggleTaskArchived(task: TaskEntity) {
        viewModelScope.launch {
            repository.setTaskArchived(task.id, !task.isArchived)
        }
    }

    fun clearCompletedTasks() {
        viewModelScope.launch {
            repository.deleteCompletedTasks()
        }
    }

    fun clearArchivedTasks() {
        viewModelScope.launch {
            repository.deleteArchivedTasks()
        }
    }
}
