package com.uilover.project290.ui.navigation

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.uilover.project290.ui.addexpense.AddExpenseScreen
import com.uilover.project290.ui.dashboard.DashboardScreen
import com.uilover.project290.ui.theme.Primary

@Composable
fun FinancialClarityApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: AppDestination.Dashboard.route

    val bottomNavRoutes = AppDestination.bottomNavItems.map { it.route }.toSet()
    val showBottomBar = currentRoute in bottomNavRoutes
    val showFab = currentRoute == AppDestination.Dashboard.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,

        floatingActionButton =  {
            if (showFab) {
                FloatingActionButton(
                    onClick = {
                        navController.navigate(AppDestination.AddExpense.route)
                    },
                    containerColor = Primary,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Transaction",
                        tint = Color.White
                    )
                }
            }
        },
        bottomBar = {
            if (showBottomBar) {
                FinancialClarityBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { destination ->
                        navController.navigate(destination.route) {
                            Log.i("FinancialClarityApp", "FinancialClarityBottomBar")
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Dashboard.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    PaddingValues(
                        bottom = if(showBottomBar) {
                            innerPadding.calculateBottomPadding()
                        } else {
                            0.dp
                        }
                    )
                )
        ) {
            composable(AppDestination.Dashboard.route) {
                DashboardScreen(
                    onMenuClick = {
                        Log.i("FiancialCLarityApp", "OnMenuClick")
                    },
                    onSeeAllClick = {
                        Log.i("FiancialCLarityApp", "OnSeeAll")
                    }
                )
            }
            composable(AppDestination.AddExpense.route) {
                AddExpenseScreen(
                    onBackClick = { navController.popBackStack() },
                    onSubmitClick = { navController.popBackStack() }
                )
            }
            composable(AppDestination.Analytics.route) {
                PlaceholderScreen( title = "Analytics" )
            }
            composable(AppDestination.Settings.route) {
                PlaceholderScreen( title = "Settings" )
            }
        }
    }
}

