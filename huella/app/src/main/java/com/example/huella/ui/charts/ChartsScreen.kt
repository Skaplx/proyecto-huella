package com.example.huella.ui.charts

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun ChartsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
            .padding(16.dp)
    ) {
        Text(
            text = "Estadísticas, Costos e Insumos de Flota",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Análisis financiero y control de stock de la Compañía",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Chart 1: Circular Pie/Donut Chart (Estado del Parque)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Estado del Parque Automotriz",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black
                            )
                            Icon(Icons.Default.PieChart, contentDescription = null, tint = Color(0xFF1976D2))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            DonutChart(
                                data = listOf(
                                    33.3f to Color(0xFF2E7D32), // Al día
                                    33.3f to Color(0xFFF57C00), // Por vencer
                                    33.4f to Color(0xFFC62828)  // Vencido
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            LegendItem(color = Color(0xFF2E7D32), label = "Al día (1)")
                            LegendItem(color = Color(0xFFF57C00), label = "Por vencer (1)")
                            LegendItem(color = Color(0xFFC62828), label = "Vencido (1)")
                        }
                    }
                }
            }

            // Chart 2: Costos de Mantención Mensuales (Line/Area Chart)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Costos de Mantención (Últimos 6 Meses en M$ CLP)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black
                            )
                            Icon(Icons.Default.AttachMoney, contentDescription = null, tint = Color(0xFF2E7D32))
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                        ) {
                            LineChart(
                                points = listOf(1.2f, 2.5f, 3.8f, 2.1f, 4.0f, 2.8f),
                                lineColor = Color(0xFF2E7D32)
                            )
                        }
                    }
                }
            }

            // Chart 3: Consumo de Insumos y Repuestos (Progress Bars)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Consumo y Stock de Insumos Críticos",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black
                            )
                            Icon(Icons.Default.Inventory, contentDescription = null, tint = Color(0xFFF57C00))
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        SupplyStatRow(label = "Aceite Hidráulico y Motor", used = "85 L", percentage = 0.85f, color = Color(0xFF1976D2))
                        Spacer(modifier = Modifier.height(12.dp))
                        SupplyStatRow(label = "Espuma AFFF (Extinción)", used = "240 L", percentage = 0.60f, color = Color(0xFFC62828))
                        Spacer(modifier = Modifier.height(12.dp))
                        SupplyStatRow(label = "Filtros de Aire y Combustible", used = "12 un.", percentage = 0.40f, color = Color(0xFFF57C00))
                        Spacer(modifier = Modifier.height(12.dp))
                        SupplyStatRow(label = "Pastillas y Líquido de Freno", used = "8 juegos", percentage = 0.70f, color = Color(0xFF2E7D32))
                    }
                }
            }
        }
    }
}

@Composable
fun DonutChart(data: List<Pair<Float, Color>>) {
    Canvas(modifier = Modifier.size(150.dp)) {
        val total = data.sumOf { it.first.toDouble() }.toFloat()
        var startAngle = -90f
        val strokeWidth = 36f

        data.forEach { (value, color) ->
            val sweepAngle = (value / total) * 360f
            drawArc(
                color = color,
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = Stroke(width = strokeWidth)
            )
            startAngle += sweepAngle
        }
    }
}

@Composable
fun LineChart(points: List<Float>, lineColor: Color = Color(0xFFC62828)) {
    val maxPoint = (points.maxOrNull() ?: 10f) * 1.2f

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp)
        ) {
            val width = size.width
            val height = size.height
            val stepX = width / (points.size - 1)

            val coords = points.mapIndexed { index, value ->
                Offset(
                    x = index * stepX,
                    y = height - (value / maxPoint) * height
                )
            }

            // Draw line path
            val path = Path().apply {
                moveTo(coords.first().x, coords.first().y)
                for (i in 0 until coords.size - 1) {
                    val p1 = coords[i]
                    val p2 = coords[i + 1]
                    val controlPoint1 = Offset(p1.x + (p2.x - p1.x) / 2f, p1.y)
                    val controlPoint2 = Offset(p1.x + (p2.x - p1.x) / 2f, p2.y)
                    cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, p2.x, p2.y)
                }
            }

            // Draw line
            drawPath(
                path = path,
                color = lineColor,
                style = Stroke(width = 4.dp.toPx())
            )

            // Draw points
            coords.forEach { point ->
                drawCircle(
                    color = lineColor,
                    radius = 6.dp.toPx(),
                    center = point
                )
                drawCircle(
                    color = Color.White,
                    radius = 3.dp.toPx(),
                    center = point
                )
            }
        }
    }
}

@Composable
fun SupplyStatRow(label: String, used: String, percentage: Float, color: Color) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, color = Color.DarkGray)
            Text(text = used, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = Color.Black)
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { percentage },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color.LightGray.copy(alpha = 0.3f),
        )
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.DarkGray
        )
    }
}
