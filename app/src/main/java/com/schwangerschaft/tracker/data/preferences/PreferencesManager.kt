package com.schwangerschaft.tracker.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pregnancy_settings")

class PreferencesManager(private val context: Context) {

    companion object {
        val DUE_DATE_KEY = longPreferencesKey("due_date")
        val START_WEIGHT_KEY = floatPreferencesKey("start_weight")
        val BABY_NAME_KEY = stringPreferencesKey("baby_name")
        val MOTHER_NAME_KEY = stringPreferencesKey("mother_name")
        val NOTIFICATIONS_ENABLED_KEY = booleanPreferencesKey("notifications_enabled")
        val DAILY_TIPS_KEY = booleanPreferencesKey("daily_tips")
        val APPOINTMENT_REMINDERS_KEY = booleanPreferencesKey("appointment_reminders")
        val WEEKLY_UPDATE_KEY = booleanPreferencesKey("weekly_update")
        val SETUP_COMPLETE_KEY = booleanPreferencesKey("setup_complete")
        val HEIGHT_CM_KEY = intPreferencesKey("height_cm")
    }

    val dueDate: Flow<Long?> = context.dataStore.data.map { it[DUE_DATE_KEY] }
    val startWeight: Flow<Float?> = context.dataStore.data.map { it[START_WEIGHT_KEY] }
    val babyName: Flow<String> = context.dataStore.data.map { it[BABY_NAME_KEY] ?: "" }
    val motherName: Flow<String> = context.dataStore.data.map { it[MOTHER_NAME_KEY] ?: "" }
    val notificationsEnabled: Flow<Boolean> = context.dataStore.data.map { it[NOTIFICATIONS_ENABLED_KEY] ?: true }
    val dailyTips: Flow<Boolean> = context.dataStore.data.map { it[DAILY_TIPS_KEY] ?: true }
    val appointmentReminders: Flow<Boolean> = context.dataStore.data.map { it[APPOINTMENT_REMINDERS_KEY] ?: true }
    val weeklyUpdate: Flow<Boolean> = context.dataStore.data.map { it[WEEKLY_UPDATE_KEY] ?: true }
    val setupComplete: Flow<Boolean> = context.dataStore.data.map { it[SETUP_COMPLETE_KEY] ?: false }
    val heightCm: Flow<Int?> = context.dataStore.data.map { it[HEIGHT_CM_KEY] }

    suspend fun setDueDate(dateMillis: Long) {
        context.dataStore.edit { it[DUE_DATE_KEY] = dateMillis }
    }

    suspend fun setStartWeight(weight: Float) {
        context.dataStore.edit { it[START_WEIGHT_KEY] = weight }
    }

    suspend fun setBabyName(name: String) {
        context.dataStore.edit { it[BABY_NAME_KEY] = name }
    }

    suspend fun setMotherName(name: String) {
        context.dataStore.edit { it[MOTHER_NAME_KEY] = name }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[NOTIFICATIONS_ENABLED_KEY] = enabled }
    }

    suspend fun setDailyTips(enabled: Boolean) {
        context.dataStore.edit { it[DAILY_TIPS_KEY] = enabled }
    }

    suspend fun setAppointmentReminders(enabled: Boolean) {
        context.dataStore.edit { it[APPOINTMENT_REMINDERS_KEY] = enabled }
    }

    suspend fun setWeeklyUpdate(enabled: Boolean) {
        context.dataStore.edit { it[WEEKLY_UPDATE_KEY] = enabled }
    }

    suspend fun setSetupComplete(complete: Boolean) {
        context.dataStore.edit { it[SETUP_COMPLETE_KEY] = complete }
    }

    suspend fun setHeightCm(height: Int) {
        context.dataStore.edit { it[HEIGHT_CM_KEY] = height }
    }
}
