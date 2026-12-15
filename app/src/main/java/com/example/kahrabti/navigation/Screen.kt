package com.example.kahrabti.navigation

sealed class Screen(val route: String) {
    object Dashboard : Screen("dashboard")
    object Appliances : Screen("appliances")
    object AddAppliance : Screen("add_appliance")
    object Reports : Screen("reports")
    object Settings : Screen("settings")
}