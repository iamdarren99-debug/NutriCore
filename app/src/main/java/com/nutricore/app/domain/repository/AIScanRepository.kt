package com.nutricore.app.domain.repository

import com.nutricore.app.domain.model.AIScanResult
import com.nutricore.app.domain.model.CorrectedMeal
import kotlinx.coroutines.flow.Flow

interface AIScanRepository {
    suspend fun analyzeImage(imageUri: String): AIScanResult
    suspend fun saveCorrectedMeal(meal: CorrectedMeal): Long
    fun getCorrectedMeals(limit: Int = 50): Flow<List<CorrectedMeal>>
}
