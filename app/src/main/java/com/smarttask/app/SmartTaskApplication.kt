package com.smarttask.app

import android.app.Application
import com.smarttask.app.data.local.TaskDatabase
import com.smarttask.app.data.notification.NotificationHelper
import com.smarttask.app.data.notification.StickyNotificationService
import com.smarttask.app.data.repository.TaskRepository
import com.smarttask.app.data.repository.TaskRepositoryImpl

class SmartTaskApplication : Application() {

    val database: TaskDatabase by lazy { TaskDatabase.getInstance(this) }
    val repository: TaskRepository by lazy {
        TaskRepositoryImpl(database.taskDao(), database.subtaskDao(), database.categoryDao(), database.reminderDao())
    }

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createNotificationChannels(this)
        StickyNotificationService.startService(this)
    }
}
