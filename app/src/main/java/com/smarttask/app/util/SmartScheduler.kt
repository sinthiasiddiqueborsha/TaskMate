package com.smarttask.app.util

import com.smarttask.app.data.local.TaskEntity
import java.util.Calendar

object SmartScheduler {

    data class ScheduledSlotProposal(
        val taskId: Int,
        val taskTitle: String,
        val proposedTimeMillis: Long,
        val slotLabel: String
    )

    fun suggestOptimalTimeForNewTask(existingTasks: List<TaskEntity> = emptyList()): Long {
        val calendar = Calendar.getInstance()

        // If after 5 PM, suggest tomorrow 9 AM
        if (calendar.get(Calendar.HOUR_OF_DAY) >= 17) {
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            calendar.set(Calendar.HOUR_OF_DAY, 9)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            return calendar.timeInMillis
        }

        // Suggest next available 2-hour window today
        calendar.add(Calendar.HOUR_OF_DAY, 2)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        return calendar.timeInMillis
    }

    fun generateSmartDayPlan(pendingTasks: List<TaskEntity>): List<ScheduledSlotProposal> {
        val proposals = mutableListOf<ScheduledSlotProposal>()
        val calendar = Calendar.getInstance()

        if (calendar.get(Calendar.HOUR_OF_DAY) >= 17) {
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            calendar.set(Calendar.HOUR_OF_DAY, 9)
        } else {
            calendar.add(Calendar.HOUR_OF_DAY, 1)
        }
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)

        val urgentTasks = pendingTasks.filter {
            !it.isDone && !it.isArchived && (it.priority == TaskEntity.PRIORITY_HIGH || (it.dueAt != null && it.dueAt < System.currentTimeMillis()))
        }.take(4)

        urgentTasks.forEach { task ->
            val slotTime = calendar.timeInMillis
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val dayLabel = if (calendar.get(Calendar.DAY_OF_YEAR) == Calendar.getInstance().get(Calendar.DAY_OF_YEAR)) "Today" else "Tomorrow"
            val formatStr = String.format("%s at %02d:00", dayLabel, hour)

            proposals.add(
                ScheduledSlotProposal(
                    taskId = task.id,
                    taskTitle = task.title,
                    proposedTimeMillis = slotTime,
                    slotLabel = formatStr
                )
            )

            calendar.add(Calendar.HOUR_OF_DAY, 2)
        }

        return proposals
    }
}
