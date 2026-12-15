package com.example.kahrabti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kahrabti.ui.components.AppButton
import com.example.kahrabti.ui.components.SummaryCard
import com.example.kahrabti.viewmodel.KahrabtiViewModel

@Composable
fun DashboardScreen(
    viewModel: KahrabtiViewModel,
    onAddAppliance: () -> Unit,
    onViewAppliances: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Kahrabti",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Dashboard",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Manage your energy, reduce your costs.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        SummaryCard(
            title = "Monthly Consumption",
            value = "%.2f kWh".format(viewModel.monthlyConsumption),
            subtitle = "Estimated monthly electricity usage"
        )

        SummaryCard(
            title = "Monthly Cost",
            value = "%.2f ₪".format(viewModel.monthlyCost),
            subtitle = "Estimated electricity expenses"
        )

        SummaryCard(
            title = "Monthly Budget",
            value = "%.2f ₪".format(viewModel.monthlyBudget),
            subtitle = "Your planned electricity budget"
        )

        SummaryCard(
            title = "Remaining Budget",
            value = "%.2f ₪".format(viewModel.remainingBudget),
            subtitle = "Available budget for this month"
        )

        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleLarge
        )

        AppButton(
            text = "Add Appliance",
            onClick = onAddAppliance
        )

        OutlinedButton(
            onClick = onViewAppliances,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("View My Appliances")
        }
    }
}