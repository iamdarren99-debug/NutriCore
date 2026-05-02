package com.nutricore.app.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_entries")
data class FoodEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val foodName: String,
    val brandName: String?,
    val mealType: String,
    val portionSize: Float,
    val portionUnit: String,
    val calories: Float,
    val proteinG: Float,
    val carbsG: Float,
    val fatG: Float,
    val fiberG: Float,
    val sugarG: Float,
    val vitaminA_mcg: Float = 0f,
    val vitaminC_mg: Float = 0f,
    val vitaminD_mcg: Float = 0f,
    val calcium_mg: Float = 0f,
    val iron_mg: Float = 0f,
    val sodium_mg: Float = 0f,
    val potassium_mg: Float = 0f,
    val loggedAtEpoch: Long,
    val source: String,
    val aiScanId: Long?,
)

@Entity(tableName = "weight_entries")
data class WeightEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val weightKg: Float,
    val recordedAtEpoch: Long,
    val note: String?,
)

@Entity(tableName = "water_entries")
data class WaterEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountMl: Int,
    val loggedAtEpoch: Long,
)

@Entity(tableName = "biometric_entries")
data class BiometricEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String,
    val value: Float,
    val unit: String,
    val recordedAtEpoch: Long,
    val note: String?,
)

@Entity(tableName = "corrected_meals")
data class CorrectedMealEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val originalScanId: Long,
    val correctedName: String,
    val correctedPortionSize: Float,
    val correctedPortionUnit: String,
    val calories: Float,
    val proteinG: Float,
    val carbsG: Float,
    val fatG: Float,
    val savedAtEpoch: Long,
)

@Entity(tableName = "streak")
data class StreakEntity(
    @PrimaryKey val id: Int = 1,
    val currentDays: Int,
    val longestDays: Int,
    val lastLoggedEpoch: Long?,
)
