package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CorrelationCard(modifier: Modifier = Modifier) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Insights, contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Correlations & Insights", style = MaterialTheme.typography.titleSmall)
            }

            // Placeholder insight rows — real data pulled from CorrelationViewModel once implemented
            listOf(
                "Log 7+ days to unlock sleep vs. energy insights",
                "Log 14+ days to unlock carbs vs. weight correlation",
                "Log 21+ days to unlock calorie adaptation trends",
            ).forEach { insight ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                    Text("•", modifier = Modifier.padding(end = 6.dp, top = 1.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(insight, style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
