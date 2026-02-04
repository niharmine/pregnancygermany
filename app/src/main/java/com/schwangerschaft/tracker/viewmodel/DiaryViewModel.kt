package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.DiaryEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class DiaryUiState(
    val entries: List<DiaryEntry> = emptyList(),
    val showDialog: Boolean = false
)

class DiaryViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(DiaryUiState())
    val uiState: StateFlow<DiaryUiState> = _uiState.asStateFlow()

    val moods = listOf(
        "Glücklich" to "😊",
        "Aufgeregt" to "🤩",
        "Ruhig" to "😌",
        "Müde" to "😴",
        "Ängstlich" to "😰",
        "Traurig" to "😢",
        "Emotional" to "🥺"
    )

    init {
        viewModelScope.launch {
            repository.allDiaryEntries.collect { entries ->
                _uiState.update { it.copy(entries = entries) }
            }
        }
    }

    fun addEntry(title: String, content: String, mood: String, weekNumber: Int) {
        viewModelScope.launch {
            repository.insertDiary(
                DiaryEntry(
                    title = title,
                    content = content,
                    mood = mood,
                    date = System.currentTimeMillis(),
                    weekNumber = weekNumber
                )
            )
        }
    }

    fun deleteEntry(entry: DiaryEntry) {
        viewModelScope.launch { repository.deleteDiary(entry) }
    }

    fun showDialog() { _uiState.update { it.copy(showDialog = true) } }
    fun hideDialog() { _uiState.update { it.copy(showDialog = false) } }
}
