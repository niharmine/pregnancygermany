package com.schwangerschaft.tracker.util

import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

object DateUtils {
    private val germanDateFormat = SimpleDateFormat("dd.MM.yyyy", Locale.GERMAN)
    private val germanDateTimeFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.GERMAN)
    private val germanTimeFormat = SimpleDateFormat("HH:mm", Locale.GERMAN)
    private val germanDayMonthFormat = SimpleDateFormat("dd. MMMM", Locale.GERMAN)
    private val germanFullDateFormat = SimpleDateFormat("EEEE, dd. MMMM yyyy", Locale.GERMAN)
    private val germanShortDateFormat = SimpleDateFormat("dd. MMM", Locale.GERMAN)

    fun formatDate(millis: Long): String = germanDateFormat.format(Date(millis))

    fun formatDateTime(millis: Long): String = germanDateTimeFormat.format(Date(millis))

    fun formatTime(millis: Long): String = germanTimeFormat.format(Date(millis))

    fun formatDayMonth(millis: Long): String = germanDayMonthFormat.format(Date(millis))

    fun formatFullDate(millis: Long): String = germanFullDateFormat.format(Date(millis))

    fun formatShortDate(millis: Long): String = germanShortDateFormat.format(Date(millis))

    fun calculatePregnancyWeek(dueDateMillis: Long): Int {
        val now = System.currentTimeMillis()
        val totalPregnancyDays = 280L // 40 weeks
        val conceptionDate = dueDateMillis - TimeUnit.DAYS.toMillis(totalPregnancyDays)
        val daysSinceConception = TimeUnit.MILLISECONDS.toDays(now - conceptionDate)
        return ((daysSinceConception / 7) + 1).toInt().coerceIn(1, 42)
    }

    fun calculatePregnancyDay(dueDateMillis: Long): Int {
        val now = System.currentTimeMillis()
        val totalPregnancyDays = 280L
        val conceptionDate = dueDateMillis - TimeUnit.DAYS.toMillis(totalPregnancyDays)
        val daysSinceConception = TimeUnit.MILLISECONDS.toDays(now - conceptionDate)
        return (daysSinceConception % 7).toInt().coerceIn(0, 6)
    }

    fun calculateDaysRemaining(dueDateMillis: Long): Int {
        val now = System.currentTimeMillis()
        val remaining = TimeUnit.MILLISECONDS.toDays(dueDateMillis - now)
        return remaining.toInt().coerceAtLeast(0)
    }

    fun calculateTrimester(week: Int): Int {
        return when {
            week <= 12 -> 1
            week <= 27 -> 2
            else -> 3
        }
    }

    fun calculateProgress(dueDateMillis: Long): Float {
        val totalDays = 280f
        val daysRemaining = calculateDaysRemaining(dueDateMillis)
        val daysPassed = totalDays - daysRemaining
        return (daysPassed / totalDays).coerceIn(0f, 1f)
    }

    fun getStartOfDay(millis: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun getEndOfDay(millis: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        return cal.timeInMillis
    }

    fun formatDuration(seconds: Int): String {
        val mins = seconds / 60
        val secs = seconds % 60
        return if (mins > 0) "${mins}m ${secs}s" else "${secs}s"
    }

    fun formatDurationMinutes(millis: Long): String {
        val totalSeconds = millis / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    fun isToday(millis: Long): Boolean {
        val today = Calendar.getInstance()
        val date = Calendar.getInstance().apply { timeInMillis = millis }
        return today.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
                today.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR)
    }

    fun getRelativeDate(millis: Long): String {
        val now = Calendar.getInstance()
        val date = Calendar.getInstance().apply { timeInMillis = millis }

        return when {
            now.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
                    now.get(Calendar.DAY_OF_YEAR) == date.get(Calendar.DAY_OF_YEAR) -> "Heute"
            now.get(Calendar.YEAR) == date.get(Calendar.YEAR) &&
                    now.get(Calendar.DAY_OF_YEAR) - date.get(Calendar.DAY_OF_YEAR) == 1 -> "Gestern"
            else -> formatDate(millis)
        }
    }
}
