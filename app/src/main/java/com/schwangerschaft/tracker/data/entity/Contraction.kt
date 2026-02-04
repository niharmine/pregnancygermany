package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contractions")
data class Contraction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long,
    val endTime: Long? = null,
    val durationSeconds: Int = 0,
    val intervalSeconds: Int? = null,
    val intensity: Int = 1, // 1-3
    val sessionId: Long = 0
)
