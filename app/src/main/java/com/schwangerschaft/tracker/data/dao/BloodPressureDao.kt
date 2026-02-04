package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.BloodPressureEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface BloodPressureDao {
    @Query("SELECT * FROM blood_pressure_entries ORDER BY date DESC")
    fun getAllEntries(): Flow<List<BloodPressureEntry>>

    @Query("SELECT * FROM blood_pressure_entries ORDER BY date DESC LIMIT 1")
    fun getLatestEntry(): Flow<BloodPressureEntry?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: BloodPressureEntry): Long

    @Update
    suspend fun update(entry: BloodPressureEntry)

    @Delete
    suspend fun delete(entry: BloodPressureEntry)
}
