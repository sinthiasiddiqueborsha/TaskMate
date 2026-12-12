package com.smarttask.app.util

import android.content.Context
import android.net.Uri
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.CategoryEntity
import com.smarttask.app.data.local.TaskEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter

object BackupRestoreHelper {

    suspend fun exportDataToJson(context: Context, uri: Uri): Boolean = withContext(Dispatchers.IO) {
        try {
            val app = context.applicationContext as SmartTaskApplication
            val tasks = app.database.taskDao().getAllActiveTasksDirect()
            val categories = app.database.categoryDao().getAllCategoriesDirect()

            val rootJson = JSONObject().apply {
                put("version", 1)
                put("exportedAt", System.currentTimeMillis())

                val tasksArray = JSONArray()
                tasks.forEach { task ->
                    val taskObj = JSONObject().apply {
                        put("id", task.id)
                        put("title", task.title)
                        put("note", task.note)
                        put("priority", task.priority)
                        put("dueAt", task.dueAt)
                        put("category", task.category)
                        put("isDone", task.isDone)
                        put("isArchived", task.isArchived)
                        put("recurrenceType", task.recurrenceType)
                    }
                    tasksArray.put(taskObj)
                }
                put("tasks", tasksArray)

                val categoriesArray = JSONArray()
                categories.forEach { cat ->
                    val catObj = JSONObject().apply {
                        put("id", cat.id)
                        put("name", cat.name)
                        put("colorHex", cat.colorHex)
                        put("isDefault", cat.isDefault)
                    }
                    categoriesArray.put(catObj)
                }
                put("categories", categoriesArray)
            }

            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
                OutputStreamWriter(outputStream).use { writer ->
                    writer.write(rootJson.toString(2))
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun importDataFromJson(context: Context, uri: Uri): Boolean = withContext(Dispatchers.IO) {
        try {
            val app = context.applicationContext as SmartTaskApplication
            val jsonString = StringBuilder()

            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                BufferedReader(InputStreamReader(inputStream)).use { reader ->
                    var line: String? = reader.readLine()
                    while (line != null) {
                        jsonString.append(line)
                        line = reader.readLine()
                    }
                }
            }

            val rootJson = JSONObject(jsonString.toString())

            if (rootJson.has("tasks")) {
                val tasksArray = rootJson.getJSONArray("tasks")
                for (i in 0 until tasksArray.length()) {
                    val obj = tasksArray.getJSONObject(i)
                    val task = TaskEntity(
                        title = obj.getString("title"),
                        note = if (obj.has("note") && !obj.isNull("note")) obj.getString("note") else null,
                        priority = obj.optInt("priority", TaskEntity.PRIORITY_MEDIUM),
                        dueAt = if (obj.has("dueAt") && !obj.isNull("dueAt")) obj.getLong("dueAt") else null,
                        category = if (obj.has("category") && !obj.isNull("category")) obj.getString("category") else null,
                        isDone = obj.optBoolean("isDone", false),
                        isArchived = obj.optBoolean("isArchived", false),
                        recurrenceType = obj.optString("recurrenceType", TaskEntity.RECURRENCE_NONE)
                    )
                    app.repository.insertTask(task)
                }
            }

            if (rootJson.has("categories")) {
                val catArray = rootJson.getJSONArray("categories")
                for (i in 0 until catArray.length()) {
                    val obj = catArray.getJSONObject(i)
                    val category = CategoryEntity(
                        name = obj.getString("name"),
                        colorHex = obj.optString("colorHex", "#4F46E5"),
                        isDefault = obj.optBoolean("isDefault", false)
                    )
                    app.repository.insertCategory(category)
                }
            }

            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
