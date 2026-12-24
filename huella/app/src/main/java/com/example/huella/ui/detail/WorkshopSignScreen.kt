package com.example.huella.ui.detail

import androidx.compose.runtime.Composable
import com.example.huella.model.Vehicle

@Composable
fun WorkshopSignScreen(
    vehicle: Vehicle,
    vehicles: List<Vehicle> = listOf(vehicle),
    onBack: () -> Unit,
    onSigned: () -> Unit,
) {
    RegisterEventScreen(
        vehicle = vehicle,
        vehicles = vehicles,
        onBack = onBack,
        onRegistered = onSigned,
        initialAsWorkshop = true,
    )
}
