package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.KickSession
import kotlinx.coroutines.flow.Flow

@Dao
interface KickSessionDao {
    @Query("SELECT * FROM kick_sessions ORDER BY startTime DESC")
    fun getAllSessions(): Flow<List<KickSession>>

    @Query("SELECT * FROM kick_sessions WHERE startTime >= :startOfDay AND startTime <= :endOfDay ORDER BY startTime DESC")
    fun getSessionsForDay(startOfDay: Long, endOfDay: Long): Flow<List<KickSession>>

    @Query("SELECT * FROM kick_sessions ORDER BY startTime DESC LIMIT 1")
    fun getLatestSession(): Flow<KickSession?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: KickSession): Long

    @Update
    suspend fun update(session: KickSession)

    @Delete
    suspend fun delete(session: KickSession)
}
