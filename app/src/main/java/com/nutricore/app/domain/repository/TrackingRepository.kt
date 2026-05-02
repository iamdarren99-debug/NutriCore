package com.nutricore.app.domain.repository

import com.nutricore.app.domain.model.BiometricEntry
import com.nutricore.app.domain.model.BiometricType
import com.nutricore.app.domain.model.Streak
import com.nutricore.app.domain.model.WaterEntry
import com.nutricore.app.domain.model.WeightEntry
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface WeightRepository {
    fun getWeightEntries(limit: Int = 90): Flow<List<WeightEntry>>
    suspend fun insertWeightEntry(entry: WeightEntry): Long
    suspend fun deleteWeightEntry(id: Long)
}

interface WaterRepository {
    fun getWaterEntriesForDate(date: LocalDate): Flow<List<WaterEntry>>
    suspend fun addWater(entry: WaterEntry): Long
    suspend fun removeWater(id: Long)
    fun getTotalForDate(date: LocalDate): Flow<Int>
}

interface BiometricRepository {
    fun getEntries(type: BiometricType, limit: Int = 30): Flow<List<BiometricEntry>>
    suspend fun insertEntry(entry: BiometricEntry): Long
    suspend fun deleteEntry(id: Long)
}

interface StreakRepository {
    fun getStreak(): Flow<Streak>
    suspend fun recordLogDay(date: LocalDate)
}
