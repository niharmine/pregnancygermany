package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.SymptomEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface SymptomDao {
    @Query("SELECT * FROM symptom_entries ORDER BY date DESC")
    fun getAllEntries(): Flow<List<SymptomEntry>>

    @Query("SELECT * FROM symptom_entries WHERE date >= :startDate AND date <= :endDate ORDER BY date DESC")
    fun getEntriesByDateRange(startDate: Long, endDate: Long): Flow<List<SymptomEntry>>

    @Query("SELECT * FROM symptom_entries WHERE weekNumber = :week ORDER BY date DESC")
    fun getEntriesByWeek(week: Int): Flow<List<SymptomEntry>>

    @Query("SELECT DISTINCT symptomName FROM symptom_entries")
    fun getAllSymptomNames(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: SymptomEntry): Long

    @Update
    suspend fun update(entry: SymptomEntry)

    @Delete
    suspend fun delete(entry: SymptomEntry)
}
