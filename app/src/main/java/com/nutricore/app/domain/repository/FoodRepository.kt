package com.nutricore.app.domain.repository

import com.nutricore.app.domain.model.FoodEntry
import com.nutricore.app.domain.model.MealType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface FoodRepository {
    fun getEntriesForDate(date: LocalDate): Flow<List<FoodEntry>>
    fun getEntriesForDateRange(start: LocalDate, end: LocalDate): Flow<List<FoodEntry>>
    suspend fun insertEntry(entry: FoodEntry): Long
    suspend fun updateEntry(entry: FoodEntry)
    suspend fun deleteEntry(id: Long)
    suspend fun searchFoods(query: String): List<FoodEntry>
}
