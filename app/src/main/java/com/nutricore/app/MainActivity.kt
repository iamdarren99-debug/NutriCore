package com.nutricore.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.nutricore.app.presentation.components.NutriCoreBottomBar
import com.nutricore.app.presentation.navigation.NutriCoreNavGraph
import com.nutricore.app.presentation.theme.NutriCoreTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NutriCoreTheme {
                NutriCoreRoot()
            }
        }
    }
}

@Composable
private fun NutriCoreRoot() {
    val navController = rememberNavController()

    Scaffold(
        modifier      = Modifier.fillMaxSize(),
        bottomBar     = { NutriCoreBottomBar(navController = navController) },
    ) { innerPadding ->
        NutriCoreNavGraph(
            navController = navController,
        )
    }
}
