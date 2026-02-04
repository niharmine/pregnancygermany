package com.schwangerschaft.tracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.schwangerschaft.tracker.ui.theme.*
import com.schwangerschaft.tracker.util.DateUtils
import com.schwangerschaft.tracker.viewmodel.BloodPressureViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BloodPressureScreen(
    viewModel: BloodPressureViewModel,
    currentWeek: Int,
    onBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showDialog by remember { mutableStateOf(false) }
    var systolicInput by remember { mutableStateOf("") }
    var diastolicInput by remember { mutableStateOf("") }
    var pulseInput by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = { Text("Blutdruck") },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Zurück")
                }
            },
            actions = {
                IconButton(onClick = { showDialog = true }) {
                    Icon(Icons.Filled.Add, contentDescription = "Hinzufügen")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White
            )
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Latest reading
            item {
                uiState.latestEntry?.let { entry ->
                    val status = viewModel.getBloodPressureStatus(entry.systolic, entry.diastolic)
                    val statusColor = when {
                        status.contains("Normal") -> Color(0xFF4CAF50)
                        status.contains("Erhöht") -> Color(0xFFFFC107)
                        else -> Color(0xFFE53935)
                    }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("❤️", fontSize = 36.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "${entry.systolic}/${entry.diastolic}",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "mmHg",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            entry.pulse?.let { pulse ->
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Puls: $pulse bpm",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = statusColor.copy(alpha = 0.15f)
                            ) {
                                Text(
                                    text = status,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = statusColor
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = DateUtils.getRelativeDate(entry.date),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } ?: run {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("❤️", fontSize = 48.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Noch keine Messung",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = { showDialog = true }) {
                                Text("Erste Messung eintragen")
                            }
                        }
                    }
                }
            }

            // Info card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MintLight.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("💡 Richtwerte in der Schwangerschaft:", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("• Normal: unter 120/80 mmHg", style = MaterialTheme.typography.bodySmall)
                        Text("• Erhöht: 120-139/80-89 mmHg", style = MaterialTheme.typography.bodySmall)
                        Text("• Hoch: ab 140/90 mmHg → Arzt aufsuchen", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            // History
            if (uiState.entries.isNotEmpty()) {
                item {
                    Text(
                        "Blutdruckverlauf",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                items(uiState.entries) { entry ->
                    val status = viewModel.getBloodPressureStatus(entry.systolic, entry.diastolic)
                    val statusColor = when {
                        status.contains("Normal") -> Color(0xFF4CAF50)
                        status.contains("Erhöht") -> Color(0xFFFFC107)
                        else -> Color(0xFFE53935)
                    }

                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(statusColor, shape = RoundedCornerShape(4.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${entry.systolic}/${entry.diastolic} mmHg",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Row {
                                    Text(
                                        text = "SSW ${entry.weekNumber} • ${DateUtils.formatDate(entry.date)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    entry.pulse?.let { pulse ->
                                        Text(
                                            text = " • Puls: $pulse",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            IconButton(onClick = { viewModel.deleteEntry(entry) }) {
                                Icon(
                                    Icons.Filled.Delete,
                                    contentDescription = "Löschen",
                                    tint = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Blutdruck eintragen") },
            text = {
                Column {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = systolicInput,
                            onValueChange = { systolicInput = it },
                            label = { Text("Systolisch") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = diastolicInput,
                            onValueChange = { diastolicInput = it },
                            label = { Text("Diastolisch") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = pulseInput,
                        onValueChange = { pulseInput = it },
                        label = { Text("Puls (optional)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Notizen (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 2
                    )

                    // Preview status
                    val sys = systolicInput.toIntOrNull()
                    val dia = diastolicInput.toIntOrNull()
                    if (sys != null && dia != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        val status = viewModel.getBloodPressureStatus(sys, dia)
                        Text(
                            "Bewertung: $status",
                            style = MaterialTheme.typography.bodySmall,
                            color = when {
                                status.contains("Normal") -> Color(0xFF4CAF50)
                                status.contains("Erhöht") -> Color(0xFFFFC107)
                                else -> Color(0xFFE53935)
                            }
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val sys = systolicInput.toIntOrNull()
                        val dia = diastolicInput.toIntOrNull()
                        val pulse = pulseInput.toIntOrNull()
                        if (sys != null && dia != null) {
                            viewModel.addEntry(sys, dia, pulse, currentWeek, notes)
                            showDialog = false
                            systolicInput = ""
                            diastolicInput = ""
                            pulseInput = ""
                            notes = ""
                        }
                    },
                    enabled = systolicInput.toIntOrNull() != null && diastolicInput.toIntOrNull() != null
                ) { Text("Speichern") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Abbrechen") }
            }
        )
    }
}
