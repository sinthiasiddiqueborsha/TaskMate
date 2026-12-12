package com.smarttask.app.util

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object StreakManager {

    private const val PREF_NAME = "smarttask_streak_prefs"
    private const val KEY_CURRENT_STREAK = "current_streak"
    private const val KEY_LONGEST_STREAK = "longest_streak"
    private const val KEY_LAST_COMPLETED_DATE = "last_completed_date"
    private const val KEY_TOTAL_FOCUS_MINUTES = "total_focus_minutes"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun recordTaskCompletion(context: Context) {
        val prefs = getPrefs(context)
        val today = getTodayDateString()
        val lastDate = prefs.getString(KEY_LAST_COMPLETED_DATE, "") ?: ""

        if (lastDate == today) return

        val yesterday = getYesterdayDateString()
        var currentStreak = prefs.getInt(KEY_CURRENT_STREAK, 0)
        var longestStreak = prefs.getInt(KEY_LONGEST_STREAK, 0)

        if (lastDate == yesterday) {
            currentStreak += 1
        } else {
            currentStreak = 1
        }

        if (currentStreak > longestStreak) {
            longestStreak = currentStreak
        }

        prefs.edit()
            .putInt(KEY_CURRENT_STREAK, currentStreak)
            .putInt(KEY_LONGEST_STREAK, longestStreak)
            .putString(KEY_LAST_COMPLETED_DATE, today)
            .apply()
    }

    fun getCurrentStreak(context: Context): Int {
        val prefs = getPrefs(context)
        val today = getTodayDateString()
        val yesterday = getYesterdayDateString()
        val lastDate = prefs.getString(KEY_LAST_COMPLETED_DATE, "") ?: ""

        return if (lastDate == today || lastDate == yesterday) {
            prefs.getInt(KEY_CURRENT_STREAK, 0)
        } else {
            0
        }
    }

    fun getLongestStreak(context: Context): Int {
        return getPrefs(context).getInt(KEY_LONGEST_STREAK, 0)
    }

    fun addFocusMinutes(context: Context, minutes: Int) {
        val prefs = getPrefs(context)
        val total = prefs.getInt(KEY_TOTAL_FOCUS_MINUTES, 0) + minutes
        prefs.edit().putInt(KEY_TOTAL_FOCUS_MINUTES, total).apply()
    }

    fun getTotalFocusMinutes(context: Context): Int {
        return getPrefs(context).getInt(KEY_TOTAL_FOCUS_MINUTES, 0)
    }

    private fun getTodayDateString(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(Date())
    }

    private fun getYesterdayDateString(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        return sdf.format(cal.time)
    }
}
