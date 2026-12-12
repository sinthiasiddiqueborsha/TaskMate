package com.smarttask.app.data.notification

import android.app.Notification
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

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

        val snoozeIntent = Intent(context, SnoozeActionReceiver::class.java).apply {
            action = SnoozeActionReceiver.ACTION_SNOOZE_TASK
            putExtra("TASK_ID", task.id)
            putExtra(SnoozeActionReceiver.EXTRA_SNOOZE_MINUTES, 15)
        }
        val snoozePendingIntent = PendingIntent.getBroadcast(
            context,
            task.id,
            snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID_REMINDER)
            .setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Task Reminder: ${task.title}")
            .setContentText(task.note ?: "Your task deadline is approaching.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .addAction(android.R.drawable.ic_popup_reminder, "Snooze 15m", snoozePendingIntent)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(task.id + 2000, notification)
    }

    fun buildStickyNotification(context: Context, task: TaskEntity?): Notification {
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

            val builder = NotificationCompat.Builder(context, CHANNEL_ID_STICKY)
                .setSmallIcon(android.R.drawable.ic_menu_today)
                .setContentTitle("SmartTask Productivity")
                .setContentText("All tasks completed! 🎉 Tap to add new tasks.")
                .setOngoing(true)
                .setAutoCancel(false)
                .setOnlyAlertOnce(true)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .setContentIntent(openPendingIntent)

            val notification = builder.build()
            notification.flags = notification.flags or Notification.FLAG_ONGOING_EVENT or Notification.FLAG_NO_CLEAR
            return notification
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

        val priorityBadge = when (task.priority) {
            TaskEntity.PRIORITY_HIGH -> "🔴 High Priority"
            TaskEntity.PRIORITY_LOW -> "🟢 Low Priority"
            else -> "🟡 Medium Priority"
        }

        val deadlineStatus = formatDeadlineStatus(task.dueAt)
        val categoryStr = task.category ?: "General"

        val builder = NotificationCompat.Builder(context, CHANNEL_ID_STICKY)
            .setSmallIcon(android.R.drawable.ic_menu_today)
            .setContentTitle("Next Task: ${task.title}")
            .setContentText("$priorityBadge • $deadlineStatus")
            .setSubText("Category: $categoryStr")
            .setStyle(
                NotificationCompat.BigTextStyle().bigText(
                    "📌 ${task.title}\nCategory: $categoryStr\nPriority: $priorityBadge\nDeadline: $deadlineStatus"
                )
            )
            .setOngoing(true)
            .setAutoCancel(false)
            .setOnlyAlertOnce(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setCategory(NotificationCompat.CATEGORY_SERVICE)
            .setContentIntent(openPendingIntent)
            .addAction(android.R.drawable.ic_menu_send, "DONE", donePendingIntent)
            .addAction(android.R.drawable.ic_menu_view, "Open", openPendingIntent)

        val notification = builder.build()
        notification.flags = notification.flags or Notification.FLAG_ONGOING_EVENT or Notification.FLAG_NO_CLEAR
        return notification
    }

    fun updateStickyNotification(context: Context, task: TaskEntity?) {
        val notification = buildStickyNotification(context, task)
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(NOTIFICATION_ID_STICKY, notification)
    }

    private fun formatDeadlineStatus(dueAt: Long?): String {
        if (dueAt == null) return "No Deadline"
        val now = System.currentTimeMillis()
        val diff = dueAt - now

        return when {
            diff < -60 * 1000L -> "⚠️ Overdue"
            diff in -60 * 1000L..0L -> "Due now"
            diff < 60 * 1000L -> "Due in < 1m"
            diff < 60 * 60 * 1000L -> "Due in ${diff / (60 * 1000L)}m"
            diff < 24 * 60 * 60 * 1000L -> {
                val hours = diff / (60 * 60 * 1000L)
                val mins = (diff % (60 * 60 * 1000L)) / (60 * 1000L)
                if (mins > 0) "Due in ${hours}h ${mins}m" else "Due in ${hours}h"
            }
            else -> {
                val format = SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault())
                "Due ${format.format(Date(dueAt))}"
            }
        }
    }
}
