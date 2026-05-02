package com.nutricore.app.domain.model

import java.time.LocalDateTime

data class AIScanResult(
    val id: Long = 0,
    val imageUri: String,
    val detectedItems: List<DetectedFoodItem>,
    val overallConfidence: Float,
    val scannedAt: LocalDateTime = LocalDateTime.now(),
)

data class DetectedFoodItem(
    val name: String,
    val confidence: Float,
    val estimatedPortionSize: Float,
    val estimatedPortionUnit: String,
    val nutrition: NutritionFacts,
    val alternatives: List<String> = emptyList(),
)

data class ConfidenceTier(val label: String, val color: Long) {
    companion object {
        fun fromScore(score: Float) = when {
            score >= 0.85f -> ConfidenceTier("High confidence", 0xFF4CAF50)
            score >= 0.60f -> ConfidenceTier("Medium confidence", 0xFFFF9800)
            else           -> ConfidenceTier("Low confidence — please review", 0xFFF44336)
        }
    }
}

data class CorrectedMeal(
    val id: Long = 0,
    val originalScanId: Long,
    val correctedName: String,
    val correctedPortionSize: Float,
    val correctedPortionUnit: String,
    val correctedNutrition: NutritionFacts,
    val savedAt: LocalDateTime = LocalDateTime.now(),
)
