package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.Appointment
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    @Query("SELECT * FROM appointments ORDER BY dateTime ASC")
    fun getAllAppointments(): Flow<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE dateTime >= :now ORDER BY dateTime ASC")
    fun getUpcomingAppointments(now: Long): Flow<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE dateTime < :now ORDER BY dateTime DESC")
    fun getPastAppointments(now: Long): Flow<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE id = :id")
    suspend fun getById(id: Long): Appointment?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(appointment: Appointment): Long

    @Update
    suspend fun update(appointment: Appointment)

    @Delete
    suspend fun delete(appointment: Appointment)

    @Query("DELETE FROM appointments WHERE id = :id")
    suspend fun deleteById(id: Long)
}
