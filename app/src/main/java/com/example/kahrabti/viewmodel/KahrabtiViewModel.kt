package com.example.kahrabti.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kahrabti.data.Appliance
import com.example.kahrabti.data.MockData

class KahrabtiViewModel : ViewModel() {

    var appliances by mutableStateOf(MockData.appliances)
        private set

    var electricityPrice by mutableStateOf(MockData.ELECTRICITY_PRICE)
        private set

    var monthlyBudget by mutableStateOf(MockData.MONTHLY_BUDGET)
        private set

    val dailyConsumption: Double
        get() = appliances.sumOf { it.dailyConsumption }

    val monthlyConsumption: Double
        get() = appliances.sumOf { it.monthlyConsumption }

    val monthlyCost: Double
        get() = monthlyConsumption * electricityPrice

    val remainingBudget: Double
        get() = monthlyBudget - monthlyCost

    fun addAppliance(
        name: String,
        powerWatts: Double,
        dailyHours: Double
    ) {
        val newId = (appliances.maxOfOrNull { it.id } ?: 0) + 1

        val appliance = Appliance(
            id = newId,
            name = name,
            powerWatts = powerWatts,
            dailyHours = dailyHours
        )

        appliances = appliances + appliance
    }

    fun deleteAppliance(id: Int) {
        appliances = appliances.filter { it.id != id }
    }

    fun updateSettings(price: Double, budget: Double) {
        electricityPrice = price
        monthlyBudget = budget
    }
}