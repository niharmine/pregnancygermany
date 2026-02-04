package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.BloodPressureEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class BloodPressureUiState(
    val entries: List<BloodPressureEntry> = emptyList(),
    val latestEntry: BloodPressureEntry? = null,
    val showDialog: Boolean = false
)

class BloodPressureViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(BloodPressureUiState())
    val uiState: StateFlow<BloodPressureUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.allBloodPressure.collect { entries ->
                _uiState.update { it.copy(entries = entries) }
            }
        }
        viewModelScope.launch {
            repository.latestBloodPressure.collect { entry ->
                _uiState.update { it.copy(latestEntry = entry) }
            }
        }
    }

    fun addEntry(systolic: Int, diastolic: Int, pulse: Int?, weekNumber: Int, notes: String = "") {
        viewModelScope.launch {
            repository.insertBloodPressure(
                BloodPressureEntry(
                    systolic = systolic,
                    diastolic = diastolic,
                    pulse = pulse,
                    date = System.currentTimeMillis(),
                    weekNumber = weekNumber,
                    notes = notes
                )
            )
        }
    }

    fun deleteEntry(entry: BloodPressureEntry) {
        viewModelScope.launch { repository.deleteBloodPressure(entry) }
    }

    fun getBloodPressureStatus(systolic: Int, diastolic: Int): String {
        return when {
            systolic < 120 && diastolic < 80 -> "Normal"
            systolic in 120..139 || diastolic in 80..89 -> "Erhöht"
            else -> "Hoch – Bitte Arzt aufsuchen"
        }
    }

    fun showDialog() { _uiState.update { it.copy(showDialog = true) } }
    fun hideDialog() { _uiState.update { it.copy(showDialog = false) } }
}
