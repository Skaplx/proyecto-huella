package com.example.huella.ui.user

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.huella.model.Vehicle
import com.example.huella.model.VehicleStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehicleManagementScreen(
    vehicles: List<Vehicle>,
    onAddVehicle: (Vehicle) -> Unit,
    onEditVehicle: (Vehicle) -> Unit,
    onDeleteVehicle: (String) -> Unit,
    onBack: () -> Unit
) {
    var showVehicleDialog by remember { mutableStateOf(false) }
    var editingVehicle by remember { mutableStateOf<Vehicle?>(null) }
    var vCode by remember { mutableStateOf("") }
    var vName by remember { mutableStateOf("") }
    var vPatente by remember { mutableStateOf("") }
    var vYear by remember { mutableStateOf("") }
    var vMileage by remember { mutableStateOf("") }
    var vCompany by remember { mutableStateOf("") }
    var vDetails by remember { mutableStateOf("") }
    var vPhotoAttached by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
    ) {
        // Header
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
                        text = "Perfil · Administración",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Gestión de Vehículos",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Button(
                        onClick = {
                            editingVehicle = null
                            vCode = ""
                            vName = ""
                            vPatente = ""
                            vYear = ""
                            vMileage = ""
                            vCompany = ""
                            vDetails = ""
                            vPhotoAttached = false
                            showVehicleDialog = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Nuevo Vehículo", color = Color.White)
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            vehicles.forEach { v ->
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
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
                                    text = "${v.code} · ${v.name} (${v.patente})",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Año: ${v.year} · Km: ${v.mileage} · ${v.company}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.DarkGray
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = v.details,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray,
                                    maxLines = 1
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                IconButton(
                                    onClick = {
                                        editingVehicle = v
                                        vCode = v.code
                                        vName = v.name
                                        vPatente = v.patente
                                        vYear = v.year
                                        vMileage = v.mileage
                                        vCompany = v.company
                                        vDetails = v.details
                                        vPhotoAttached = false
                                        showVehicleDialog = true
                                    }
                                ) {
                                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = Color(0xFF0D47A1))
                                }
                                IconButton(
                                    onClick = { onDeleteVehicle(v.id) }
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color(0xFFC62828))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showVehicleDialog) {
        AlertDialog(
            onDismissRequest = { showVehicleDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFC62828)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (editingVehicle == null) "Ingresar Nuevo Vehículo" else "Editar Vehículo",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(top = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedTextField(
                        value = vCode,
                        onValueChange = { vCode = it },
                        label = { Text("Código (ej. B-4)") },
                        leadingIcon = { Icon(Icons.Default.LocalShipping, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vName,
                        onValueChange = { vName = it },
                        label = { Text("Tipo (ej. Bomba)") },
                        leadingIcon = { Icon(Icons.Default.LocalFireDepartment, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vPatente,
                        onValueChange = { vPatente = it },
                        label = { Text("Patente (ej. JH-KW-88)") },
                        leadingIcon = { Icon(Icons.Default.ConfirmationNumber, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vYear,
                        onValueChange = { vYear = it },
                        label = { Text("Año del vehículo (ej. 2022)") },
                        leadingIcon = { Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vMileage,
                        onValueChange = { vMileage = it },
                        label = { Text("Kilometraje (ej. 52.000 km)") },
                        leadingIcon = { Icon(Icons.Default.Speed, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vCompany,
                        onValueChange = { vCompany = it },
                        label = { Text("Compañía (ej. 2ª Compañía)") },
                        leadingIcon = { Icon(Icons.Default.Business, contentDescription = null, tint = Color(0xFFC62828)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = vDetails,
                        onValueChange = { vDetails = it },
                        label = { Text("Detalles técnicos") },
                        leadingIcon = { Icon(Icons.Default.Description, contentDescription = null, tint = Color(0xFFC62828)) },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Photo attachment button representation
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .border(
                                1.5.dp,
                                if (vPhotoAttached) Color(0xFF2E7D32) else Color(0xFFC62828).copy(alpha = 0.5f),
                                RoundedCornerShape(12.dp)
                            )
                            .background(if (vPhotoAttached) Color(0xFFE8F5E9) else Color(0xFFFFEBEE).copy(alpha = 0.4f))
                            .clickable { vPhotoAttached = !vPhotoAttached }
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (vPhotoAttached) Icons.Default.CheckCircle else Icons.Default.AddPhotoAlternate,
                                contentDescription = null,
                                tint = if (vPhotoAttached) Color(0xFF2E7D32) else Color(0xFFC62828),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = if (vPhotoAttached) "¡Fotografía de vehículo adjunta!" else "Adjuntar fotografía del vehículo",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (vPhotoAttached) Color(0xFF2E7D32) else Color(0xFFC62828)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (vCode.isNotBlank() && vName.isNotBlank()) {
                            if (editingVehicle == null) {
                                val newV = Vehicle(
                                    id = System.currentTimeMillis().toString(),
                                    code = vCode,
                                    name = vName,
                                    status = VehicleStatus.AL_DIA,
                                    maintenanceInfo = "Próxima mantención en 60 días",
                                    details = vDetails.ifBlank { "Unidad operativa del Cuerpo de Bomberos." },
                                    patente = vPatente.ifBlank { "ABCD-12" },
                                    year = vYear.ifBlank { "2023" },
                                    mileage = vMileage.ifBlank { "10.000 km" },
                                    company = vCompany.ifBlank { "1ª Compañía" }
                                )
                                onAddVehicle(newV)
                            } else {
                                val updatedV = editingVehicle!!.copy(
                                    code = vCode,
                                    name = vName,
                                    patente = vPatente.ifBlank { editingVehicle!!.patente },
                                    year = vYear.ifBlank { editingVehicle!!.year },
                                    mileage = vMileage.ifBlank { editingVehicle!!.mileage },
                                    company = vCompany.ifBlank { editingVehicle!!.company },
                                    details = vDetails.ifBlank { editingVehicle!!.details }
                                )
                                onEditVehicle(updatedV)
                            }
                            showVehicleDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC62828)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guardar Vehículo", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                }
            },
            dismissButton = {
                TextButton(onClick = { showVehicleDialog = false }) {
                    Text("Cancelar", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = Color.Gray)
                }
            }
        )
    }
}
