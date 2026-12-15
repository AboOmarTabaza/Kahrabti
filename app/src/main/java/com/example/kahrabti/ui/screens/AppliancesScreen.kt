package com.example.kahrabti.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kahrabti.ui.components.AppButton
import com.example.kahrabti.viewmodel.KahrabtiViewModel

@Composable
fun AppliancesScreen(
    viewModel: KahrabtiViewModel,
    onAddAppliance: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "My Appliances",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${viewModel.appliances.size} registered appliances",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        AppButton(
            text = "+ Add Appliance",
            onClick = onAddAppliance
        )

        if (viewModel.appliances.isEmpty()) {
            Text("No appliances added yet.")
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = viewModel.appliances,
                key = { it.id }
            ) { appliance ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = appliance.name,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text("Power: ${appliance.powerWatts} W")
                        Text("Daily usage: ${appliance.dailyHours} hours")

                        Text(
                            text = "Monthly consumption: %.2f kWh"
                                .format(appliance.monthlyConsumption)
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "%.2f ₪ / month".format(
                                    appliance.monthlyCost(
                                        viewModel.electricityPrice
                                    )
                                ),
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.titleMedium
                            )

                            TextButton(
                                onClick = {
                                    viewModel.deleteAppliance(appliance.id)
                                }
                            ) {
                                Text(
                                    text = "Delete",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}