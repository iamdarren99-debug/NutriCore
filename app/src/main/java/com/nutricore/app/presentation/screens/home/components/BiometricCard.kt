package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.BiometricType

private data class BiometricTile(val type: BiometricType, val icon: ImageVector, val placeholder: String)

private val tiles = listOf(
    BiometricTile(BiometricType.BLOOD_GLUCOSE, Icons.Filled.Bloodtype,    "— mg/dL"),
    BiometricTile(BiometricType.KETONES,       Icons.Filled.Science,      "— mmol/L"),
    BiometricTile(BiometricType.SLEEP_HOURS,   Icons.Filled.Bedtime,      "— hrs"),
    BiometricTile(BiometricType.STEPS,         Icons.Filled.DirectionsWalk, "—"),
)

@Composable
fun BiometricCard(
    onNavigateToBiometric: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Biometrics", style = MaterialTheme.typography.titleSmall)
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                tiles.forEach { tile ->
                    BiometricTileView(
                        tile     = tile,
                        onClick  = { onNavigateToBiometric(tile.type.name) },
                    )
                }
            }
        }
    }
}

@Composable
private fun BiometricTileView(tile: BiometricTile, onClick: () -> Unit) {
    Column(
        modifier            = Modifier.clickable(onClick = onClick).padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(tile.icon, contentDescription = tile.type.label,
            tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(24.dp))
        Text(tile.type.label, style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(tile.placeholder, style = MaterialTheme.typography.bodySmall)
    }
}
