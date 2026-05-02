package com.nutricore.app.presentation.screens.progress

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.nutricore.app.presentation.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    navController: NavController,
    viewModel: ProgressViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title   = { Text("Progress") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.ExportData.route) }) {
                        Icon(Icons.Filled.FileDownload, contentDescription = "Export")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Spacer(Modifier.height(4.dp))

            // Period selector chips
            PeriodSelector(selected = state.selectedPeriod, onSelect = viewModel::setPeriod)

            // Weight trend chart placeholder
            ProgressChartCard(title = "Weight Trend") {
                Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                    Text("[ Vico CartesianChartHost — Weight ]",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp))
                }
            }

            // Calorie trend chart placeholder
            ProgressChartCard(title = "Calories vs. Target") {
                Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                    Text("[ Vico CartesianChartHost — Calories ]",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp))
                }
            }

            // Macro average summary
            ProgressChartCard(title = "Average Macros") {
                Box(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                    Text("[ Stacked bar or pie chart ]",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp))
                }
            }

            // Show micronutrient summary only in Advanced mode
            if (state.showAdvancedCharts) {
                ProgressChartCard(title = "Micronutrient Averages") {
                    Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                        Text("[ Micronutrient bar chart ]",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp))
                    }
                }
                ProgressChartCard(title = "Correlation Explorer") {
                    Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                        Text("[ Scatter plot — select X/Y axes ]",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ProgressChartCard(title: String, content: @Composable () -> Unit) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun PeriodSelector(selected: ProgressPeriod, onSelect: (ProgressPeriod) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ProgressPeriod.values().forEach { period ->
            FilterChip(
                selected = period == selected,
                onClick  = { onSelect(period) },
                label    = { Text(period.label) },
            )
        }
    }
}
