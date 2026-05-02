package com.nutricore.app.domain.model

import java.time.LocalDate

data class WeightTrend(
    val entries: List<WeightEntry>,
    val movingAverageDays: Int = 7,
    val predictedGoalDate: LocalDate? = null,
    val weeklyChangeKg: Float? = null,
)

data class CorrelationInsight(
    val title: String,
    val description: String,
    val correlationScore: Float,
    val xAxisLabel: String,
    val yAxisLabel: String,
    val dataPoints: List<Pair<Float, Float>>,
)

data class MicronutrientStatus(
    val nutrientName: String,
    val currentAmount: Float,
    val targetAmount: Float,
    val unit: String,
) {
    val percentage get() = (currentAmount / targetAmount * 100).coerceIn(0f, 150f)
    val status get() = when {
        percentage < 50f  -> NutrientStatus.DEFICIENT
        percentage < 80f  -> NutrientStatus.LOW
        percentage <= 110f -> NutrientStatus.OPTIMAL
        else              -> NutrientStatus.EXCESS
    }
}

enum class NutrientStatus { DEFICIENT, LOW, OPTIMAL, EXCESS }

data class ExportConfig(
    val startDate: LocalDate,
    val endDate: LocalDate,
    val includeMacros: Boolean = true,
    val includeMicros: Boolean = true,
    val includeBiometrics: Boolean = true,
    val includeWater: Boolean = true,
    val format: ExportFormat = ExportFormat.CSV,
)

enum class ExportFormat { CSV, JSON, PDF }
