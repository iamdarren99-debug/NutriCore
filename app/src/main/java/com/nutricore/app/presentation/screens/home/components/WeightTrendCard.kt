package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingFlat
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.WeightTrend
import com.nutricore.app.presentation.theme.StatusDeficient
import com.nutricore.app.presentation.theme.StatusLow
import com.nutricore.app.presentation.theme.StatusOptimal
import kotlin.math.abs

@Composable
fun WeightTrendCard(
    trend: WeightTrend,
    showMovingAverage: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val latest   = trend.entries.lastOrNull()?.weightKg
    val change   = trend.weeklyChangeKg
    val changeAbs = change?.let { abs(it) }

    val (trendIcon, trendColor) = when {
        change == null || changeAbs!! < 0.1f -> Icons.Filled.TrendingFlat to MaterialTheme.colorScheme.onSurfaceVariant
        change < 0                           -> Icons.Filled.TrendingDown to StatusOptimal
        else                                 -> Icons.Filled.TrendingUp   to StatusDeficient
    }

    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier              = Modifier.fillMaxWidth(),
            ) {
                Text("Weight", style = MaterialTheme.typography.titleSmall)
                if (change != null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(trendIcon, contentDescription = null, tint = trendColor, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text  = "${if (change > 0) "+" else ""}${"%.1f".format(change)} kg/wk",
                            style = MaterialTheme.typography.bodySmall,
                            color = trendColor,
                        )
                    }
                }
            }

            if (latest != null) {
                Text(
                    text  = "${"%.1f".format(latest)} kg",
                    style = MaterialTheme.typography.headlineMedium,
                )
            }

            // TODO: replace with Vico chart once data layer is wired
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (showMovingAverage) 120.dp else 80.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    "[ Weight chart — Vico CartesianChartHost ]",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
