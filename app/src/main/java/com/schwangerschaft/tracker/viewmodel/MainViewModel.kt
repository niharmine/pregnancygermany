package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.model.PregnancyWeekData
import com.schwangerschaft.tracker.data.model.PregnancyWeekInfo
import com.schwangerschaft.tracker.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class HomeUiState(
    val isSetupComplete: Boolean = false,
    val dueDateMillis: Long? = null,
    val currentWeek: Int = 1,
    val currentDay: Int = 0,
    val daysRemaining: Int = 280,
    val progress: Float = 0f,
    val trimester: Int = 1,
    val weekInfo: PregnancyWeekInfo? = null,
    val babyName: String = "",
    val motherName: String = "",
    val latestWeight: Float? = null,
    val upcomingAppointmentCount: Int = 0
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val prefs = app.preferencesManager
    private val repository = app.repository

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                prefs.setupComplete,
                prefs.dueDate,
                prefs.babyName,
                prefs.motherName
            ) { setup, dueDate, babyName, motherName ->
                val week = dueDate?.let { DateUtils.calculatePregnancyWeek(it) } ?: 1
                val day = dueDate?.let { DateUtils.calculatePregnancyDay(it) } ?: 0
                val remaining = dueDate?.let { DateUtils.calculateDaysRemaining(it) } ?: 280
                val progress = dueDate?.let { DateUtils.calculateProgress(it) } ?: 0f
                val trimester = DateUtils.calculateTrimester(week)
                val weekInfo = PregnancyWeekData.getWeekInfo(week)

                HomeUiState(
                    isSetupComplete = setup,
                    dueDateMillis = dueDate,
                    currentWeek = week,
                    currentDay = day,
                    daysRemaining = remaining,
                    progress = progress,
                    trimester = trimester,
                    weekInfo = weekInfo,
                    babyName = babyName,
                    motherName = motherName
                )
            }.collect { state ->
                _uiState.value = state
            }
        }

        viewModelScope.launch {
            repository.latestWeight.collect { weight ->
                _uiState.update { it.copy(latestWeight = weight?.weight) }
            }
        }
    }

    fun setDueDate(millis: Long) {
        viewModelScope.launch {
            prefs.setDueDate(millis)
            prefs.setSetupComplete(true)
        }
    }

    fun setBabyName(name: String) {
        viewModelScope.launch { prefs.setBabyName(name) }
    }

    fun setMotherName(name: String) {
        viewModelScope.launch { prefs.setMotherName(name) }
    }
}
