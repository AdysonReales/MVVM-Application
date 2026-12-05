package com.uilover.project290.ui.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShowChart

enum class AppDestination (
    val route: kotlin.String,
    val label: String,
    val icon: ImageVector
) {
    Dashboard(
        route = "dashboard",
        label = "Dashboard",
        icon = Icons.Default.Dashboard
    ),

    Analytics(
        route = "analytics",
        label = "Analytics",
        icon = Icons.Default.ShowChart
    ),
    Settings(
        route = "settings",
        label = "Settings",
        icon = Icons.Default.Settings
    ),
    AddExpense(
        route = "add_expense",
        label = "Add Transaction",
        icon = Icons.Default.Add
    );

    companion object {
        val bottomNavItems: List<AppDestination> = listOf(Dashboard, Analytics, Settings)
    }

}