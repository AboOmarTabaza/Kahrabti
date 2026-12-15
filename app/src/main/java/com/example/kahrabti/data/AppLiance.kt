package com.example.kahrabti.data

data class Appliance(
    val id: Int,
    val name: String,
    val powerWatts: Double,
    val dailyHours: Double
) {
    val dailyConsumption: Double
        get() = (powerWatts * dailyHours) / 1000

    val monthlyConsumption: Double
        get() = dailyConsumption * 30

    fun monthlyCost(pricePerKwh: Double): Double {
        return monthlyConsumption * pricePerKwh
    }
}