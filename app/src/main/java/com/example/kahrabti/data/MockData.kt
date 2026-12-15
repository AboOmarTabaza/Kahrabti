package com.example.kahrabti.data

object MockData {

    const val ELECTRICITY_PRICE = 4.0
    const val MONTHLY_BUDGET = 500.0

    val appliances = listOf(
        Appliance(1, "Refrigerator", 150.0, 8.0),
        Appliance(2, "Television", 100.0, 4.0),
        Appliance(3, "Washing Machine", 500.0, 1.0),
        Appliance(4, "LED Lights", 40.0, 6.0),
        Appliance(5, "Electric Fan", 60.0, 5.0)
    )
}