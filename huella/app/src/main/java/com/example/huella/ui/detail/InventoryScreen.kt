package com.example.huella.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huella.model.Vehicle

@Composable
fun InventoryScreen(
    vehicle: Vehicle,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
    ) {
        // Dark Header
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
                    text = "Inspección, Insumos y Equipamiento a Bordo",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Checklist de insumos obligatorios y vigencia de cada equipo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }

        // Content
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Stats Row: Vigentes, Por vencer, Requieren mantención
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatBox(label = "Vigentes", value = "12", modifier = Modifier.weight(1f))
                    StatBox(label = "Por vencer", value = "3", modifier = Modifier.weight(1f))
                    StatBox(label = "Requieren mant.", value = "2", modifier = Modifier.weight(1f))
                }
            }

            item {
                Text(
                    text = "Verifica los insumos críticos y el equipamiento que debe llevar el vehículo antes de cada salida.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            // Category 0: INSUMOS CRÍTICOS
            item {
                InventoryCategory(
                    title = "INSUMOS CRÍTICOS Y NIVELES OBLIGATORIOS",
                    items = listOf(
                        InventoryItem("Estanque de Agua (4.000 L)", "Nivel al 100% (Operativo)", "Óptimo", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
                        InventoryItem("Espuma AFFF (200 L)", "Nivel al 90% (Recarga pendiente)", "Revisar", Color(0xFFE65100), Color(0xFFFFF3E0)),
                        InventoryItem("Combustible Diésel", "Estanque lleno (Full)", "Óptimo", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
                        InventoryItem("Aceite de motor y hidráulico", "Niveles verificados", "Óptimo", Color(0xFF2E7D32), Color(0xFFE8F5E9))
                    )
                )
            }

            // Category 1: PROTECCIÓN RESPIRATORIA
            item {
                InventoryCategory(
                    title = "PROTECCIÓN RESPIRATORIA",
                    items = listOf(
                        InventoryItem("ERA completos ×4", "Revisión anual del equipo", "Vigente", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
                        InventoryItem("Cilindros ERA ×8", "Prueba hidrostática (lab.)", "Por vencer", Color(0xFFE65100), Color(0xFFFFF3E0))
                    )
                )
            }

            // Category 2: EXTINCIÓN
            item {
                InventoryCategory(
                    title = "EXTINCIÓN",
                    items = listOf(
                        InventoryItem("Mangueras 52 mm ×10", "Prueba de presión anual", "Mantención", Color(0xFFC62828), Color(0xFFFFEBEE)),
                        InventoryItem("Pitones ×4", "Inspección visual", "Vigente", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
                        InventoryItem("Extintores PQS ×2", "Recarga anual", "Vigente", Color(0xFF2E7D32), Color(0xFFE8F5E9))
                    )
                )
            }

            // Category 3: RESCATE
            item {
                InventoryCategory(
                    title = "RESCATE",
                    items = listOf(
                        InventoryItem("Equipo hidráulico", "Mantención semestral", "Mantención", Color(0xFFC62828), Color(0xFFFFEBEE)),
                        InventoryItem("Escala de extensión", "Inspección anual", "Vigente", Color(0xFF2E7D32), Color(0xFFE8F5E9)),
                        InventoryItem("Cuerdas de rescate ×2", "Vida útil del fabricante", "Vigente", Color(0xFF2E7D32), Color(0xFFE8F5E9))
                    )
                )
            }
        }
    }
}

data class InventoryItem(
    val title: String,
    val subtitle: String,
    val statusText: String,
    val statusColor: Color,
    val statusBg: Color
)

@Composable
fun InventoryCategory(title: String, items: List<InventoryItem>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.DarkGray
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                items.forEachIndexed { index, item ->
                    var checked by remember { mutableStateOf(true) }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { checked = it },
                            colors = CheckboxDefaults.colors(checkedColor = Color(0xFFC62828))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = item.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }

                        Surface(
                            color = item.statusBg,
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                text = item.statusText,
                                color = item.statusColor,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    if (index < items.size - 1) {
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    }
                }
            }
        }
    }
}
