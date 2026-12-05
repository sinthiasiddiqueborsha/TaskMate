package com.smarttask.app

import android.app.Application
import com.smarttask.app.data.local.TaskDatabase
import com.smarttask.app.data.notification.NotificationHelper
import com.smarttask.app.data.repository.TaskRepository
import com.smarttask.app.data.repository.TaskRepositoryImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SmartTaskApplication : Application() {

    val database: TaskDatabase by lazy { TaskDatabase.getInstance(this) }
    val repository: TaskRepository by lazy { TaskRepositoryImpl(database.taskDao()) }

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createNotificationChannels(this)

        applicationScope.launch {
            database.taskDao().getNextPendingTask().collectLatest { nextTask ->
                NotificationHelper.updateStickyNotification(this@SmartTaskApplication, nextTask)
            }
        }
    }
}
