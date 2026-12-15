package com.example.kahrabti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.kahrabti.ui.components.SummaryCard
import com.example.kahrabti.viewmodel.KahrabtiViewModel

@Composable
fun ReportsScreen(
    viewModel: KahrabtiViewModel
) {
    var selectedPeriod by rememberSaveable {
        mutableStateOf("Monthly")
    }

    val periods = listOf("Daily", "Weekly", "Monthly")

    val days = when (selectedPeriod) {
        "Daily" -> 1
        "Weekly" -> 7
        else -> 30
    }

    val consumption = viewModel.dailyConsumption * days
    val cost = consumption * viewModel.electricityPrice

    val sortedAppliances = viewModel.appliances
        .sortedByDescending { it.dailyConsumption }

    val maxConsumption = sortedAppliances
        .firstOrNull()?.dailyConsumption ?: 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Consumption Reports",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Understand your electricity usage.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            periods.forEach { period ->
                FilterChip(
                    selected = selectedPeriod == period,
                    onClick = { selectedPeriod = period },
                    label = { Text(period) }
                )
            }
        }

        SummaryCard(
            title = "$selectedPeriod Consumption",
            value = "%.2f kWh".format(consumption),
            subtitle = "Estimated electricity usage"
        )

        SummaryCard(
            title = "$selectedPeriod Cost",
            value = "%.2f ₪".format(cost),
            subtitle = "Estimated electricity expenses"
        )

        Text(
            text = "Consumption by Appliance",
            style = MaterialTheme.typography.titleLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (sortedAppliances.isEmpty()) {
                    Text("No appliances available.")
                }

                sortedAppliances.forEach { appliance ->

                    val progress = if (maxConsumption > 0) {
                        (appliance.dailyConsumption / maxConsumption)
                            .toFloat().coerceIn(0f, 1f)
                    } else {
                        0f
                    }

                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = appliance.name,
                                modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = "%.2f kWh".format(
                                    appliance.dailyConsumption * days
                                ),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    MaterialTheme.colorScheme.background
                                )
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(progress)
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        MaterialTheme.colorScheme.primary
                                    )
                            )
                        }
                    }
                }
            }
        }

        Text(
            text = "Highest Consumption",
            style = MaterialTheme.typography.titleLarge
        )

        SummaryCard(
            title = sortedAppliances.firstOrNull()?.name
                ?: "No appliances",
            value = "%.2f kWh".format(maxConsumption * days),
            subtitle = "Highest estimated energy usage"
        )
    }
}