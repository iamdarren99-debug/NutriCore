package com.nutricore.app.presentation.screens.home.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.MacroNutrients
import com.nutricore.app.domain.model.MacroTargets
import com.nutricore.app.presentation.theme.*

@Composable
fun MacroRingsCard(
    macros: MacroNutrients,
    macroTargets: MacroTargets,
    showGrams: Boolean = false,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier                = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement   = Arrangement.SpaceEvenly,
            verticalAlignment       = Alignment.CenterVertically,
        ) {
            MacroRing(
                label       = "Protein",
                current     = macros.proteinG,
                target      = macroTargets.proteinG.toFloat(),
                color       = ProteinColor,
                unit        = "g",
                showGrams   = showGrams,
            )
            MacroRing(
                label       = "Carbs",
                current     = macros.carbsG,
                target      = macroTargets.carbsG.toFloat(),
                color       = CarbColor,
                unit        = "g",
                showGrams   = showGrams,
            )
            MacroRing(
                label       = "Fat",
                current     = macros.fatG,
                target      = macroTargets.fatG.toFloat(),
                color       = FatColor,
                unit        = "g",
                showGrams   = showGrams,
            )
        }
    }
}

@Composable
private fun MacroRing(
    label: String,
    current: Float,
    target: Float,
    color: Color,
    unit: String,
    showGrams: Boolean,
    modifier: Modifier = Modifier,
) {
    val fraction by animateFloatAsState(
        targetValue   = if (target > 0) (current / target).coerceIn(0f, 1f) else 0f,
        animationSpec = tween(700),
        label         = "macro_$label",
    )
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier              = modifier,
        horizontalAlignment   = Alignment.CenterHorizontally,
        verticalArrangement   = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .drawBehind {
                    val stroke = 7.dp.toPx()
                    val inset  = stroke / 2
                    drawArc(color = trackColor, startAngle = -90f, sweepAngle = 360f,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = Size(size.width - stroke, size.height - stroke),
                        style = Stroke(stroke, cap = StrokeCap.Round))
                    drawArc(color = color, startAngle = -90f, sweepAngle = 360f * fraction,
                        useCenter = false,
                        topLeft = Offset(inset, inset),
                        size = Size(size.width - stroke, size.height - stroke),
                        style = Stroke(stroke, cap = StrokeCap.Round))
                },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text  = "${(fraction * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            )
        }
        Text(label, style = MaterialTheme.typography.labelSmall)
        if (showGrams) {
            Text(
                text  = "${current.toInt()}/${target.toInt()}$unit",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
