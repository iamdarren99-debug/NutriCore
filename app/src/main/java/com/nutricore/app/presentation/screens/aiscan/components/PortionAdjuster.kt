package com.nutricore.app.presentation.screens.aiscan.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

private val commonUnits = listOf("g", "oz", "ml", "cup", "tbsp", "tsp", "piece", "serving")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortionAdjuster(
    portionSize: Float,
    portionUnit: String,
    onSizeChange: (Float) -> Unit,
    onUnitChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var unitMenuExpanded by remember { mutableStateOf(false) }
    var rawInput by remember(portionSize) { mutableStateOf(portionSize.toInt().toString()) }

    Row(
        modifier          = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Decrement
        FilledTonalIconButton(
            onClick  = {
                val next = (portionSize - 10f).coerceAtLeast(1f)
                onSizeChange(next)
            },
            modifier = Modifier.size(36.dp),
        ) { Icon(Icons.Filled.Remove, contentDescription = "Decrease") }

        // Text field
        OutlinedTextField(
            value        = rawInput,
            onValueChange = { v ->
                rawInput = v
                v.toFloatOrNull()?.let { onSizeChange(it) }
            },
            label        = { Text("Amount") },
            modifier     = Modifier.weight(1f),
            singleLine   = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        )

        // Increment
        FilledTonalIconButton(
            onClick  = { onSizeChange(portionSize + 10f) },
            modifier = Modifier.size(36.dp),
        ) { Icon(Icons.Filled.Add, contentDescription = "Increase") }

        // Unit dropdown
        ExposedDropdownMenuBox(
            expanded         = unitMenuExpanded,
            onExpandedChange = { unitMenuExpanded = it },
            modifier         = Modifier.width(90.dp),
        ) {
            OutlinedTextField(
                value        = portionUnit,
                onValueChange = {},
                readOnly     = true,
                label        = { Text("Unit") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = unitMenuExpanded) },
                modifier     = Modifier.menuAnchor(),
                singleLine   = true,
            )
            ExposedDropdownMenu(
                expanded         = unitMenuExpanded,
                onDismissRequest = { unitMenuExpanded = false },
            ) {
                commonUnits.forEach { unit ->
                    DropdownMenuItem(
                        text    = { Text(unit) },
                        onClick = { onUnitChange(unit); unitMenuExpanded = false },
                    )
                }
            }
        }
    }
}
