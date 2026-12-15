package com.example.kahrabti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.kahrabti.ui.components.AppButton
import com.example.kahrabti.ui.components.AppTextField
import com.example.kahrabti.ui.components.SummaryCard
import com.example.kahrabti.viewmodel.KahrabtiViewModel

@Composable
fun AddApplianceScreen(
    viewModel: KahrabtiViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    var name by rememberSaveable { mutableStateOf("") }
    var power by rememberSaveable { mutableStateOf("") }
    var hours by rememberSaveable { mutableStateOf("") }

    val powerValue = power.toDoubleOrNull() ?: 0.0
    val hoursValue = hours.toDoubleOrNull() ?: 0.0

    val isValid = name.isNotBlank() &&
            powerValue.isFinite() &&
            powerValue > 0 &&
            hoursValue > 0 &&
            hoursValue <= 24

    val monthlyConsumption = if (isValid) {
        powerValue * hoursValue * 30 / 1000
    } else {
        0.0
    }

    val monthlyCost =
        monthlyConsumption * viewModel.electricityPrice

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Add Appliance",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Enter your appliance details to estimate electricity usage.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        AppTextField(
            value = name,
            onValueChange = { name = it },
            label = "Appliance Name"
        )

        AppTextField(
            value = power,
            onValueChange = { power = it },
            label = "Power (Watts)",
            keyboardType = KeyboardType.Decimal
        )

        AppTextField(
            value = hours,
            onValueChange = { hours = it },
            label = "Daily Operating Hours",
            keyboardType = KeyboardType.Decimal
        )

        Text(
            text = "Enter daily operating hours between 0 and 24.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        SummaryCard(
            title = "Estimated Monthly Consumption",
            value = "%.2f kWh".format(monthlyConsumption),
            subtitle = "Based on 30 days of usage"
        )

        SummaryCard(
            title = "Estimated Monthly Cost",
            value = "%.2f ₪".format(monthlyCost),
            subtitle = "Based on your electricity price"
        )

        AppButton(
            text = "Save Appliance",
            enabled = isValid,
            onClick = {
                viewModel.addAppliance(
                    name = name.trim(),
                    powerWatts = powerValue,
                    dailyHours = hoursValue
                )
                onSave()
            }
        )

        OutlinedButton(
            onClick = onCancel,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Cancel")
        }
    }
}