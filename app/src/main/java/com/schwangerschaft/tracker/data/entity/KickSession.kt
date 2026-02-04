package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kick_sessions")
data class KickSession(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long,
    val endTime: Long? = null,
    val kickCount: Int = 0,
    val weekNumber: Int,
    val notes: String = ""
)
