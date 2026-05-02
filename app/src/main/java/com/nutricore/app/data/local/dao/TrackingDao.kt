package com.nutricore.app.data.local.dao

import androidx.room.*
import com.nutricore.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {
    @Query("SELECT * FROM weight_entries ORDER BY recordedAtEpoch DESC LIMIT :limit")
    fun getEntries(limit: Int): Flow<List<WeightEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: WeightEntryEntity): Long

    @Query("DELETE FROM weight_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface WaterDao {
    @Query("SELECT * FROM water_entries WHERE loggedAtEpoch BETWEEN :startEpoch AND :endEpoch")
    fun getEntriesForRange(startEpoch: Long, endEpoch: Long): Flow<List<WaterEntryEntity>>

    @Query("SELECT COALESCE(SUM(amountMl), 0) FROM water_entries WHERE loggedAtEpoch BETWEEN :startEpoch AND :endEpoch")
    fun getTotalForRange(startEpoch: Long, endEpoch: Long): Flow<Int>

    @Insert
    suspend fun insert(entry: WaterEntryEntity): Long

    @Query("DELETE FROM water_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface BiometricDao {
    @Query("SELECT * FROM biometric_entries WHERE type = :type ORDER BY recordedAtEpoch DESC LIMIT :limit")
    fun getEntries(type: String, limit: Int): Flow<List<BiometricEntryEntity>>

    @Insert
    suspend fun insert(entry: BiometricEntryEntity): Long

    @Query("DELETE FROM biometric_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface StreakDao {
    @Query("SELECT * FROM streak WHERE id = 1")
    fun getStreak(): Flow<StreakEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(streak: StreakEntity)
}

@Dao
interface CorrectedMealDao {
    @Query("SELECT * FROM corrected_meals ORDER BY savedAtEpoch DESC LIMIT :limit")
    fun getCorrectedMeals(limit: Int): Flow<List<CorrectedMealEntity>>

    @Insert
    suspend fun insert(meal: CorrectedMealEntity): Long
}
