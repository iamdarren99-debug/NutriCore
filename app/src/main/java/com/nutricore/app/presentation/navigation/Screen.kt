package com.nutricore.app.presentation.navigation

sealed class Screen(val route: String) {
    object Home     : Screen("home")
    object FoodLog  : Screen("food_log")
    object AIScan   : Screen("ai_scan")
    object Progress : Screen("progress")
    object Settings : Screen("settings")

    // Nested routes
    object FoodSearch     : Screen("food_search")
    object FoodDetail     : Screen("food_detail/{foodId}") {
        fun createRoute(foodId: Long) = "food_detail/$foodId"
    }
    object AIScanConfirm  : Screen("ai_scan_confirm")
    object BiometricLog   : Screen("biometric_log/{type}") {
        fun createRoute(type: String) = "biometric_log/$type"
    }
    object ExportData     : Screen("export_data")
    object Onboarding     : Screen("onboarding")
}

val bottomNavItems = listOf(Screen.Home, Screen.FoodLog, Screen.AIScan, Screen.Progress, Screen.Settings)
