package com.smarttask.app.data.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.smarttask.app.SmartTaskApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("TASK_ID", -1)
        if (taskId != -1) {
            val app = context.applicationContext as SmartTaskApplication
            CoroutineScope(Dispatchers.IO).launch {
                val task = app.repository.getTaskByIdDirect(taskId)
                if (task != null && !task.isDone && !task.isArchived) {
                    NotificationHelper.showTaskReminder(context, task)
                }
            }
        }
    }
}
