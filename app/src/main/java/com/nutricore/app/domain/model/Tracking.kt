package com.nutricore.app.domain.model

import java.time.LocalDate
import java.time.LocalDateTime

data class WeightEntry(
    val id: Long = 0,
    val weightKg: Float,
    val recordedAt: LocalDate = LocalDate.now(),
    val note: String? = null,
)

data class WaterEntry(
    val id: Long = 0,
    val amountMl: Int,
    val loggedAt: LocalDateTime = LocalDateTime.now(),
)

data class DailyWaterSummary(
    val date: LocalDate,
    val totalMl: Int,
    val goalMl: Int,
) {
    val progressFraction get() = (totalMl.toFloat() / goalMl).coerceIn(0f, 1f)
}

data class BiometricEntry(
    val id: Long = 0,
    val type: BiometricType,
    val value: Float,
    val unit: String,
    val recordedAt: LocalDateTime = LocalDateTime.now(),
    val note: String? = null,
)

enum class BiometricType(val label: String, val defaultUnit: String) {
    BLOOD_GLUCOSE("Blood Glucose", "mg/dL"),
    KETONES("Ketones", "mmol/L"),
    SLEEP_HOURS("Sleep", "hrs"),
    STEPS("Steps", "steps"),
    HEART_RATE("Heart Rate", "bpm"),
}

data class Streak(
    val currentDays: Int,
    val longestDays: Int,
    val lastLoggedDate: LocalDate?,
)

data class DailyProgress(
    val date: LocalDate,
    val caloriesConsumed: Float,
    val calorieTarget: Int,
    val macros: MacroNutrients,
    val macroTargets: MacroTargets,
    val waterMl: Int,
    val waterGoalMl: Int,
    val entries: List<FoodEntry>,
) {
    val caloriesRemaining get() = calorieTarget - caloriesConsumed
    val isOverBudget get() = caloriesConsumed > calorieTarget
}
