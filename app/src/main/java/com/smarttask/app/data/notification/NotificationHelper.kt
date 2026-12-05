package com.smarttask.app.data.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.smarttask.app.R
import com.smarttask.app.data.local.TaskEntity
import com.smarttask.app.ui.main.MainActivity
import com.smarttask.app.ui.task.TaskDetailsActivity

object NotificationHelper {

    const val CHANNEL_ID_REMINDER = "smarttask_reminder_channel"
    const val CHANNEL_ID_STICKY = "smarttask_sticky_channel"
    const val NOTIFICATION_ID_STICKY = 1001

    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

            val reminderChannel = NotificationChannel(
                CHANNEL_ID_REMINDER,
                "Task Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for task deadlines and reminders"
            }

            val stickyChannel = NotificationChannel(
                CHANNEL_ID_STICKY,
                "Active Task Sticky",
                NotificationManager.IMPORTANCE_LOW
            ).apply {
                description = "Persistent notification for the next pending task"
            }

            notificationManager.createNotificationChannel(reminderChannel)
            notificationManager.createNotificationChannel(stickyChannel)
        }
    }

    fun showTaskReminder(context: Context, task: TaskEntity) {
        val intent = Intent(context, TaskDetailsActivity::class.java).apply {
            putExtra("TASK_ID", task.id)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            task.id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID_REMINDER)
            .setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Task Reminder: ${task.title}")
            .setContentText(task.note ?: "Your task is due soon.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(task.id + 2000, notification)
    }

    fun updateStickyNotification(context: Context, task: TaskEntity?) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (task == null) {
            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }
            val openPendingIntent = PendingIntent.getActivity(
                context,
                0,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val notification = NotificationCompat.Builder(context, CHANNEL_ID_STICKY)
                .setSmallIcon(android.R.drawable.ic_menu_today)
                .setContentTitle("SmartTask")
                .setContentText("All Tasks Completed! 🎉 Tap to add new tasks.")
                .setOngoing(true)
                .setContentIntent(openPendingIntent)
                .build()

            notificationManager.notify(NOTIFICATION_ID_STICKY, notification)
            return
        }

        val openIntent = Intent(context, TaskDetailsActivity::class.java).apply {
            putExtra("TASK_ID", task.id)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val openPendingIntent = PendingIntent.getActivity(
            context,
            task.id,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val doneIntent = Intent(context, StickyActionReceiver::class.java).apply {
            action = StickyActionReceiver.ACTION_COMPLETE_TASK
            putExtra("TASK_ID", task.id)
        }
        val donePendingIntent = PendingIntent.getBroadcast(
            context,
            task.id,
            doneIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val priorityLabel = when (task.priority) {
            TaskEntity.PRIORITY_HIGH -> "🔴 High Priority"
            TaskEntity.PRIORITY_LOW -> "🟢 Low Priority"
            else -> "🟡 Medium Priority"
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID_STICKY)
            .setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Next Task: ${task.title}")
            .setContentText("$priorityLabel • ${task.category ?: "General"}")
            .setStyle(NotificationCompat.BigTextStyle().bigText("Task: ${task.title}\n${task.note ?: ""}\nPriority: $priorityLabel"))
            .setOngoing(true)
            .setContentIntent(openPendingIntent)
            .addAction(android.R.drawable.ic_menu_send, "Done", donePendingIntent)
            .addAction(android.R.drawable.ic_menu_view, "Open", openPendingIntent)
            .build()

        notificationManager.notify(NOTIFICATION_ID_STICKY, notification)
    }
}
