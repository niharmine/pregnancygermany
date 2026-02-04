package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.KickSession
import com.schwangerschaft.tracker.util.DateUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class KickCounterUiState(
    val isActive: Boolean = false,
    val kickCount: Int = 0,
    val elapsedSeconds: Long = 0,
    val sessions: List<KickSession> = emptyList(),
    val todayKicks: Int = 0,
    val goalReached: Boolean = false
)

class KickCounterViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(KickCounterUiState())
    val uiState: StateFlow<KickCounterUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var sessionStartTime: Long = 0
    private var currentSessionId: Long = 0

    init {
        viewModelScope.launch {
            repository.allKickSessions.collect { sessions ->
                _uiState.update { it.copy(sessions = sessions) }
            }
        }
        viewModelScope.launch {
            val start = DateUtils.getStartOfDay()
            val end = DateUtils.getEndOfDay()
            repository.getKickSessionsForDay(start, end).collect { sessions ->
                val totalKicks = sessions.sumOf { it.kickCount }
                _uiState.update { it.copy(todayKicks = totalKicks) }
            }
        }
    }

    fun startSession(weekNumber: Int) {
        sessionStartTime = System.currentTimeMillis()
        _uiState.update { it.copy(isActive = true, kickCount = 0, elapsedSeconds = 0, goalReached = false) }

        viewModelScope.launch {
            currentSessionId = repository.insertKickSession(
                KickSession(
                    startTime = sessionStartTime,
                    weekNumber = weekNumber,
                    kickCount = 0
                )
            )
        }

        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                val elapsed = (System.currentTimeMillis() - sessionStartTime) / 1000
                _uiState.update { it.copy(elapsedSeconds = elapsed) }
            }
        }
    }

    fun recordKick() {
        if (!_uiState.value.isActive) return
        val newCount = _uiState.value.kickCount + 1
        val goalReached = newCount >= 10

        _uiState.update { it.copy(kickCount = newCount, goalReached = goalReached) }

        viewModelScope.launch {
            repository.updateKickSession(
                KickSession(
                    id = currentSessionId,
                    startTime = sessionStartTime,
                    kickCount = newCount,
                    weekNumber = 0
                )
            )
        }
    }

    fun stopSession() {
        timerJob?.cancel()
        val endTime = System.currentTimeMillis()

        viewModelScope.launch {
            repository.updateKickSession(
                KickSession(
                    id = currentSessionId,
                    startTime = sessionStartTime,
                    endTime = endTime,
                    kickCount = _uiState.value.kickCount,
                    weekNumber = 0
                )
            )
        }

        _uiState.update { it.copy(isActive = false) }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
