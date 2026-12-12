package com.smarttask.app.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "note")
    val note: String? = null,

    @ColumnInfo(name = "priority")
    val priority: Int = PRIORITY_MEDIUM, // 0: Low, 1: Medium, 2: High

    @ColumnInfo(name = "due_at")
    val dueAt: Long? = null,

    @ColumnInfo(name = "position")
    val position: Int = 0,

    @ColumnInfo(name = "is_done")
    val isDone: Boolean = false,

    @ColumnInfo(name = "is_archived")
    val isArchived: Boolean = false,

    @ColumnInfo(name = "created_at")
    val createdAt: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "completed_at")
    val completedAt: Long? = null,

    // Extended Schema for Planned Productivity Features
    @ColumnInfo(name = "category")
    val category: String? = null,

    @ColumnInfo(name = "reminder_at")
    val reminderAt: Long? = null,

    @ColumnInfo(name = "is_pinned")
    val isPinned: Boolean = false,

    @ColumnInfo(name = "recurrence")
    val recurrence: String? = null,

    @ColumnInfo(name = "estimated_minutes")
    val estimatedMinutes: Int = 0,

    @ColumnInfo(name = "spent_minutes")
    val spentMinutes: Int = 0,

    @ColumnInfo(name = "color_hex")
    val colorHex: String? = null,

    @ColumnInfo(name = "subtasks_raw")
    val subtasksRaw: String? = null,

    @ColumnInfo(name = "attachment_uri")
    val attachmentUri: String? = null,

    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),

    // Recurring Tasks Schema
    @ColumnInfo(name = "recurrence_type")
    val recurrenceType: String = RECURRENCE_NONE,

    @ColumnInfo(name = "recurrence_interval")
    val recurrenceInterval: Int = 1,

    @ColumnInfo(name = "recurrence_days_of_week")
    val recurrenceDaysOfWeek: String? = null,

    // Custom Alarm & Snooze Settings
    @ColumnInfo(name = "alarm_lead_mins")
    val alarmLeadMins: Int = 15,

    @ColumnInfo(name = "alarm_repeat_interval_mins")
    val alarmRepeatIntervalMins: Int = 5,

    @ColumnInfo(name = "alarm_snooze_mins")
    val alarmSnoozeMins: Int = 15,

    // OpenStreetMap Location Schema
    @ColumnInfo(name = "location_name")
    val locationName: String? = null,

    @ColumnInfo(name = "latitude")
    val latitude: Double? = null,

    @ColumnInfo(name = "longitude")
    val longitude: Double? = null
) {
    companion object {
        const val PRIORITY_LOW = 0
        const val PRIORITY_MEDIUM = 1
        const val PRIORITY_HIGH = 2

        const val RECURRENCE_NONE = "NONE"
        const val RECURRENCE_DAILY = "DAILY"
        const val RECURRENCE_WEEKLY = "WEEKLY"
        const val RECURRENCE_MONTHLY = "MONTHLY"
    }
}
