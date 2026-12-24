package com.example.huella.ui.workshop

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huella.AppScreen

@Composable
fun WorkshopScreen(
    onNavigate: (AppScreen) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
            .padding(16.dp)
    ) {
        Text(
            text = "Demostración de Vistas del Diseño",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Toca cualquier botón para ver instantáneamente las pantallas de la demo:",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DemoButton(
                    title = "2 · Ficha del carro (B-1 Bomba)",
                    subtitle = "Kilometraje, horas motor, historial firmado y CTA Registrar evento",
                    color = Color(0xFF1E1E1E),
                    onClick = { onNavigate(AppScreen.VEHICLE_DETAIL) }
                )
            }
            item {
                DemoButton(
                    title = "3 · Registrar evento (Cuerpo / Taller)",
                    subtitle = "Formulario unificado con selector de firma, kilometraje, horas y pauta",
                    color = Color(0xFFC62828),
                    onClick = { onNavigate(AppScreen.REGISTER_EVENT) }
                )
            }
            item {
                DemoButton(
                    title = "4 · Firma del taller (integrada)",
                    subtitle = "Abre Registrar evento en modo Taller con pauta y adjunto de PDF",
                    color = Color(0xFF0D47A1),
                    onClick = { onNavigate(AppScreen.WORKSHOP_SIGN) }
                )
            }
            item {
                DemoButton(
                    title = "5 · Alerta de mantención (Q-3 Escala)",
                    subtitle = "Alerta de mantención vencida, historial no verificado y qué hacer",
                    color = Color(0xFFC62828),
                    onClick = { onNavigate(AppScreen.MAINTENANCE_ALERT) }
                )
            }
            item {
                DemoButton(
                    title = "6 · Inventario a bordo y vigencias",
                    subtitle = "Checklist por categorías (Protección respiratoria, extinción, rescate)",
                    color = Color(0xFF2E7D32),
                    onClick = { onNavigate(AppScreen.INVENTORY) }
                )
            }
            item {
                DemoButton(
                    title = "Escanear QR / Alertas / Login",
                    subtitle = "Volver al login o probar escáner y notificaciones",
                    color = Color.DarkGray,
                    onClick = { onNavigate(AppScreen.LOGIN) }
                )
            }
        }
    }
}

@Composable
fun DemoButton(
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = color),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Ver", color = Color.White)
            }
        }
    }
}
