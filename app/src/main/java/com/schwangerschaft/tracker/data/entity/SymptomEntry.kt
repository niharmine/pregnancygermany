package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "symptom_entries")
data class SymptomEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val symptomName: String,
    val intensity: Int, // 1=mild, 2=moderate, 3=severe
    val date: Long,
    val weekNumber: Int,
    val notes: String = ""
)
