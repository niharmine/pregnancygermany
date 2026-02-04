package com.schwangerschaft.tracker.data.dao

import androidx.room.*
import com.schwangerschaft.tracker.data.entity.Contraction
import kotlinx.coroutines.flow.Flow

@Dao
interface ContractionDao {
    @Query("SELECT * FROM contractions WHERE sessionId = :sessionId ORDER BY startTime ASC")
    fun getContractionsForSession(sessionId: Long): Flow<List<Contraction>>

    @Query("SELECT * FROM contractions ORDER BY startTime DESC")
    fun getAllContractions(): Flow<List<Contraction>>

    @Query("SELECT * FROM contractions ORDER BY startTime DESC LIMIT 20")
    fun getRecentContractions(): Flow<List<Contraction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(contraction: Contraction): Long

    @Update
    suspend fun update(contraction: Contraction)

    @Delete
    suspend fun delete(contraction: Contraction)

    @Query("DELETE FROM contractions WHERE sessionId = :sessionId")
    suspend fun deleteBySession(sessionId: Long)

    @Query("DELETE FROM contractions")
    suspend fun deleteAll()
}
