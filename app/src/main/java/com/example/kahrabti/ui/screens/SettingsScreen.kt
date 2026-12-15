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
fun SettingsScreen(
    viewModel: KahrabtiViewModel
) {
    var price by rememberSaveable {
        mutableStateOf(viewModel.electricityPrice.toString())
    }

    var budget by rememberSaveable {
        mutableStateOf(viewModel.monthlyBudget.toString())
    }

    var saved by rememberSaveable {
        mutableStateOf(false)
    }

    val priceValue = price.toDoubleOrNull() ?: 0.0
    val budgetValue = budget.toDoubleOrNull() ?: 0.0

    val isValid = priceValue.isFinite() &&
            budgetValue.isFinite() &&
            priceValue > 0 &&
            budgetValue > 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Customize your electricity preferences.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = "Electricity Preferences",
            style = MaterialTheme.typography.titleLarge
        )

        AppTextField(
            value = price,
            onValueChange = {
                price = it
                saved = false
            },
            label = "Electricity Price (₪ / kWh)",
            keyboardType = KeyboardType.Decimal
        )

        AppTextField(
            value = budget,
            onValueChange = {
                budget = it
                saved = false
            },
            label = "Monthly Budget (₪)",
            keyboardType = KeyboardType.Decimal
        )

        AppButton(
            text = "Save Settings",
            enabled = isValid,
            onClick = {
                viewModel.updateSettings(
                    price = priceValue,
                    budget = budgetValue
                )
                saved = true
            }
        )

        if (saved) {
            Text(
                text = "Settings saved successfully.",
                color = MaterialTheme.colorScheme.primary
            )
        }

        HorizontalDivider()

        Text(
            text = "Current Settings",
            style = MaterialTheme.typography.titleLarge
        )

        SummaryCard(
            title = "Electricity Price",
            value = "%.2f ₪ / kWh".format(
                viewModel.electricityPrice
            ),
            subtitle = "Current price per kilowatt-hour"
        )

        SummaryCard(
            title = "Monthly Budget",
            value = "%.2f ₪".format(
                viewModel.monthlyBudget
            ),
            subtitle = "Your current electricity budget"
        )

        HorizontalDivider()

        Text(
            text = "About Kahrabti",
            style = MaterialTheme.typography.titleLarge
        )

        Text("Smart Electricity Consumption Manager")

        Text(
            text = "Developed by Ahmed Omar Tabaza",
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Version 1.0",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}