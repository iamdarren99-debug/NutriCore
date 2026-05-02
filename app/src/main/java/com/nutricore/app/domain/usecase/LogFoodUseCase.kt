package com.nutricore.app.domain.usecase

import com.nutricore.app.domain.model.FoodEntry
import com.nutricore.app.domain.repository.FoodRepository
import com.nutricore.app.domain.repository.StreakRepository
import java.time.LocalDate
import javax.inject.Inject

class LogFoodUseCase @Inject constructor(
    private val foodRepository: FoodRepository,
    private val streakRepository: StreakRepository,
) {
    suspend operator fun invoke(entry: FoodEntry): Long {
        val id = foodRepository.insertEntry(entry)
        streakRepository.recordLogDay(LocalDate.now())
        return id
    }
}
