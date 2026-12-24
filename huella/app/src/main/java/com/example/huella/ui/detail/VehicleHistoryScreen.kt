package com.example.huella.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huella.model.Vehicle

@Composable
fun VehicleHistoryScreen(
    vehicle: Vehicle,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1E1E1E))
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(24.dp)) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${vehicle.code} · ${vehicle.name}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Historial Completo del Carro",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Registro oficial de mantenciones, inspecciones y órdenes de taller",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HistoryItemCard(
                    icon = Icons.Default.CheckCircle,
                    iconTint = Color(0xFF2E7D32),
                    title = "Mantención 80.000 km",
                    subtitle = "Firmado por Taller Autorizado Central · 28 oct 2026\nOrden de trabajo #OT-2026-0142 · huella 9f3a...c21"
                )
            }
            item {
                HistoryItemCard(
                    icon = Icons.Default.CheckCircle,
                    iconTint = Color(0xFF2E7D32),
                    title = "Revisión técnica aprobada",
                    subtitle = "Certificado oficial adjunto · 14 ago 2026"
                )
            }
            item {
                HistoryItemCard(
                    icon = Icons.Default.Schedule,
                    iconTint = Color(0xFFF57C00),
                    title = "Cambio de neumáticos traseros",
                    subtitle = "Registrado por el Cuerpo de Bomberos · 2 jun 2026"
                )
            }
            item {
                HistoryItemCard(
                    icon = Icons.Default.Build,
                    iconTint = Color(0xFF0D47A1),
                    title = "Inspección semanal y check de insumos",
                    subtitle = "Realizado por Teniente Juan Pérez · 10 may 2026"
                )
            }
            item {
                HistoryItemCard(
                    icon = Icons.Default.Warning,
                    iconTint = Color(0xFFD32F2F),
                    title = "Historial anterior a 2026",
                    subtitle = "Digitalizado desde archivo físico · no verificado desde origen",
                    isWarning = true
                )
            }
        }
    }
}
