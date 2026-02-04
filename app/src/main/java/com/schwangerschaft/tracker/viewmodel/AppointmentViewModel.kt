package com.schwangerschaft.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.schwangerschaft.tracker.PregnancyApp
import com.schwangerschaft.tracker.data.entity.Appointment
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class AppointmentUiState(
    val upcomingAppointments: List<Appointment> = emptyList(),
    val pastAppointments: List<Appointment> = emptyList(),
    val showDialog: Boolean = false,
    val selectedTab: Int = 0
)

class AppointmentViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as PregnancyApp
    private val repository = app.repository

    private val _uiState = MutableStateFlow(AppointmentUiState())
    val uiState: StateFlow<AppointmentUiState> = _uiState.asStateFlow()

    val appointmentTypes = listOf(
        "Vorsorgeuntersuchung" to "checkup",
        "Ultraschall" to "ultrasound",
        "Blutuntersuchung" to "blood_test",
        "Glukosetest" to "glucose_test",
        "Hebamme" to "midwife",
        "Geburtsvorbereitungskurs" to "birth_prep",
        "Sonstiges" to "other"
    )

    init {
        val now = System.currentTimeMillis()
        viewModelScope.launch {
            repository.getUpcomingAppointments(now).collect { appointments ->
                _uiState.update { it.copy(upcomingAppointments = appointments) }
            }
        }
        viewModelScope.launch {
            repository.getPastAppointments(now).collect { appointments ->
                _uiState.update { it.copy(pastAppointments = appointments) }
            }
        }
    }

    fun addAppointment(
        title: String,
        type: String,
        doctorName: String,
        location: String,
        dateTime: Long,
        notes: String
    ) {
        viewModelScope.launch {
            repository.insertAppointment(
                Appointment(
                    title = title,
                    type = type,
                    doctorName = doctorName,
                    location = location,
                    dateTime = dateTime,
                    notes = notes
                )
            )
        }
    }

    fun deleteAppointment(appointment: Appointment) {
        viewModelScope.launch { repository.deleteAppointment(appointment) }
    }

    fun showDialog() { _uiState.update { it.copy(showDialog = true) } }
    fun hideDialog() { _uiState.update { it.copy(showDialog = false) } }
    fun selectTab(tab: Int) { _uiState.update { it.copy(selectedTab = tab) } }
}
