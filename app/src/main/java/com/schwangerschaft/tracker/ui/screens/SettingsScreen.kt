package com.schwangerschaft.tracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.schwangerschaft.tracker.ui.theme.*
import com.schwangerschaft.tracker.util.DateUtils
import com.schwangerschaft.tracker.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    mainViewModel: MainViewModel,
    onNavigateToSymptoms: () -> Unit,
    onNavigateToWeight: () -> Unit,
    onNavigateToKickCounter: () -> Unit,
    onNavigateToContractions: () -> Unit,
    onNavigateToDiary: () -> Unit,
    onNavigateToBloodPressure: () -> Unit
) {
    val uiState by mainViewModel.uiState.collectAsState()
    var showDatePicker by remember { mutableStateOf(false) }
    var showNameDialog by remember { mutableStateOf(false) }
    var babyNameInput by remember { mutableStateOf(uiState.babyName) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        TopAppBar(
            title = { Text("Mehr", style = MaterialTheme.typography.headlineMedium) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        // Quick access tools
        Text(
            "Werkzeuge",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column {
                SettingsMenuItem(
                    icon = Icons.Outlined.Healing,
                    title = "Symptom-Tracker",
                    subtitle = "Symptome dokumentieren",
                    onClick = onNavigateToSymptoms
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                SettingsMenuItem(
                    icon = Icons.Outlined.MonitorWeight,
                    title = "Gewichtstracker",
                    subtitle = "Gewicht verfolgen",
                    onClick = onNavigateToWeight
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                SettingsMenuItem(
                    icon = Icons.Outlined.TouchApp,
                    title = "Kindsbewegungen",
                    subtitle = "Tritte zählen",
                    onClick = onNavigateToKickCounter
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                SettingsMenuItem(
                    icon = Icons.Outlined.Timer,
                    title = "Wehentimer",
                    subtitle = "Wehen messen",
                    onClick = onNavigateToContractions
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                SettingsMenuItem(
                    icon = Icons.Outlined.Favorite,
                    title = "Blutdruck",
                    subtitle = "Blutdruckwerte erfassen",
                    onClick = onNavigateToBloodPressure
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
                SettingsMenuItem(
                    icon = Icons.Outlined.Book,
                    title = "Tagebuch",
                    subtitle = "Erinnerungen festhalten",
                    onClick = onNavigateToDiary
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Settings section
        Text(
            "Einstellungen",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column {
                // Due date
                SettingsMenuItem(
                    icon = Icons.Outlined.CalendarToday,
                    title = "Errechneter Geburtstermin",
                    subtitle = uiState.dueDateMillis?.let { DateUtils.formatDate(it) } ?: "Nicht festgelegt",
                    onClick = { showDatePicker = true }
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))

                // Baby name
                SettingsMenuItem(
                    icon = Icons.Outlined.ChildCare,
                    title = "Babyname",
                    subtitle = uiState.babyName.ifEmpty { "Nicht festgelegt" },
                    onClick = {
                        babyNameInput = uiState.babyName
                        showNameDialog = true
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Pregnancy info
        Text(
            "Ihre Schwangerschaft",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                InfoRow("Aktuelle Woche", "SSW ${uiState.currentWeek}+${uiState.currentDay}")
                InfoRow("Trimester", "${uiState.trimester}. Trimester")
                InfoRow("Fortschritt", "${(uiState.progress * 100).toInt()}%")
                InfoRow("Verbleibende Tage", "${uiState.daysRemaining}")
                uiState.dueDateMillis?.let {
                    InfoRow("Geburtstermin", DateUtils.formatFullDate(it))
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // About
        Text(
            "Über",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    "Schwangerschafts-Tracker",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Version 1.0.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Diese App begleitet Sie durch Ihre Schwangerschaft. " +
                            "Alle Informationen dienen nur zur allgemeinen Orientierung " +
                            "und ersetzen keine ärztliche Beratung.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }

    // Date picker dialog
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = uiState.dueDateMillis
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { mainViewModel.setDueDate(it) }
                    showDatePicker = false
                }) { Text("Bestätigen") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Abbrechen") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // Name dialog
    if (showNameDialog) {
        AlertDialog(
            onDismissRequest = { showNameDialog = false },
            title = { Text("Babyname") },
            text = {
                OutlinedTextField(
                    value = babyNameInput,
                    onValueChange = { babyNameInput = it },
                    label = { Text("Name (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            },
            confirmButton = {
                Button(onClick = {
                    mainViewModel.setBabyName(babyNameInput)
                    showNameDialog = false
                }) { Text("Speichern") }
            },
            dismissButton = {
                TextButton(onClick = { showNameDialog = false }) { Text("Abbrechen") }
            }
        )
    }
}

@Composable
private fun SettingsMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = title,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}
