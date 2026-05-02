package com.nutricore.app.domain.usecase

import com.nutricore.app.domain.model.DailyProgress
import com.nutricore.app.domain.model.MacroNutrients
import com.nutricore.app.domain.repository.FoodRepository
import com.nutricore.app.domain.repository.UserRepository
import com.nutricore.app.domain.repository.WaterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate
import javax.inject.Inject

class GetDailyProgressUseCase @Inject constructor(
    private val foodRepository: FoodRepository,
    private val waterRepository: WaterRepository,
    private val userRepository: UserRepository,
) {
    operator fun invoke(date: LocalDate = LocalDate.now()): Flow<DailyProgress> =
        combine(
            foodRepository.getEntriesForDate(date),
            waterRepository.getTotalForDate(date),
            userRepository.getUserProfile(),
            userRepository.getMacroTargets(),
        ) { entries, waterMl, profile, macroTargets ->
            val totalMacros = entries.fold(MacroNutrients()) { acc, entry ->
                acc.copy(
                    calories = acc.calories + entry.nutrition.macros.calories,
                    proteinG = acc.proteinG + entry.nutrition.macros.proteinG,
                    carbsG   = acc.carbsG + entry.nutrition.macros.carbsG,
                    fatG     = acc.fatG + entry.nutrition.macros.fatG,
                    fiberG   = acc.fiberG + entry.nutrition.macros.fiberG,
                )
            }
            DailyProgress(
                date            = date,
                caloriesConsumed = totalMacros.calories,
                calorieTarget   = profile.dailyCalorieTarget,
                macros          = totalMacros,
                macroTargets    = macroTargets,
                waterMl         = waterMl,
                waterGoalMl     = 2500,
                entries         = entries,
            )
        }
}
