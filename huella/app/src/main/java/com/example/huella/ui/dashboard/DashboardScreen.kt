package com.example.huella.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.huella.model.Vehicle
import com.example.huella.model.VehicleStatus

@Composable
fun DashboardScreen(
    vehicles: List<Vehicle>,
    onScanQrClicked: () -> Unit,
    onVehicleClick: (Vehicle) -> Unit,
    onViewHistory: () -> Unit,
    onOpenInventory: () -> Unit,
    isTablet: Boolean = false
) {
    var selectedVehicle by remember { mutableStateOf<Vehicle?>(vehicles.firstOrNull()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
    ) {
        // Header: CUERPO DE BOMBEROS DE [COMPLETAR] & Mis carros
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1E1E1E))
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column {
                Text(
                    text = "CUERPO DE BOMBEROS DE SANTIAGO",
                    style = MaterialTheme.typography.labelSmall.copy(
                        letterSpacing = 1.2.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.LightGray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Mis carros",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.White
                )
            }
        }

        // Main content area - for tablets we can do a split master-detail view if desired!
        if (isTablet) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Left Column: List & Actions (Width ~55%)
                Box(modifier = Modifier.weight(0.55f)) {
                    VehicleListContent(
                        vehicles = vehicles,
                        onScanQrClicked = onScanQrClicked,
                        onVehicleSelected = { selectedVehicle = it },
                        selectedVehicleId = selectedVehicle?.id
                    )
                }

                // Right Column: Detail View for Tablet (Width ~45%)
                Card(
                    modifier = Modifier
                        .weight(0.45f)
                        .fillMaxHeight(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    if (selectedVehicle != null) {
                        VehicleDetailPane(
                            vehicle = selectedVehicle!!,
                            onVehicleClick = onVehicleClick,
                            onViewHistory = onViewHistory,
                            onOpenInventory = onOpenInventory
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Seleccione un carro para ver detalles", color = Color.Gray)
                        }
                    }
                }
            }
        } else {
            // Phone layout
            VehicleListContent(
                vehicles = vehicles,
                onScanQrClicked = onScanQrClicked,
                onVehicleSelected = { onVehicleClick(it) },
                selectedVehicleId = null
            )
        }
    }
}

@Composable
fun VehicleListContent(
    vehicles: List<Vehicle>,
    onScanQrClicked: () -> Unit,
    onVehicleSelected: (Vehicle) -> Unit,
    selectedVehicleId: String?
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingHorizontal16()
    ) {
        item {
            Spacer(modifier = Modifier.height(16.dp))

            // Big Red QR Button
            Button(
                onClick = onScanQrClicked,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.QrCodeScanner,
                        contentDescription = "QR Scanner",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Escanear QR del carro",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Stats Summary Cards Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    count = "1",
                    label = "Al día",
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    count = "1",
                    label = "Por vencer",
                    color = Color(0xFFF57C00),
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    count = "1",
                    label = "Vencido",
                    color = Color(0xFFC62828),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Section Header
            Text(
                text = "MATERIAL MAYOR",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.1.sp
                ),
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        items(vehicles) { vehicle ->
            val isSelected = vehicle.id == selectedVehicleId
            VehicleCard(
                vehicle = vehicle,
                isSelected = isSelected,
                onClick = { onVehicleSelected(vehicle) }
            )
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun StatCard(count: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = count,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = color
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun VehicleCard(
    vehicle: Vehicle,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val isVencido = vehicle.status == VehicleStatus.VENCIDO
    val cardBorderColor = if (isVencido) Color(0xFFC62828) else if (isSelected) Color(0xFF1976D2) else Color.Transparent
    val borderWidth = if (isVencido || isSelected) 2.dp else 0.dp

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(borderWidth, cardBorderColor, RoundedCornerShape(12.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Code badge box
            val (badgeBg, badgeText) = when (vehicle.status) {
                VehicleStatus.AL_DIA -> Color(0xFFE8F5E9) to Color(0xFF2E7D32)
                VehicleStatus.POR_VENCER -> Color(0xFFFFF3E0) to Color(0xFFE65100)
                VehicleStatus.VENCIDO -> Color(0xFFFFEBEE) to Color(0xFFC62828)
            }

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(badgeBg),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = vehicle.code,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = badgeText
                )
            }

Spacer(modifier = Modifier.width(16.dp))

            // Title & Subtitle
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "${vehicle.code} · ${vehicle.name}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = vehicle.maintenanceInfo + if (vehicle.extraInfo != null) " · ${vehicle.extraInfo}" else "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Status Badge Chip
            StatusChip(status = vehicle.status)
        }
    }
}

@Composable
fun StatusChip(status: VehicleStatus) {
    val (bg, textCol, label, icon) = when (status) {
        VehicleStatus.AL_DIA -> {
            val bgCol = Color(0xFFE8F5E9)
            val fgCol = Color(0xFF2E7D32)
            Quad(bgCol, fgCol, "✓ Al día", Icons.Default.Check)
        }
        VehicleStatus.POR_VENCER -> {
            val bgCol = Color(0xFFFFF3E0)
            val fgCol = Color(0xFFE65100)
            Quad(bgCol, fgCol, "Por vencer", Icons.Default.Schedule)
        }
        VehicleStatus.VENCIDO -> {
            val bgCol = Color(0xFFFFEBEE)
            val fgCol = Color(0xFFC62828)
            Quad(bgCol, fgCol, "! Vencido", Icons.Default.Warning)
        }
    }

    Surface(
        color = bg,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = textCol,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = textCol
            )
        }
    }
}

data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

@Composable
fun VehicleDetailPane(
    vehicle: Vehicle,
    onVehicleClick: (Vehicle) -> Unit,
    onViewHistory: () -> Unit,
    onOpenInventory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Detalle del Carro",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = Color.Black
            )
            StatusChip(status = vehicle.status)
        }

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider(color = Color.LightGray)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "${vehicle.code} - ${vehicle.name}",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            color = Color(0xFFC62828)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = vehicle.maintenanceInfo,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.DarkGray
        )

        if (vehicle.extraInfo != null) {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Nota: ${vehicle.extraInfo}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFC62828)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Información Técnica y Equipamiento",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = vehicle.details,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { onVehicleClick(vehicle) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Ficha", color = Color.White, fontSize = 13.sp)
            }

            Button(
                onClick = onViewHistory,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Historial", color = Color.White, fontSize = 13.sp)
            }

            Button(
                onClick = onOpenInventory,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Inspección", color = Color.White, fontSize = 13.sp)
            }
        }
    }
}

private fun PaddingHorizontal16(): PaddingValues = PaddingValues(horizontal = 16.dp)
