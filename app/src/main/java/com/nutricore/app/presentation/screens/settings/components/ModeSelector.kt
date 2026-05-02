package com.nutricore.app.presentation.screens.settings.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.UiMode

@Composable
fun ModeSelector(
    currentMode: UiMode,
    onModeSelect: (UiMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier              = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ModeTile(
            title       = "Simple",
            description = "Calorie budget, macros, water, streaks",
            icon        = Icons.Filled.Dashboard,
            selected    = currentMode == UiMode.SIMPLE,
            onClick     = { onModeSelect(UiMode.SIMPLE) },
            modifier    = Modifier.weight(1f),
        )
        ModeTile(
            title       = "Advanced",
            description = "Micros, correlations, biometrics, exports",
            icon        = Icons.Filled.Science,
            selected    = currentMode == UiMode.ADVANCED,
            onClick     = { onModeSelect(UiMode.ADVANCED) },
            modifier    = Modifier.weight(1f),
        )
    }
}

@Composable
private fun ModeTile(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor = if (selected) MaterialTheme.colorScheme.primary
                      else MaterialTheme.colorScheme.outline

    OutlinedCard(
        onClick  = onClick,
        modifier = modifier,
        border   = BorderStroke(width = if (selected) 2.dp else 1.dp, color = borderColor),
        colors   = if (selected)
            CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        else CardDefaults.outlinedCardColors(),
    ) {
        Column(
            modifier            = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(icon, contentDescription = null,
                tint     = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(22.dp))
            Text(title, style = MaterialTheme.typography.titleSmall,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
            Text(description, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
