package com.smarttask.app.util

import com.smarttask.app.data.local.TaskEntity

object SmartPriorityHelper {

    private val HIGH_KEYWORDS = listOf("urgent", "asap", "critical", "exam", "deadline", "emergency", "bill", "submit", "tax", "due")
    private val MEDIUM_KEYWORDS = listOf("important", "meeting", "review", "project", "today", "call", "assignment")

    data class PriorityRecommendation(
        val priority: Int,
        val label: String,
        val reason: String
    )

    fun calculateSuggestedPriority(
        title: String,
        note: String?,
        dueAt: Long?,
        subtaskCount: Int = 0
    ): PriorityRecommendation? {
        val combinedText = "${title.lowercase()} ${note?.lowercase() ?: ""}"

        val hasHighKeyword = HIGH_KEYWORDS.any { combinedText.contains(it) }
        val hasMediumKeyword = MEDIUM_KEYWORDS.any { combinedText.contains(it) }

        val now = System.currentTimeMillis()
        val isDueWithin24h = dueAt != null && (dueAt - now) in 0..(24 * 60 * 60 * 1000L)
        val isDueWithin3Days = dueAt != null && (dueAt - now) in 0..(3 * 24 * 60 * 60 * 1000L)

        return when {
            hasHighKeyword -> PriorityRecommendation(
                TaskEntity.PRIORITY_HIGH,
                "High Priority",
                "Urgent keyword detected"
            )
            isDueWithin24h -> PriorityRecommendation(
                TaskEntity.PRIORITY_HIGH,
                "High Priority",
                "Due within 24 hours"
            )
            subtaskCount >= 4 -> PriorityRecommendation(
                TaskEntity.PRIORITY_HIGH,
                "High Priority",
                "Complex task ($subtaskCount subtasks)"
            )
            hasMediumKeyword -> PriorityRecommendation(
                TaskEntity.PRIORITY_MEDIUM,
                "Medium Priority",
                "Important keyword detected"
            )
            isDueWithin3Days -> PriorityRecommendation(
                TaskEntity.PRIORITY_MEDIUM,
                "Medium Priority",
                "Due within 3 days"
            )
            else -> null
        }
    }
}
