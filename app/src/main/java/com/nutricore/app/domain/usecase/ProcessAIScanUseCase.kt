package com.nutricore.app.domain.usecase

import com.nutricore.app.domain.model.AIScanResult
import com.nutricore.app.domain.model.CorrectedMeal
import com.nutricore.app.domain.model.FoodEntry
import com.nutricore.app.domain.model.EntrySource
import com.nutricore.app.domain.model.MealType
import com.nutricore.app.domain.repository.AIScanRepository
import com.nutricore.app.domain.repository.FoodRepository
import javax.inject.Inject

class ProcessAIScanUseCase @Inject constructor(
    private val aiScanRepository: AIScanRepository,
    private val foodRepository: FoodRepository,
) {
    suspend fun analyze(imageUri: String): AIScanResult =
        aiScanRepository.analyzeImage(imageUri)

    suspend fun confirmAndLog(
        scanResult: AIScanResult,
        mealType: MealType,
        corrections: List<CorrectedMeal>,
    ): List<Long> {
        corrections.forEach { aiScanRepository.saveCorrectedMeal(it) }

        return corrections.map { correction ->
            foodRepository.insertEntry(
                FoodEntry(
                    foodName      = correction.correctedName,
                    mealType      = mealType,
                    portionSize   = correction.correctedPortionSize,
                    portionUnit   = correction.correctedPortionUnit,
                    nutrition     = correction.correctedNutrition,
                    source        = EntrySource.AI_SCAN,
                    aiScanId      = scanResult.id,
                )
            )
        }
    }
}
