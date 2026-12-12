package com.smarttask.app.data.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.smarttask.app.SmartTaskApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SnoozeActionReceiver : BroadcastReceiver() {

    companion object {
        const val ACTION_SNOOZE_TASK = "com.smarttask.app.ACTION_SNOOZE_TASK"
        const val EXTRA_SNOOZE_MINUTES = "EXTRA_SNOOZE_MINUTES"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_SNOOZE_TASK) {
            val taskId = intent.getIntExtra("TASK_ID", -1)
            val minutes = intent.getIntExtra(EXTRA_SNOOZE_MINUTES, 15)

            if (taskId != -1) {
                val app = context.applicationContext as SmartTaskApplication
                CoroutineScope(Dispatchers.IO).launch {
                    val task = app.repository.getTaskByIdDirect(taskId)
                    if (task != null) {
                        val snoozeUntil = System.currentTimeMillis() + (minutes * 60 * 1000L)
                        val updated = task.copy(dueAt = snoozeUntil, updatedAt = System.currentTimeMillis())
                        app.repository.updateTask(updated)
                        ReminderScheduler.scheduleReminder(context, updated)
                    }
                }
            }
        }
    }
}
