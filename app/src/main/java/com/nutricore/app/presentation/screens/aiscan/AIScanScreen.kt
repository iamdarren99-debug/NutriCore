package com.nutricore.app.presentation.screens.aiscan

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

// CameraX preview composable lives here; full integration is a TODO
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIScanScreen(
    onNavigateToConfirm: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: AIScanViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state) {
        if (state is AIScanState.Review) onNavigateToConfirm()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Scan Meal") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier         = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.Center,
        ) {
            when (state) {
                is AIScanState.Idle -> CameraPreviewPlaceholder(
                    onCapture = { uri -> viewModel.onImageCaptured(uri) }
                )
                is AIScanState.Analyzing -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(12.dp))
                    Text("Analyzing your meal…", style = MaterialTheme.typography.bodyMedium)
                }
                is AIScanState.Error -> {
                    val msg = (state as AIScanState.Error).message
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Could not analyze image", style = MaterialTheme.typography.titleMedium)
                        Text(msg, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(8.dp))
                        Button(onClick = viewModel::retake) { Text("Try Again") }
                    }
                }
                else -> { /* navigated away */ }
            }
        }
    }
}

@Composable
private fun CameraPreviewPlaceholder(onCapture: (String) -> Unit) {
    // TODO: replace with CameraX PreviewView via AndroidView
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier            = Modifier.padding(32.dp),
    ) {
        Text("[ Camera Preview ]", style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Point your camera at a meal and tap the button below.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Button(onClick = { onCapture("stub://placeholder") }) {
            Text("Capture (Stub)")
        }
    }
}
