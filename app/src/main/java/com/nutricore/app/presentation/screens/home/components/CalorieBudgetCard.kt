package com.nutricore.app.presentation.screens.home.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nutricore.app.presentation.theme.StatusDeficient
import kotlin.math.min

@Composable
fun CalorieBudgetCard(
    consumed: Float,
    target: Float,
    showAdaptiveLabel: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val remaining = (target - consumed).coerceAtLeast(0f)
    val fraction  = (consumed / target).coerceIn(0f, 1f)
    val isOver    = consumed > target

    val animatedFraction by animateFloatAsState(
        targetValue  = fraction,
        animationSpec = tween(durationMillis = 800),
        label        = "calorie_arc",
    )

    val arcColor  = if (isOver) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            // Arc dial
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .drawBehind {
                        val stroke = 10.dp.toPx()
                        val inset  = stroke / 2
                        drawArc(
                            color      = trackColor,
                            startAngle = 135f,
                            sweepAngle = 270f,
                            useCenter  = false,
                            topLeft    = Offset(inset, inset),
                            size       = Size(size.width - stroke, size.height - stroke),
                            style      = Stroke(stroke, cap = StrokeCap.Round),
                        )
                        drawArc(
                            color      = arcColor,
                            startAngle = 135f,
                            sweepAngle = 270f * animatedFraction,
                            useCenter  = false,
                            topLeft    = Offset(inset, inset),
                            size       = Size(size.width - stroke, size.height - stroke),
                            style      = Stroke(stroke, cap = StrokeCap.Round),
                        )
                    },
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text  = consumed.toInt().toString(),
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    )
                    Text("eaten", style = MaterialTheme.typography.labelSmall)
                }
            }

            // Stats column
            Column(
                modifier            = Modifier.weight(1f).padding(start = 20.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                if (showAdaptiveLabel) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null,
                            modifier = Modifier.size(14.dp),
                            tint     = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.width(4.dp))
                        Text("Adaptive target", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary)
                    }
                }
                CalorieStat(label = "Goal",      value = target.toInt().toString())
                CalorieStat(label = "Remaining", value = if (isOver) "Over!" else remaining.toInt().toString(),
                    valueColor = if (isOver) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface)
                CalorieStat(label = "Burned",    value = "—")
            }
        }
    }
}

@Composable
private fun CalorieStat(label: String, value: String, valueColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold), color = valueColor)
    }
}
