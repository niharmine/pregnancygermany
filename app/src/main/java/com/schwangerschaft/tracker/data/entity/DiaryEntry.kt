package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diary_entries")
data class DiaryEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val content: String,
    val mood: String = "", // happy, excited, calm, tired, anxious, sad, emotional
    val date: Long,
    val weekNumber: Int,
    val photoUri: String? = null
)
