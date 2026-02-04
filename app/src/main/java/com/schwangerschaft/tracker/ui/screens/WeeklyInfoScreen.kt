package com.schwangerschaft.tracker.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.schwangerschaft.tracker.data.model.PregnancyWeekData
import com.schwangerschaft.tracker.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklyInfoScreen(
    currentWeek: Int,
    onWeekSelected: (Int) -> Unit
) {
    val weeks = PregnancyWeekData.getAllWeeks()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBar(
            title = {
                Text(
                    "Babyentwicklung",
                    style = MaterialTheme.typography.headlineMedium
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        // Trimester tabs
        var selectedTrimester by remember { mutableIntStateOf(
            when {
                currentWeek <= 12 -> 0
                currentWeek <= 27 -> 1
                else -> 2
            }
        )}

        TabRow(
            selectedTabIndex = selectedTrimester,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary
        ) {
            Tab(
                selected = selectedTrimester == 0,
                onClick = { selectedTrimester = 0 },
                text = { Text("1. Trimester\nSSW 1-12", textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall) }
            )
            Tab(
                selected = selectedTrimester == 1,
                onClick = { selectedTrimester = 1 },
                text = { Text("2. Trimester\nSSW 13-27", textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall) }
            )
            Tab(
                selected = selectedTrimester == 2,
                onClick = { selectedTrimester = 2 },
                text = { Text("3. Trimester\nSSW 28-40", textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall) }
            )
        }

        val filteredWeeks = weeks.filter {
            when (selectedTrimester) {
                0 -> it.week in 1..12
                1 -> it.week in 13..27
                2 -> it.week in 28..40
                else -> true
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredWeeks) { weekInfo ->
                val isCurrent = weekInfo.week == currentWeek
                val isPast = weekInfo.week < currentWeek

                Card(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clickable { onWeekSelected(weekInfo.week) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            isPast -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                            else -> MaterialTheme.colorScheme.surface
                        }
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = if (isCurrent) 4.dp else 1.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "SSW",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isCurrent) Color.White.copy(alpha = 0.8f)
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${weekInfo.week}",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = if (isCurrent) Color.White
                            else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = weekInfo.babySizeComparison,
                            style = MaterialTheme.typography.labelSmall,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            color = if (isCurrent) Color.White.copy(alpha = 0.8f)
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
