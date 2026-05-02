package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private val quickAddOptions = listOf(150, 250, 350, 500)

@Composable
fun WaterTrackerCard(
    totalMl: Int,
    goalMl: Int,
    onAddWater: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(modifier = modifier) {
        Column(
            modifier             = Modifier.padding(14.dp),
            verticalArrangement  = Arrangement.spacedBy(8.dp),
            horizontalAlignment  = Alignment.CenterHorizontally,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.WaterDrop, contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Water", style = MaterialTheme.typography.titleSmall)
            }

            Text(
                text  = "${totalMl}ml",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text("of ${goalMl}ml", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)

            LinearProgressIndicator(
                progress          = { (totalMl.toFloat() / goalMl).coerceIn(0f, 1f) },
                modifier          = Modifier.fillMaxWidth(),
                trackColor        = MaterialTheme.colorScheme.surfaceVariant,
            )

            // Quick-add chips
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                quickAddOptions.forEach { ml ->
                    AssistChip(
                        onClick  = { onAddWater(ml) },
                        label    = { Text("+${ml}ml", style = MaterialTheme.typography.labelSmall) },
                        modifier = Modifier.height(28.dp),
                    )
                }
            }
        }
    }
}
