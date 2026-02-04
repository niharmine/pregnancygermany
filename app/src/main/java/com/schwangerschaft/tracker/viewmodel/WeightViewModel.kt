package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.WeightEntry
import com.schwangerschaft.tracker.util.DateUtils
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class WeightUiState(
    val entries: List<WeightEntry> = emptyList(),
    val entriesAsc: List<WeightEntry> = emptyList(),
    val latestWeight: Float? = null,
    val startWeight: Float? = null,
    val weightGain: Float = 0f,
    val showDialog: Boolean = false
)

class WeightViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository
    private val prefs = app.preferencesManager

    private val _uiState = MutableStateFlow(WeightUiState())
    val uiState: StateFlow<WeightUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.allWeightEntries.collect { entries ->
                _uiState.update { it.copy(entries = entries) }
            }
        }
        viewModelScope.launch {
            repository.allWeightEntriesAsc.collect { entries ->
                _uiState.update { it.copy(entriesAsc = entries) }
            }
        }
        viewModelScope.launch {
            repository.latestWeight.collect { entry ->
                _uiState.update { state ->
                    val gain = if (entry != null && state.startWeight != null) {
                        entry.weight - state.startWeight
                    } else 0f
                    state.copy(latestWeight = entry?.weight, weightGain = gain)
                }
            }
        }
        viewModelScope.launch {
            prefs.startWeight.collect { weight ->
                _uiState.update { state ->
                    val gain = if (state.latestWeight != null && weight != null) {
                        state.latestWeight - weight
                    } else 0f
                    state.copy(startWeight = weight, weightGain = gain)
                }
            }
        }
    }

    fun addWeight(weight: Float, weekNumber: Int, notes: String = "") {
        viewModelScope.launch {
            repository.insertWeight(
                WeightEntry(
                    weight = weight,
                    date = System.currentTimeMillis(),
                    weekNumber = weekNumber,
                    notes = notes
                )
            )
        }
    }

    fun deleteWeight(entry: WeightEntry) {
        viewModelScope.launch { repository.deleteWeight(entry) }
    }

    fun setStartWeight(weight: Float) {
        viewModelScope.launch { prefs.setStartWeight(weight) }
    }

    fun showDialog() { _uiState.update { it.copy(showDialog = true) } }
    fun hideDialog() { _uiState.update { it.copy(showDialog = false) } }
}
