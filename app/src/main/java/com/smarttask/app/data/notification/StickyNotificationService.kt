package com.smarttask.app.data.notification

import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.content.ContextCompat
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class StickyNotificationService : Service() {

    private val serviceJob = Job()
    private val serviceScope = CoroutineScope(Dispatchers.Main + serviceJob)
    private var countdownJob: Job? = null
    private var currentTask: TaskEntity? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createNotificationChannels(this)

        val initialNotification = NotificationHelper.buildStickyNotification(this, null)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                startForeground(
                    NotificationHelper.NOTIFICATION_ID_STICKY,
                    initialNotification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
                )
            } else {
                startForeground(NotificationHelper.NOTIFICATION_ID_STICKY, initialNotification)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        observeNextPendingTask()
    }

    private fun observeNextPendingTask() {
        val app = applicationContext as SmartTaskApplication
        serviceScope.launch {
            app.repository.getNextPendingTask().collectLatest { task ->
                currentTask = task
                updateForegroundNotification(task)
                restartCountdownTicker()
            }
        }
    }

    private fun restartCountdownTicker() {
        countdownJob?.cancel()
        val task = currentTask ?: return
        if (task.dueAt == null || task.isDone) return

        countdownJob = serviceScope.launch {
            while (isActive) {
                delay(60_000L) // 1-minute real-time countdown interval
                val activeTask = currentTask ?: break
                if (activeTask.dueAt == null || activeTask.isDone) break
                updateForegroundNotification(activeTask)
            }
        }
    }

    private fun updateForegroundNotification(task: TaskEntity?) {
        val notification = NotificationHelper.buildStickyNotification(this, task)
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                startForeground(
                    NotificationHelper.NOTIFICATION_ID_STICKY,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE
                )
            } else {
                startForeground(NotificationHelper.NOTIFICATION_ID_STICKY, notification)
            }
        } catch (e: Exception) {
            notificationManager.notify(NotificationHelper.NOTIFICATION_ID_STICKY, notification)
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val app = applicationContext as SmartTaskApplication
        serviceScope.launch {
            val task = app.database.taskDao().getNextPendingTaskDirect()
            currentTask = task
            updateForegroundNotification(task)
            restartCountdownTicker()
        }
        return START_STICKY
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        startService(applicationContext)
    }

    override fun onDestroy() {
        super.onDestroy()
        countdownJob?.cancel()
        serviceJob.cancel()
    }

    companion object {
        fun startService(context: Context) {
            try {
                val intent = Intent(context, StickyNotificationService::class.java)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    ContextCompat.startForegroundService(context, intent)
                } else {
                    context.startService(intent)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fun stopService(context: Context) {
            val intent = Intent(context, StickyNotificationService::class.java)
            context.stopService(intent)
        }
    }
}
