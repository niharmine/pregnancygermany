package com.schwangerschaft.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checklist_items")
data class ChecklistItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val category: String, // hospital_bag, baby_essentials, nursery, documents
    val title: String,
    val isChecked: Boolean = false,
    val sortOrder: Int = 0
)
