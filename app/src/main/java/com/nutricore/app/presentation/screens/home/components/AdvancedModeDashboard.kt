package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.nutricore.app.domain.model.DailyProgress
import com.nutricore.app.domain.model.Streak
import com.nutricore.app.domain.model.WeightTrend
import com.nutricore.app.presentation.navigation.Screen

@Composable
fun AdvancedModeDashboard(
    progress: DailyProgress,
    streak: Streak,
    weightTrend: WeightTrend?,
    onAddWater: (Int) -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Same core cards as Simple
        CalorieBudgetCard(
            consumed = progress.caloriesConsumed,
            target   = progress.calorieTarget.toFloat(),
            showAdaptiveLabel = true,
        )
        MacroRingsCard(
            macros        = progress.macros,
            macroTargets  = progress.macroTargets,
            showGrams     = true,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            WaterTrackerCard(
                totalMl  = progress.waterMl,
                goalMl   = progress.waterGoalMl,
                onAddWater = onAddWater,
                modifier = Modifier.weight(1f),
            )
            StreakCard(streak = streak, modifier = Modifier.weight(1f))
        }

        // Advanced-only panels
        MicronutrientPanel(
            entries = progress.entries,
        )
        BiometricCard(
            onNavigateToBiometric = { type ->
                navController.navigate(Screen.BiometricLog.createRoute(type))
            }
        )
        CorrelationCard()

        if (weightTrend != null && weightTrend.entries.isNotEmpty()) {
            WeightTrendCard(trend = weightTrend, showMovingAverage = true)
        }
    }
}
