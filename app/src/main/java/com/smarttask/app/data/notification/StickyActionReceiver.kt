package com.smarttask.app.data.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.smarttask.app.SmartTaskApplication
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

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
                    app.repository.setTaskDone(taskId, true)
                    val nextTask = app.database.taskDao().getNextPendingTaskDirect()
                    NotificationHelper.updateStickyNotification(context, nextTask)
                }
            }
        }
    }
}
