package com.nutricore.app.presentation.screens.aiscan.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.ConfidenceTier
import com.nutricore.app.presentation.theme.ConfidenceHigh
import com.nutricore.app.presentation.theme.ConfidenceLow
import com.nutricore.app.presentation.theme.ConfidenceMedium

@Composable
fun ConfidenceIndicator(
    confidence: Float,
    compact: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val tier = ConfidenceTier.fromScore(confidence)
    val (icon, color) = when {
        confidence >= 0.85f -> Icons.Filled.CheckCircle to ConfidenceHigh
        confidence >= 0.60f -> Icons.Filled.Warning     to ConfidenceMedium
        else                -> Icons.Filled.Error        to ConfidenceLow
    }
    val pct = (confidence * 100).toInt()

    if (compact) {
        Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(4.dp))
            Text("$pct% confident", style = MaterialTheme.typography.labelSmall, color = color)
        }
    } else {
        Surface(
            color        = color.copy(alpha = 0.12f),
            shape        = MaterialTheme.shapes.small,
            modifier     = modifier.fillMaxWidth(),
        ) {
            Row(
                modifier          = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(tier.label, style = MaterialTheme.typography.labelMedium, color = color)
                    if (confidence < 0.60f) {
                        Text("Please review and correct items below.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("$pct%", style = MaterialTheme.typography.titleSmall, color = color)
            }
        }
    }
}
