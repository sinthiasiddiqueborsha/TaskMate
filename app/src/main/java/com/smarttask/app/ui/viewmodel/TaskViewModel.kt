package com.smarttask.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.smarttask.app.data.local.CategoryEntity
import com.smarttask.app.data.local.SubtaskEntity
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.data.local.TaskReminderEntity
import com.smarttask.app.data.repository.TaskRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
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

    val searchResults: StateFlow<List<TaskEntity>> = _searchQuery
        .debounce(300L)
        .flatMapLatest { query ->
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

    // Custom Categories
    val customCategories: StateFlow<List<CategoryEntity>> = repository.getAllCustomCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun insertCategory(name: String, colorHex: String = "#4F46E5") {
        if (name.isBlank()) return
        viewModelScope.launch {
            val newCategory = CategoryEntity(name = name.trim(), colorHex = colorHex)
            repository.insertCategory(newCategory)
        }
    }

    fun deleteCategory(category: CategoryEntity) {
        viewModelScope.launch {
            repository.deleteCategory(category)
        }
    }

    // Subtasks
    fun getSubtasksForTask(taskId: Int): Flow<List<SubtaskEntity>> {
        return repository.getSubtasksForTask(taskId)
    }

    fun insertSubtask(parentTaskId: Int, title: String, priority: Int = TaskEntity.PRIORITY_MEDIUM, dueDateTime: Long? = null) {
        if (title.isBlank()) return
        viewModelScope.launch {
            val subtask = SubtaskEntity(
                parentTaskId = parentTaskId,
                title = title.trim(),
                priority = priority,
                dueDateTime = dueDateTime
            )
            repository.insertSubtask(subtask)
        }
    }

    fun toggleSubtaskCompleted(subtask: SubtaskEntity) {
        viewModelScope.launch {
            repository.toggleSubtaskCompleted(subtask)
        }
    }

    fun deleteSubtask(subtask: SubtaskEntity) {
        viewModelScope.launch {
            repository.deleteSubtask(subtask)
        }
    }

    // Multiple Reminders
    fun getRemindersForTask(taskId: Int): Flow<List<TaskReminderEntity>> {
        return repository.getRemindersForTask(taskId)
    }

    fun insertReminder(taskId: Int, triggerTimeMillis: Long, label: String? = null) {
        viewModelScope.launch {
            val reminder = TaskReminderEntity(
                taskId = taskId,
                triggerTimeMillis = triggerTimeMillis,
                label = label
            )
            repository.insertReminder(reminder)
        }
    }

    fun deleteReminder(reminder: TaskReminderEntity) {
        viewModelScope.launch {
            repository.deleteReminder(reminder)
        }
    }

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
        estimatedMinutes: Int = 0,
        recurrenceType: String = TaskEntity.RECURRENCE_NONE,
        recurrenceInterval: Int = 1,
        alarmLeadMins: Int = 15,
        alarmRepeatIntervalMins: Int = 5,
        alarmSnoozeMins: Int = 15,
        locationName: String? = null,
        latitude: Double? = null,
        longitude: Double? = null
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
                recurrenceType = recurrenceType,
                recurrenceInterval = recurrenceInterval,
                alarmLeadMins = alarmLeadMins,
                alarmRepeatIntervalMins = alarmRepeatIntervalMins,
                alarmSnoozeMins = alarmSnoozeMins,
                locationName = locationName,
                latitude = latitude,
                longitude = longitude,
                createdAt = System.currentTimeMillis()
            )
            val taskId = repository.insertTask(newTask)

            if (dueAt != null) {
                val triggerTime = dueAt - (alarmLeadMins * 60 * 1000L)
                val finalTrigger = if (triggerTime > System.currentTimeMillis()) triggerTime else dueAt
                val reminder = TaskReminderEntity(
                    taskId = taskId.toInt(),
                    triggerTimeMillis = finalTrigger,
                    label = "Alarm ($alarmLeadMins mins before)"
                )
                repository.insertReminder(reminder)
            }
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
            val newDoneState = !task.isDone
            repository.setTaskDone(task.id, newDoneState)

            if (newDoneState && task.recurrenceType != TaskEntity.RECURRENCE_NONE && task.dueAt != null) {
                val nextDueAt = calculateNextDueAt(task.dueAt, task.recurrenceType, task.recurrenceInterval)
                val nextTask = task.copy(
                    id = 0,
                    dueAt = nextDueAt,
                    isDone = false,
                    completedAt = null,
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis()
                )
                repository.insertTask(nextTask)
            }
        }
    }

    private fun calculateNextDueAt(dueAt: Long, recurrenceType: String, interval: Int): Long {
        val calendar = Calendar.getInstance().apply { timeInMillis = dueAt }
        val safeInterval = if (interval < 1) 1 else interval
        when (recurrenceType) {
            TaskEntity.RECURRENCE_DAILY -> calendar.add(Calendar.DAY_OF_YEAR, safeInterval)
            TaskEntity.RECURRENCE_WEEKLY -> calendar.add(Calendar.WEEK_OF_YEAR, safeInterval)
            TaskEntity.RECURRENCE_MONTHLY -> calendar.add(Calendar.MONTH, safeInterval)
        }
        return calendar.timeInMillis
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
