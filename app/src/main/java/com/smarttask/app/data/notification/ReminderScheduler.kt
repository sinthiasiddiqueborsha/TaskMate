package com.smarttask.app.data.notification

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object ReminderScheduler {

    fun scheduleReminder(context: Context, task: TaskEntity) {
        if (task.dueAt == null || task.isDone || task.isArchived) return

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra("TASK_ID", task.id)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val triggerTime = task.dueAt - (15 * 60 * 1000)
        val finalTrigger = if (triggerTime > System.currentTimeMillis()) triggerTime else task.dueAt

        try {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                finalTrigger,
                pendingIntent
            )
        } catch (e: SecurityException) {
            alarmManager.set(
                AlarmManager.RTC_WAKEUP,
                finalTrigger,
                pendingIntent
            )
        }
    }

    fun cancelReminder(context: Context, task: TaskEntity) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, ReminderReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            task.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager.cancel(pendingIntent)
    }

    fun rescheduleAllReminders(context: Context) {
        val app = context.applicationContext as SmartTaskApplication
        CoroutineScope(Dispatchers.IO).launch {
            val tasks = app.database.taskDao().getAllActiveTasksDirect()
            tasks.forEach { task ->
                if (task.dueAt != null && !task.isDone && !task.isArchived) {
                    scheduleReminder(context, task)
                }
            }
        }
    }
}
