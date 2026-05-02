package com.nutricore.app.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import com.nutricore.app.domain.model.*
import com.nutricore.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : UserRepository {

    private object Keys {
        val NAME              = stringPreferencesKey("user_name")
        val AGE               = intPreferencesKey("user_age")
        val HEIGHT_CM         = floatPreferencesKey("user_height_cm")
        val WEIGHT_KG         = floatPreferencesKey("user_weight_kg")
        val GOAL_WEIGHT_KG    = floatPreferencesKey("user_goal_weight_kg")
        val ACTIVITY_LEVEL    = stringPreferencesKey("user_activity_level")
        val DIETARY_GOAL      = stringPreferencesKey("user_dietary_goal")
        val UI_MODE           = stringPreferencesKey("user_ui_mode")
        val CALORIE_TARGET    = intPreferencesKey("user_calorie_target")
        val ADAPTIVE_CALORIES = booleanPreferencesKey("user_adaptive_calories")
        val MACRO_PROTEIN_G   = intPreferencesKey("macro_target_protein_g")
        val MACRO_CARBS_G     = intPreferencesKey("macro_target_carbs_g")
        val MACRO_FAT_G       = intPreferencesKey("macro_target_fat_g")
    }

    override fun getUserProfile(): Flow<UserProfile> = dataStore.data.catch { emit(emptyPreferences()) }.map { prefs ->
        UserProfile(
            name              = prefs[Keys.NAME] ?: "",
            age               = prefs[Keys.AGE] ?: 0,
            heightCm          = prefs[Keys.HEIGHT_CM] ?: 0f,
            weightKg          = prefs[Keys.WEIGHT_KG] ?: 0f,
            goalWeightKg      = prefs[Keys.GOAL_WEIGHT_KG] ?: 0f,
            activityLevel     = ActivityLevel.valueOf(prefs[Keys.ACTIVITY_LEVEL] ?: ActivityLevel.MODERATE.name),
            dietaryGoal       = DietaryGoal.valueOf(prefs[Keys.DIETARY_GOAL] ?: DietaryGoal.BALANCED.name),
            uiMode            = UiMode.valueOf(prefs[Keys.UI_MODE] ?: UiMode.SIMPLE.name),
            dailyCalorieTarget = prefs[Keys.CALORIE_TARGET] ?: 2000,
            useAdaptiveCalories = prefs[Keys.ADAPTIVE_CALORIES] ?: false,
        )
    }

    override suspend fun updateProfile(profile: UserProfile) {
        dataStore.edit { prefs ->
            prefs[Keys.NAME]               = profile.name
            prefs[Keys.AGE]                = profile.age
            prefs[Keys.HEIGHT_CM]          = profile.heightCm
            prefs[Keys.WEIGHT_KG]          = profile.weightKg
            prefs[Keys.GOAL_WEIGHT_KG]     = profile.goalWeightKg
            prefs[Keys.ACTIVITY_LEVEL]     = profile.activityLevel.name
            prefs[Keys.DIETARY_GOAL]       = profile.dietaryGoal.name
            prefs[Keys.UI_MODE]            = profile.uiMode.name
            prefs[Keys.CALORIE_TARGET]     = profile.dailyCalorieTarget
            prefs[Keys.ADAPTIVE_CALORIES]  = profile.useAdaptiveCalories
        }
    }

    override suspend fun setUiMode(mode: UiMode) {
        dataStore.edit { it[Keys.UI_MODE] = mode.name }
    }

    override fun getUiMode(): Flow<UiMode> = dataStore.data.map { prefs ->
        UiMode.valueOf(prefs[Keys.UI_MODE] ?: UiMode.SIMPLE.name)
    }

    override fun getMacroTargets(): Flow<MacroTargets> = dataStore.data.map { prefs ->
        val calories = prefs[Keys.CALORIE_TARGET] ?: 2000
        MacroTargets(
            calories  = calories,
            proteinG  = prefs[Keys.MACRO_PROTEIN_G] ?: (calories * 0.30 / 4).toInt(),
            carbsG    = prefs[Keys.MACRO_CARBS_G]   ?: (calories * 0.45 / 4).toInt(),
            fatG      = prefs[Keys.MACRO_FAT_G]     ?: (calories * 0.25 / 9).toInt(),
        )
    }
}
