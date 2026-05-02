package com.nutricore.app.domain.model

import java.time.LocalDateTime

data class FoodEntry(
    val id: Long = 0,
    val foodName: String,
    val brandName: String? = null,
    val mealType: MealType,
    val portionSize: Float,
    val portionUnit: String,
    val nutrition: NutritionFacts,
    val loggedAt: LocalDateTime = LocalDateTime.now(),
    val source: EntrySource = EntrySource.MANUAL,
    val aiScanId: Long? = null,
)

enum class MealType { BREAKFAST, LUNCH, DINNER, SNACK }

enum class EntrySource { MANUAL, BARCODE, AI_SCAN, VOICE, QUICK_ADD }
