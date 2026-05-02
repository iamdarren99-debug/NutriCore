package com.nutricore.app.domain.model

data class MacroNutrients(
    val calories: Float = 0f,
    val proteinG: Float = 0f,
    val carbsG: Float = 0f,
    val fatG: Float = 0f,
    val fiberG: Float = 0f,
    val sugarG: Float = 0f,
)

data class MicroNutrients(
    val vitaminA_mcg: Float = 0f,
    val vitaminC_mg: Float = 0f,
    val vitaminD_mcg: Float = 0f,
    val vitaminE_mg: Float = 0f,
    val vitaminK_mcg: Float = 0f,
    val vitaminB12_mcg: Float = 0f,
    val folate_mcg: Float = 0f,
    val calcium_mg: Float = 0f,
    val iron_mg: Float = 0f,
    val magnesium_mg: Float = 0f,
    val potassium_mg: Float = 0f,
    val sodium_mg: Float = 0f,
    val zinc_mg: Float = 0f,
    val omega3_mg: Float = 0f,
)

data class NutritionFacts(
    val macros: MacroNutrients = MacroNutrients(),
    val micros: MicroNutrients = MicroNutrients(),
)

data class MacroTargets(
    val calories: Int,
    val proteinG: Int,
    val carbsG: Int,
    val fatG: Int,
)
