package com.nutricore.app.domain.model

data class UserProfile(
    val id: Int = 1,
    val name: String = "",
    val age: Int = 0,
    val heightCm: Float = 0f,
    val weightKg: Float = 0f,
    val goalWeightKg: Float = 0f,
    val activityLevel: ActivityLevel = ActivityLevel.MODERATE,
    val dietaryGoal: DietaryGoal = DietaryGoal.BALANCED,
    val uiMode: UiMode = UiMode.SIMPLE,
    val dailyCalorieTarget: Int = 2000,
    val useAdaptiveCalories: Boolean = false,
)

enum class ActivityLevel { SEDENTARY, LIGHT, MODERATE, ACTIVE, VERY_ACTIVE }

enum class DietaryGoal { WEIGHT_LOSS, MAINTENANCE, MUSCLE_GAIN, KETO, LOW_CARB, BALANCED }

enum class UiMode { SIMPLE, ADVANCED }
