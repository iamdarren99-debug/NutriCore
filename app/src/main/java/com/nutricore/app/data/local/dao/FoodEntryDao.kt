package com.nutricore.app.data.local.dao

import androidx.room.*
import com.nutricore.app.data.local.entity.FoodEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodEntryDao {
    @Query("SELECT * FROM food_entries WHERE loggedAtEpoch BETWEEN :startEpoch AND :endEpoch ORDER BY loggedAtEpoch ASC")
    fun getEntriesForDateRange(startEpoch: Long, endEpoch: Long): Flow<List<FoodEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: FoodEntryEntity): Long

    @Update
    suspend fun update(entry: FoodEntryEntity)

    @Query("DELETE FROM food_entries WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM food_entries WHERE foodName LIKE '%' || :query || '%' LIMIT 20")
    suspend fun searchByName(query: String): List<FoodEntryEntity>
}
