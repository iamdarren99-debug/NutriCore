package com.nutricore.app.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.nutricore.app.domain.model.ActivityLevel
import com.nutricore.app.domain.model.DietaryGoal
import com.nutricore.app.domain.model.UiMode
import com.nutricore.app.presentation.screens.settings.components.ModeSelector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val profile by viewModel.profile.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Settings") }) }
    ) { padding ->
        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Spacer(Modifier.height(4.dp))

            // — Experience mode —
            SettingsSectionHeader("Experience")
            ModeSelector(
                currentMode = profile.uiMode,
                onModeSelect = viewModel::setUiMode,
            )

            // — Goals —
            SettingsSectionHeader("Daily Goals")
            CalorieTargetRow(
                current   = profile.dailyCalorieTarget,
                onChange  = viewModel::updateCalorieTarget,
            )
            SettingsToggleRow(
                title     = "Adaptive calorie target",
                subtitle  = "Adjust goal based on activity & TDEE",
                icon      = Icons.Filled.AutoAwesome,
                checked   = profile.useAdaptiveCalories,
                onToggle  = viewModel::updateAdaptiveCalories,
            )

            // — Profile —
            SettingsSectionHeader("Profile")
            SettingsNavRow(title = "Body metrics",   subtitle = "Height, weight, age", icon = Icons.Filled.Person)
            SettingsNavRow(title = "Activity level",  subtitle = profile.activityLevel.name.lowercase(), icon = Icons.Filled.DirectionsRun)
            SettingsNavRow(title = "Dietary goal",    subtitle = profile.dietaryGoal.name.lowercase(), icon = Icons.Filled.Flag)

            // — Data —
            SettingsSectionHeader("Data & Privacy")
            SettingsNavRow(title = "Export data",    subtitle = "CSV / JSON / PDF", icon = Icons.Filled.FileDownload)
            SettingsNavRow(title = "Connected apps", subtitle = "Sync health data", icon = Icons.Filled.Sync)

            // — App —
            SettingsSectionHeader("App")
            SettingsNavRow(title = "Notifications",  subtitle = "Logging reminders", icon = Icons.Filled.Notifications)
            SettingsNavRow(title = "About",           subtitle = "NutriCore v0.1.0",  icon = Icons.Filled.Info)

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SettingsSectionHeader(title: String) {
    Text(
        text     = title.uppercase(),
        style    = MaterialTheme.typography.labelSmall,
        color    = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 16.dp, bottom = 4.dp),
    )
}

@Composable
private fun SettingsNavRow(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    ListItem(
        headlineContent   = { Text(title) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall) },
        leadingContent    = { Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant) },
        trailingContent   = { Icon(Icons.Filled.ChevronRight, contentDescription = null) },
        modifier          = Modifier.fillMaxWidth(),
    )
    Divider(modifier = Modifier.padding(start = 56.dp))
}

@Composable
private fun SettingsToggleRow(
    title: String, subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    checked: Boolean, onToggle: (Boolean) -> Unit,
) {
    ListItem(
        headlineContent   = { Text(title) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall) },
        leadingContent    = { Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant) },
        trailingContent   = { Switch(checked = checked, onCheckedChange = onToggle) },
    )
    Divider(modifier = Modifier.padding(start = 56.dp))
}

@Composable
private fun CalorieTargetRow(current: Int, onChange: (Int) -> Unit) {
    var showDialog by remember { mutableStateOf(false) }
    var input by remember(current) { mutableStateOf(current.toString()) }

    ListItem(
        headlineContent   = { Text("Daily calorie target") },
        supportingContent = { Text("$current kcal") },
        leadingContent    = { Icon(Icons.Filled.LocalFireDepartment, null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant) },
        trailingContent   = {
            TextButton(onClick = { showDialog = true }) { Text("Edit") }
        }
    )
    Divider(modifier = Modifier.padding(start = 56.dp))

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title   = { Text("Daily Calorie Target") },
            text    = {
                OutlinedTextField(
                    value        = input,
                    onValueChange = { input = it },
                    label        = { Text("kcal") },
                    singleLine   = true,
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    input.toIntOrNull()?.let { onChange(it) }
                    showDialog = false
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) { Text("Cancel") }
            }
        )
    }
}
