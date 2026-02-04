package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.ChecklistItem
import kotlinx.coroutines.flow.Flow

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM checklist_items WHERE category = :category ORDER BY sortOrder ASC")
    fun getItemsByCategory(category: String): Flow<List<ChecklistItem>>

    @Query("SELECT * FROM checklist_items ORDER BY category, sortOrder ASC")
    fun getAllItems(): Flow<List<ChecklistItem>>

    @Query("SELECT COUNT(*) FROM checklist_items WHERE category = :category AND isChecked = 1")
    fun getCheckedCount(category: String): Flow<Int>

    @Query("SELECT COUNT(*) FROM checklist_items WHERE category = :category")
    fun getTotalCount(category: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ChecklistItem): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ChecklistItem>)

    @Update
    suspend fun update(item: ChecklistItem)

    @Delete
    suspend fun delete(item: ChecklistItem)

    @Query("UPDATE checklist_items SET isChecked = :isChecked WHERE id = :id")
    suspend fun updateCheckedState(id: Long, isChecked: Boolean)

    @Query("SELECT COUNT(*) FROM checklist_items")
    suspend fun count(): Int
}
