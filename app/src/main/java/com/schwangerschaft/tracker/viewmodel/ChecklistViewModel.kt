package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.ChecklistItem
import com.schwangerschaft.tracker.util.ChecklistData
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ChecklistCategory(
    val id: String,
    val name: String,
    val icon: String,
    val items: List<ChecklistItem> = emptyList(),
    val checkedCount: Int = 0,
    val totalCount: Int = 0
)

data class ChecklistUiState(
    val categories: List<ChecklistCategory> = emptyList(),
    val selectedCategory: String? = null,
    val showAddDialog: Boolean = false
)

class ChecklistViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(ChecklistUiState())
    val uiState: StateFlow<ChecklistUiState> = _uiState.asStateFlow()

    private val categoryDefs = listOf(
        Triple("hospital_bag", "Kliniktasche", "🏥"),
        Triple("baby_essentials", "Baby-Erstausstattung", "👶"),
        Triple("nursery", "Kinderzimmer", "🏠"),
        Triple("documents", "Dokumente", "📋")
    )

    init {
        viewModelScope.launch {
            val count = repository.checklistCount()
            if (count == 0) {
                repository.insertChecklistItems(ChecklistData.getDefaultChecklist())
            }
        }

        viewModelScope.launch {
            repository.allChecklistItems.collect { allItems ->
                val categories = categoryDefs.map { (id, name, icon) ->
                    val items = allItems.filter { it.category == id }
                    ChecklistCategory(
                        id = id,
                        name = name,
                        icon = icon,
                        items = items,
                        checkedCount = items.count { it.isChecked },
                        totalCount = items.size
                    )
                }
                _uiState.update { it.copy(categories = categories) }
            }
        }
    }

    fun toggleItem(id: Long, isChecked: Boolean) {
        viewModelScope.launch {
            repository.updateCheckedState(id, isChecked)
        }
    }

    fun addItem(category: String, title: String) {
        viewModelScope.launch {
            repository.insertChecklistItem(
                ChecklistItem(category = category, title = title, sortOrder = 999)
            )
        }
    }

    fun deleteItem(item: ChecklistItem) {
        viewModelScope.launch { repository.deleteChecklistItem(item) }
    }

    fun selectCategory(category: String?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun showAddDialog() { _uiState.update { it.copy(showAddDialog = true) } }
    fun hideAddDialog() { _uiState.update { it.copy(showAddDialog = false) } }
}
