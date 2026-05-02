package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.Streak

@Composable
fun StreakCard(streak: Streak, modifier: Modifier = Modifier) {
    val isActive = streak.currentDays > 0
    val flameColor = if (isActive) Color(0xFFFF6D00) else MaterialTheme.colorScheme.onSurfaceVariant

    ElevatedCard(modifier = modifier) {
        Column(
            modifier             = Modifier.padding(14.dp),
            verticalArrangement  = Arrangement.spacedBy(6.dp),
            horizontalAlignment  = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector      = Icons.Filled.LocalFireDepartment,
                contentDescription = "Streak",
                tint             = flameColor,
                modifier         = Modifier.size(28.dp),
            )
            Text(
                text  = "${streak.currentDays}",
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = flameColor,
            )
            Text("day streak", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Divider(modifier = Modifier.padding(vertical = 2.dp))
            Text("Best: ${streak.longestDays}d", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
