package com.nutricore.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.nutricore.app.presentation.screens.aiscan.AIScanScreen
import com.nutricore.app.presentation.screens.aiscan.AIScanConfirmScreen
import com.nutricore.app.presentation.screens.foodlog.FoodLogScreen
import com.nutricore.app.presentation.screens.home.HomeScreen
import com.nutricore.app.presentation.screens.progress.ProgressScreen
import com.nutricore.app.presentation.screens.settings.SettingsScreen

@Composable
fun NutriCoreNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(Screen.FoodLog.route) {
            FoodLogScreen(navController = navController)
        }

        composable(Screen.AIScan.route) {
            AIScanScreen(
                onNavigateToConfirm = { navController.navigate(Screen.AIScanConfirm.route) },
                onNavigateBack      = { navController.popBackStack() },
            )
        }

        composable(Screen.AIScanConfirm.route) {
            AIScanConfirmScreen(
                onConfirmed    = { navController.navigate(Screen.Home.route) { popUpTo(Screen.Home.route) } },
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable(Screen.Progress.route) {
            ProgressScreen(navController = navController)
        }

        composable(Screen.Settings.route) {
            SettingsScreen(navController = navController)
        }
    }
}
