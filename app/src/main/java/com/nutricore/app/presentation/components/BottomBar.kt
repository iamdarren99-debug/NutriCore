package com.nutricore.app.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.nutricore.app.presentation.navigation.Screen

private data class BottomNavItem(
    val screen: Screen,
    val icon: ImageVector,
    val label: String,
)

private val navItems = listOf(
    BottomNavItem(Screen.Home,     Icons.Filled.Home,        "Home"),
    BottomNavItem(Screen.FoodLog,  Icons.Filled.MenuBook,    "Log"),
    BottomNavItem(Screen.AIScan,   Icons.Filled.CameraAlt,   "Scan"),
    BottomNavItem(Screen.Progress, Icons.Filled.BarChart,    "Progress"),
    BottomNavItem(Screen.Settings, Icons.Filled.Settings,    "Settings"),
)

@Composable
fun NutriCoreBottomBar(navController: NavController) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    NavigationBar {
        navItems.forEach { item ->
            NavigationBarItem(
                icon     = { Icon(item.icon, contentDescription = item.label) },
                label    = { Text(item.label) },
                selected = currentRoute == item.screen.route,
                onClick  = {
                    if (currentRoute != item.screen.route) {
                        navController.navigate(item.screen.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState    = true
                        }
                    }
                }
            )
        }
    }
}
