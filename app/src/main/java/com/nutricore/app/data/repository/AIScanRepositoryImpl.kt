package com.nutricore.app.data.repository

import com.nutricore.app.data.local.dao.CorrectedMealDao
import com.nutricore.app.data.local.entity.CorrectedMealEntity
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.AIScanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.time.ZoneOffset
import javax.inject.Inject

class AIScanRepositoryImpl @Inject constructor(
    private val correctedMealDao: CorrectedMealDao,
    // TODO: inject AI service (e.g. Gemini Vision, custom ML model endpoint)
) : AIScanRepository {

    override suspend fun analyzeImage(imageUri: String): AIScanResult {
        // TODO: call AI vision service with imageUri
        // Stub returns a placeholder result for UI development
        return AIScanResult(
            id                = 0L,
            imageUri          = imageUri,
            detectedItems     = emptyList(),
            overallConfidence = 0f,
        )
    }

    override suspend fun saveCorrectedMeal(meal: CorrectedMeal): Long =
        correctedMealDao.insert(meal.toEntity())

    override fun getCorrectedMeals(limit: Int): Flow<List<CorrectedMeal>> =
        correctedMealDao.getCorrectedMeals(limit).map { list -> list.map { it.toDomain() } }

    private fun CorrectedMeal.toEntity() = CorrectedMealEntity(
        id                    = id,
        originalScanId        = originalScanId,
        correctedName         = correctedName,
        correctedPortionSize  = correctedPortionSize,
        correctedPortionUnit  = correctedPortionUnit,
        calories              = correctedNutrition.macros.calories,
        proteinG              = correctedNutrition.macros.proteinG,
        carbsG                = correctedNutrition.macros.carbsG,
        fatG                  = correctedNutrition.macros.fatG,
        savedAtEpoch          = savedAt.toEpochSecond(ZoneOffset.UTC),
    )

    private fun CorrectedMealEntity.toDomain() = CorrectedMeal(
        id                    = id,
        originalScanId        = originalScanId,
        correctedName         = correctedName,
        correctedPortionSize  = correctedPortionSize,
        correctedPortionUnit  = correctedPortionUnit,
        correctedNutrition    = NutritionFacts(MacroNutrients(calories, proteinG, carbsG, fatG)),
        savedAt               = LocalDateTime.ofEpochSecond(savedAtEpoch, 0, ZoneOffset.UTC),
    )
}
