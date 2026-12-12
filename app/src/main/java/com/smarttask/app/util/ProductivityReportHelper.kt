package com.smarttask.app.util

import android.content.Context
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import com.smarttask.app.SmartTaskApplication
import com.smarttask.app.data.local.TaskEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.OutputStreamWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object ProductivityReportHelper {

    suspend fun generatePdfReport(context: Context, uri: Uri): Boolean = withContext(Dispatchers.IO) {
        try {
            val app = context.applicationContext as SmartTaskApplication
            val tasks = app.database.taskDao().getAllActiveTasksDirect()
            val totalTasks = tasks.size
            val completedTasks = tasks.count { it.isDone }
            val pendingTasks = totalTasks - completedTasks
            val completionRate = if (totalTasks > 0) (completedTasks * 100) / totalTasks else 0
            val focusMins = StreakManager.getTotalFocusMinutes(context)
            val streakDays = StreakManager.getCurrentStreak(context)

            val pdfDocument = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
            val page = pdfDocument.startPage(pageInfo)
            val canvas = page.canvas

            val paint = Paint()
            val dateFormat = SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault())

            // 1. Primary Color Header Banner (#4F46E5)
            paint.color = Color.parseColor("#4F46E5")
            canvas.drawRect(0f, 0f, 595f, 100f, paint)

            // Header Title
            paint.color = Color.WHITE
            paint.textSize = 22f
            paint.isFakeBoldText = true
            canvas.drawText("SmartTask Executive Report", 24f, 45f, paint)

            paint.textSize = 12f
            paint.isFakeBoldText = false
            canvas.drawText("Generated: ${dateFormat.format(Date())}", 24f, 75f, paint)

            // 2. Summary KPI Box
            paint.color = Color.parseColor("#EEF2FF")
            canvas.drawRoundRect(24f, 120f, 571f, 210f, 16f, 16f, paint)

            paint.color = Color.parseColor("#312E81")
            paint.textSize = 14f
            paint.isFakeBoldText = true
            canvas.drawText("PRODUCTIVITY SUMMARY", 40f, 145f, paint)

            paint.color = Color.parseColor("#172033")
            paint.textSize = 12f
            paint.isFakeBoldText = false
            canvas.drawText("Total Tasks: $totalTasks   |   Completed: $completedTasks   |   Pending: $pendingTasks", 40f, 170f, paint)
            canvas.drawText("Completion Rate: $completionRate%   |   Focus Time: ${focusMins}m   |   Streak: $streakDays Days 🔥", 40f, 190f, paint)

            // 3. Task List Table Header
            paint.color = Color.parseColor("#172033")
            paint.textSize = 14f
            paint.isFakeBoldText = true
            canvas.drawText("TASK BREAKDOWN & STATUS", 24f, 240f, paint)

            paint.color = Color.parseColor("#E2E8F0")
            canvas.drawRect(24f, 250f, 571f, 275f, paint)

            paint.color = Color.parseColor("#475569")
            paint.textSize = 11f
            paint.isFakeBoldText = true
            canvas.drawText("TITLE", 30f, 267f, paint)
            canvas.drawText("CATEGORY", 280f, 267f, paint)
            canvas.drawText("PRIORITY", 390f, 267f, paint)
            canvas.drawText("STATUS", 480f, 267f, paint)

            // 4. Task Rows
            var yPos = 300f
            paint.isFakeBoldText = false
            paint.color = Color.parseColor("#1E293B")

            val displayList = tasks.take(18)
            displayList.forEach { task ->
                val truncatedTitle = if (task.title.length > 32) task.title.substring(0, 29) + "..." else task.title
                val category = task.category ?: "General"
                val priority = when (task.priority) {
                    TaskEntity.PRIORITY_HIGH -> "High"
                    TaskEntity.PRIORITY_LOW -> "Low"
                    else -> "Medium"
                }
                val status = if (task.isDone) "Done" else "Pending"

                canvas.drawText(truncatedTitle, 30f, yPos, paint)
                canvas.drawText(category, 280f, yPos, paint)
                canvas.drawText(priority, 390f, yPos, paint)
                canvas.drawText(status, 480f, yPos, paint)

                yPos += 24f
            }

            // Footer
            paint.color = Color.parseColor("#94A3B8")
            paint.textSize = 10f
            canvas.drawText("SmartTask Executive Productivity Suite — Confidential Report", 24f, 810f, paint)

            pdfDocument.finishPage(page)

            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
                pdfDocument.writeTo(outputStream)
            }
            pdfDocument.close()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun generateCsvReport(context: Context, uri: Uri): Boolean = withContext(Dispatchers.IO) {
        try {
            val app = context.applicationContext as SmartTaskApplication
            val tasks = app.database.taskDao().getAllActiveTasksDirect()
            val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())

            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
                OutputStreamWriter(outputStream).use { writer ->
                    writer.write("ID,Title,Category,Priority,Status,Due Date,Completed Date,Created Date\n")
                    tasks.forEach { task ->
                        val category = task.category ?: "General"
                        val priority = when (task.priority) {
                            TaskEntity.PRIORITY_HIGH -> "High"
                            TaskEntity.PRIORITY_LOW -> "Low"
                            else -> "Medium"
                        }
                        val status = if (task.isDone) "Completed" else "Pending"
                        val dueStr = if (task.dueAt != null) dateFormat.format(Date(task.dueAt)) else "None"
                        val completedStr = if (task.completedAt != null) dateFormat.format(Date(task.completedAt)) else "N/A"
                        val createdStr = dateFormat.format(Date(task.createdAt))

                        val safeTitle = "\"${task.title.replace("\"", "\"\"")}\""
                        writer.write("${task.id},$safeTitle,$category,$priority,$status,$dueStr,$completedStr,$createdStr\n")
                    }
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
