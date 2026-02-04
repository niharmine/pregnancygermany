package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.Contraction
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ContractionUiState(
    val isActive: Boolean = false,
    val currentDurationSeconds: Int = 0,
    val contractions: List<Contraction> = emptyList(),
    val avgDurationSeconds: Int = 0,
    val avgIntervalSeconds: Int = 0,
    val showHospitalWarning: Boolean = false,
    val sessionId: Long = System.currentTimeMillis()
)

class ContractionViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(ContractionUiState())
    val uiState: StateFlow<ContractionUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var contractionStartTime: Long = 0
    private var lastContractionEndTime: Long? = null

    init {
        viewModelScope.launch {
            repository.recentContractions.collect { contractions ->
                val sessionContractions = contractions.filter { it.sessionId == _uiState.value.sessionId }
                val avgDuration = if (sessionContractions.isNotEmpty()) {
                    sessionContractions.map { it.durationSeconds }.average().toInt()
                } else 0
                val intervals = sessionContractions.mapNotNull { it.intervalSeconds }
                val avgInterval = if (intervals.isNotEmpty()) intervals.average().toInt() else 0

                // 5-1-1 Rule: contractions every 5 min, lasting 1 min, for 1 hour
                val showWarning = avgInterval in 1..300 && avgDuration >= 45 && sessionContractions.size >= 6

                _uiState.update {
                    it.copy(
                        contractions = sessionContractions,
                        avgDurationSeconds = avgDuration,
                        avgIntervalSeconds = avgInterval,
                        showHospitalWarning = showWarning
                    )
                }
            }
        }
    }

    fun startContraction() {
        contractionStartTime = System.currentTimeMillis()
        _uiState.update { it.copy(isActive = true, currentDurationSeconds = 0) }

        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                val elapsed = ((System.currentTimeMillis() - contractionStartTime) / 1000).toInt()
                _uiState.update { it.copy(currentDurationSeconds = elapsed) }
            }
        }
    }

    fun stopContraction() {
        timerJob?.cancel()
        val endTime = System.currentTimeMillis()
        val duration = ((endTime - contractionStartTime) / 1000).toInt()
        val interval = lastContractionEndTime?.let {
            ((contractionStartTime - it) / 1000).toInt()
        }

        viewModelScope.launch {
            repository.insertContraction(
                Contraction(
                    startTime = contractionStartTime,
                    endTime = endTime,
                    durationSeconds = duration,
                    intervalSeconds = interval,
                    sessionId = _uiState.value.sessionId
                )
            )
        }

        lastContractionEndTime = endTime
        _uiState.update { it.copy(isActive = false, currentDurationSeconds = 0) }
    }

    fun resetSession() {
        timerJob?.cancel()
        lastContractionEndTime = null
        val newSessionId = System.currentTimeMillis()
        _uiState.update {
            ContractionUiState(sessionId = newSessionId)
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
