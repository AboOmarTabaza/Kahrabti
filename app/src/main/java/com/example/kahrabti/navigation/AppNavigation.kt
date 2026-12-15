package com.example.kahrabti.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kahrabti.ui.screens.*
import com.example.kahrabti.viewmodel.KahrabtiViewModel

@Composable
fun AppNavigation(viewModel: KahrabtiViewModel) {

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val bottomItems = listOf(
        Triple(Screen.Dashboard.route, "Home", "⌂"),
        Triple(Screen.Appliances.route, "Devices", "⚡"),
        Triple(Screen.Reports.route, "Reports", "▥"),
        Triple(Screen.Settings.route, "Settings", "⚙")
    )

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (currentRoute != Screen.AddAppliance.route) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    bottomItems.forEach { item ->

                        NavigationBarItem(
                            selected = currentRoute == item.first,
                            onClick = {
                                navController.navigate(item.first) {
                                    popUpTo(
                                        navController.graph
                                            .findStartDestination().id
                                    ) {
                                        saveState = true
                                    }

                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Text(
                                    text = item.third,
                                    style = MaterialTheme.typography.titleLarge
                                )
                            },
                            label = {
                                Text(item.second)
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = viewModel,
                    onAddAppliance = {
                        navController.navigate(
                            Screen.AddAppliance.route
                        )
                    },
                    onViewAppliances = {
                        navController.navigate(
                            Screen.Appliances.route
                        ) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screen.Appliances.route) {
                AppliancesScreen(
                    viewModel = viewModel,
                    onAddAppliance = {
                        navController.navigate(
                            Screen.AddAppliance.route
                        )
                    }
                )
            }

            composable(Screen.AddAppliance.route) {
                AddApplianceScreen(
                    viewModel = viewModel,
                    onSave = {
                        navController.popBackStack()
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.Reports.route) {
                ReportsScreen(viewModel = viewModel)
            }

            composable(Screen.Settings.route) {
                SettingsScreen(viewModel = viewModel)
            }
        }
    }
}