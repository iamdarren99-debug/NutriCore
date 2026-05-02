package com.nutricore.app.presentation.screens.home

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.nutricore.app.domain.model.UiMode
import com.nutricore.app.presentation.screens.home.components.AdvancedModeDashboard
import com.nutricore.app.presentation.screens.home.components.SimpleModeDashboard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("NutriCore") },
                actions = {
                    ModeSwitchChip(
                        mode      = state.uiMode,
                        onToggle  = viewModel::toggleUiMode,
                    )
                    Spacer(Modifier.width(8.dp))
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        val progress = state.dailyProgress ?: return@Scaffold

        AnimatedContent(
            targetState  = state.uiMode,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            label        = "mode_transition",
        ) { mode ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                when (mode) {
                    UiMode.SIMPLE -> SimpleModeDashboard(
                        progress    = progress,
                        streak      = state.streak,
                        weightTrend = state.weightTrend,
                        onAddWater  = viewModel::addWater,
                    )
                    UiMode.ADVANCED -> AdvancedModeDashboard(
                        progress    = progress,
                        streak      = state.streak,
                        weightTrend = state.weightTrend,
                        onAddWater  = viewModel::addWater,
                        navController = navController,
                    )
                }
            }
        }
    }
}

@Composable
private fun ModeSwitchChip(mode: UiMode, onToggle: () -> Unit) {
    FilterChip(
        selected = mode == UiMode.ADVANCED,
        onClick  = onToggle,
        label    = { Text(if (mode == UiMode.SIMPLE) "Simple" else "Advanced") },
        leadingIcon = { Icon(Icons.Filled.Tune, contentDescription = null, modifier = Modifier.size(16.dp)) },
    )
}
