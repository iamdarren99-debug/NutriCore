package com.nutricore.app.presentation.screens.aiscan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.nutricore.app.domain.model.ConfidenceTier
import com.nutricore.app.domain.model.MealType
import com.nutricore.app.presentation.screens.aiscan.components.ConfidenceIndicator
import com.nutricore.app.presentation.screens.aiscan.components.PortionAdjuster

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIScanConfirmScreen(
    onConfirmed: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: AIScanViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val review = state as? AIScanState.Review

    LaunchedEffect(state) {
        if (state is AIScanState.Success) onConfirmed()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Review Meal") },
                navigationIcon = {
                    IconButton(onClick = { viewModel.retake(); onNavigateBack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Retake")
                    }
                }
            )
        },
        floatingActionButton = {
            if (review != null) {
                ExtendedFloatingActionButton(
                    onClick  = viewModel::confirmAndSave,
                    icon     = { Icon(Icons.Filled.Check, contentDescription = null) },
                    text     = { Text("Save Meal") },
                )
            }
        }
    ) { padding ->
        if (state is AIScanState.Saving) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        review ?: return@Scaffold

        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Spacer(Modifier.height(4.dp))

            // Meal type selector
            MealTypePicker(
                selected = viewModel.selectedMealType,
                onSelect = { viewModel.selectedMealType = it },
            )

            // Overall confidence banner
            ConfidenceIndicator(confidence = review.scanResult.overallConfidence)

            Text("Detected Items", style = MaterialTheme.typography.titleMedium)

            review.editedItems.forEachIndexed { index, item ->
                DetectedItemCard(
                    item         = item,
                    onNameChange = { viewModel.updateItemName(index, it) },
                    onPortionChange = { viewModel.updateItemPortion(index, it) },
                    onUnitChange = { viewModel.updateItemUnit(index, it) },
                    onToggle     = { viewModel.toggleItemIncluded(index) },
                )
            }

            if (review.editedItems.isEmpty()) {
                Text("No items detected. Try retaking the photo.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 24.dp))
            }

            Spacer(Modifier.height(80.dp)) // FAB clearance
        }
    }
}

@Composable
private fun MealTypePicker(selected: MealType, onSelect: (MealType) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        MealType.values().forEach { type ->
            FilterChip(
                selected = type == selected,
                onClick  = { onSelect(type) },
                label    = { Text(type.name.lowercase().replaceFirstChar { it.uppercase() }) },
            )
        }
    }
}

@Composable
private fun DetectedItemCard(
    item: EditableDetectedItem,
    onNameChange: (String) -> Unit,
    onPortionChange: (Float) -> Unit,
    onUnitChange: (String) -> Unit,
    onToggle: () -> Unit,
) {
    val confidenceTier = ConfidenceTier.fromScore(item.original.confidence)

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors   = if (!item.isIncluded)
            CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        else CardDefaults.elevatedCardColors(),
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                ConfidenceIndicator(
                    confidence = item.original.confidence,
                    compact    = true,
                    modifier   = Modifier.weight(1f),
                )
                Switch(checked = item.isIncluded, onCheckedChange = { onToggle() })
            }

            if (item.isIncluded) {
                OutlinedTextField(
                    value        = item.editedName,
                    onValueChange = onNameChange,
                    label        = { Text("Food name") },
                    modifier     = Modifier.fillMaxWidth(),
                    singleLine   = true,
                )

                PortionAdjuster(
                    portionSize  = item.editedPortionSize,
                    portionUnit  = item.editedPortionUnit,
                    onSizeChange = onPortionChange,
                    onUnitChange = onUnitChange,
                )

                // Estimated nutrition summary
                val macros = item.original.nutrition.macros
                Text(
                    "${macros.calories.toInt()} kcal  ·  " +
                    "P ${macros.proteinG.toInt()}g  ·  " +
                    "C ${macros.carbsG.toInt()}g  ·  " +
                    "F ${macros.fatG.toInt()}g",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                if (item.original.alternatives.isNotEmpty()) {
                    Text(
                        "Not right? Try: ${item.original.alternatives.take(3).joinToString(", ")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
            }
        }
    }
}
