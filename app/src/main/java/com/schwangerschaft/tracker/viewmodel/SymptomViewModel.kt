package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.SymptomEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class SymptomUiState(
    val entries: List<SymptomEntry> = emptyList(),
    val showDialog: Boolean = false,
    val selectedSymptom: String = "",
    val selectedIntensity: Int = 1
)

class SymptomViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(SymptomUiState())
    val uiState: StateFlow<SymptomUiState> = _uiState.asStateFlow()

    val availableSymptoms = listOf(
        "Übelkeit", "Müdigkeit", "Kopfschmerzen", "Rückenschmerzen",
        "Sodbrennen", "Schwellungen", "Stimmungsschwankungen", "Schlaflosigkeit",
        "Krämpfe", "Schwindel", "Verstopfung", "Brustempfindlichkeit",
        "Häufiges Wasserlassen", "Heißhunger", "Blähungen"
    )

    init {
        viewModelScope.launch {
            repository.allSymptoms.collect { entries ->
                _uiState.update { it.copy(entries = entries) }
            }
        }
    }

    fun addSymptom(symptomName: String, intensity: Int, weekNumber: Int, notes: String = "") {
        viewModelScope.launch {
            repository.insertSymptom(
                SymptomEntry(
                    symptomName = symptomName,
                    intensity = intensity,
                    date = System.currentTimeMillis(),
                    weekNumber = weekNumber,
                    notes = notes
                )
            )
        }
    }

    fun deleteSymptom(entry: SymptomEntry) {
        viewModelScope.launch { repository.deleteSymptom(entry) }
    }

    fun showDialog() { _uiState.update { it.copy(showDialog = true) } }
    fun hideDialog() { _uiState.update { it.copy(showDialog = false) } }
}
