package com.nutricore.app.domain.usecase

import com.nutricore.app.domain.model.WeightTrend
import com.nutricore.app.domain.repository.WeightRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetWeightTrendUseCase @Inject constructor(
    private val weightRepository: WeightRepository,
) {
    operator fun invoke(days: Int = 90): Flow<WeightTrend> =
        weightRepository.getWeightEntries(days).map { entries ->
            val sorted = entries.sortedBy { it.recordedAt }
            val weeklyChange = if (sorted.size >= 7) {
                sorted.last().weightKg - sorted[sorted.size - 7].weightKg
            } else null

            WeightTrend(
                entries         = sorted,
                weeklyChangeKg  = weeklyChange,
            )
        }
}
