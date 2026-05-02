package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.DailyProgress
import com.nutricore.app.domain.model.Streak
import com.nutricore.app.domain.model.WeightTrend

@Composable
fun SimpleModeDashboard(
    progress: DailyProgress,
    streak: Streak,
    weightTrend: WeightTrend?,
    onAddWater: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        CalorieBudgetCard(
            consumed = progress.caloriesConsumed,
            target   = progress.calorieTarget.toFloat(),
        )
        MacroRingsCard(
            macros        = progress.macros,
            macroTargets  = progress.macroTargets,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            WaterTrackerCard(
                totalMl  = progress.waterMl,
                goalMl   = progress.waterGoalMl,
                onAddWater = onAddWater,
                modifier = Modifier.weight(1f),
            )
            StreakCard(
                streak   = streak,
                modifier = Modifier.weight(1f),
            )
        }
        if (weightTrend != null && weightTrend.entries.isNotEmpty()) {
            WeightTrendCard(trend = weightTrend)
        }
    }
}
