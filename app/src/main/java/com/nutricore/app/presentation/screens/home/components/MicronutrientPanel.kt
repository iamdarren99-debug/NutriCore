package com.nutricore.app.presentation.screens.home.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.nutricore.app.domain.model.*
import com.nutricore.app.presentation.theme.*

@Composable
fun MicronutrientPanel(
    entries: List<FoodEntry>,
    modifier: Modifier = Modifier,
) {
    val totals = entries.fold(MicroNutrients()) { acc, e ->
        with(e.nutrition.micros) {
            acc.copy(
                vitaminC_mg  = acc.vitaminC_mg + vitaminC_mg,
                vitaminD_mcg = acc.vitaminD_mcg + vitaminD_mcg,
                calcium_mg   = acc.calcium_mg + calcium_mg,
                iron_mg      = acc.iron_mg + iron_mg,
                sodium_mg    = acc.sodium_mg + sodium_mg,
                potassium_mg = acc.potassium_mg + potassium_mg,
            )
        }
    }

    val statuses = listOf(
        MicronutrientStatus("Vitamin C",  totals.vitaminC_mg,  90f,   "mg"),
        MicronutrientStatus("Vitamin D",  totals.vitaminD_mcg, 20f,   "mcg"),
        MicronutrientStatus("Calcium",    totals.calcium_mg,   1000f, "mg"),
        MicronutrientStatus("Iron",       totals.iron_mg,      18f,   "mg"),
        MicronutrientStatus("Sodium",     totals.sodium_mg,    2300f, "mg"),
        MicronutrientStatus("Potassium",  totals.potassium_mg, 3500f, "mg"),
    )

    ElevatedCard(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Micronutrients", style = MaterialTheme.typography.titleSmall)
            statuses.forEach { status ->
                MicronutrientRow(status = status)
            }
        }
    }
}

@Composable
private fun MicronutrientRow(status: MicronutrientStatus) {
    val barColor = when (status.status) {
        NutrientStatus.OPTIMAL   -> StatusOptimal
        NutrientStatus.LOW       -> StatusLow
        NutrientStatus.DEFICIENT -> StatusDeficient
        NutrientStatus.EXCESS    -> StatusExcess
    }

    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically,
        ) {
            Text(status.nutrientName, style = MaterialTheme.typography.bodySmall)
            Text(
                "${"%.0f".format(status.currentAmount)}/${status.targetAmount.toInt()} ${status.unit}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        LinearProgressIndicator(
            progress   = { (status.percentage / 100f).coerceIn(0f, 1f) },
            modifier   = Modifier.fillMaxWidth().height(5.dp),
            color      = barColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )
    }
}
