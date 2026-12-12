package com.smarttask.app.data.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.util.StreakManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar

class StickyActionReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_COMPLETE_TASK = "com.smarttask.app.ACTION_COMPLETE_TASK"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_COMPLETE_TASK) {
            val taskId = intent.getIntExtra("TASK_ID", -1)
            if (taskId != -1) {
                val app = context.applicationContext as SmartTaskApplication
                CoroutineScope(Dispatchers.IO).launch {
                    val currentTask = app.repository.getTaskByIdDirect(taskId)
                    if (currentTask != null) {
                        app.repository.setTaskDone(taskId, true)
                        StreakManager.recordTaskCompletion(context)

                        // Handle Recurring Task engine
                        if (currentTask.recurrenceType != TaskEntity.RECURRENCE_NONE && currentTask.dueAt != null) {
                            val nextDueAt = calculateNextDueAt(currentTask.dueAt, currentTask.recurrenceType, currentTask.recurrenceInterval)
                            val nextTask = currentTask.copy(
                                id = 0,
                                dueAt = nextDueAt,
                                isDone = false,
                                completedAt = null,
                                createdAt = System.currentTimeMillis(),
                                updatedAt = System.currentTimeMillis()
                            )
                            app.repository.insertTask(nextTask)
                        }

                        // Ensure Foreground Service is active to reflect Room DB update
                        StickyNotificationService.startService(context)
                    }
                }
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
}
