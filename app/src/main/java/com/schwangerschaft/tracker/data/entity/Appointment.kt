package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class Appointment(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val type: String, // checkup, ultrasound, blood_test, glucose_test, midwife, birth_prep, other
    val doctorName: String = "",
    val location: String = "",
    val dateTime: Long,
    val notes: String = "",
    val reminderEnabled: Boolean = true,
    val reminderMinutesBefore: Int = 60
)
