package com.nutricore.app.presentation.screens.foodlog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.nutricore.app.domain.model.FoodEntry
import com.nutricore.app.domain.model.MealType
import com.nutricore.app.presentation.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoodLogScreen(
    navController: NavController,
    viewModel: FoodLogViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title   = { Text("Food Log") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.AIScan.route) }) {
                        Icon(Icons.Filled.CameraAlt, contentDescription = "Scan")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* TODO: open food search bottom sheet */ }) {
                Icon(Icons.Filled.Add, contentDescription = "Add food")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            // Search bar
            SearchBar(
                query         = state.searchQuery,
                onQueryChange = viewModel::search,
                onSearch      = viewModel::search,
                active        = state.isSearching,
                onActiveChange = { if (!it) viewModel.search("") },
                placeholder   = { Text("Search foods…") },
                leadingIcon   = { Icon(Icons.Filled.Search, null) },
                modifier      = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
            ) {
                state.searchResults.forEach { food ->
                    ListItem(
                        headlineContent    = { Text(food.foodName) },
                        supportingContent  = { Text("${food.nutrition.macros.calories.toInt()} kcal") },
                        trailingContent    = {
                            IconButton(onClick = { viewModel.logFood(food) }) {
                                Icon(Icons.Filled.Add, null)
                            }
                        }
                    )
                }
            }

            // Grouped by meal
            val entriesByMeal = state.dailyProgress?.entries
                ?.groupBy { it.mealType } ?: emptyMap()

            LazyColumn(
                modifier            = Modifier.weight(1f),
                contentPadding      = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                MealType.values().forEach { mealType ->
                    val entries = entriesByMeal[mealType] ?: emptyList()
                    item {
                        MealSectionHeader(
                            mealType = mealType,
                            entries  = entries,
                        )
                    }
                    items(entries, key = { it.id }) { entry ->
                        FoodEntryRow(
                            entry    = entry,
                            onDelete = { viewModel.deleteEntry(entry.id) },
                        )
                    }
                    item { Spacer(Modifier.height(4.dp)) }
                }
            }
        }
    }
}

@Composable
private fun MealSectionHeader(mealType: MealType, entries: List<FoodEntry>) {
    val totalCal = entries.sumOf { it.nutrition.macros.calories.toInt() }
    Row(
        modifier              = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically,
    ) {
        Text(mealType.name.lowercase().replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.titleSmall)
        if (totalCal > 0) Text("$totalCal kcal", style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Divider()
}

@Composable
private fun FoodEntryRow(entry: FoodEntry, onDelete: () -> Unit) {
    ListItem(
        headlineContent   = { Text(entry.foodName, fontWeight = FontWeight.Medium) },
        supportingContent = {
            Text("${entry.portionSize.toInt()} ${entry.portionUnit}  ·  " +
                 "P ${entry.nutrition.macros.proteinG.toInt()}g  " +
                 "C ${entry.nutrition.macros.carbsG.toInt()}g  " +
                 "F ${entry.nutrition.macros.fatG.toInt()}g")
        },
        trailingContent   = {
            Column(horizontalAlignment = Alignment.End) {
                Text("${entry.nutrition.macros.calories.toInt()} kcal",
                    style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                IconButton(onClick = onDelete, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Filled.Delete, contentDescription = "Delete",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    )
}
