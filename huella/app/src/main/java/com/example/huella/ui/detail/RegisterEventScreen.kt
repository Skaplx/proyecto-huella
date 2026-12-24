package com.example.huella.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.huella.model.Vehicle

private const val EVENT_TYPE_WORKSHOP_MAINTENANCE = "Mantención programada (Taller)"
private const val EVENT_TYPE_WEEKLY_INSPECTION = "Inspección semanal"

private val EVENT_TYPES = listOf(
    EVENT_TYPE_WEEKLY_INSPECTION,
    "Cambio de neumáticos",
    "Revisión técnica",
    "Falla / Reparación menor",
    EVENT_TYPE_WORKSHOP_MAINTENANCE,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterEventScreen(
    vehicle: Vehicle,
    vehicles: List<Vehicle> = listOf(vehicle),
    onBack: () -> Unit,
    onRegistered: () -> Unit,
    initialAsWorkshop: Boolean = false,
) {
    var showWorkshopTab by remember(initialAsWorkshop) { mutableStateOf(initialAsWorkshop) }

    var selectedVehicle by remember(vehicle, vehicles) { mutableStateOf(vehicle) }
    var vehicleMenuExpanded by remember { mutableStateOf(false) }
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }

    // Formulario 1: Registro de evento (Cuerpo)
    var eventType by remember(initialAsWorkshop) {
        mutableStateOf(
            if (initialAsWorkshop) EVENT_TYPE_WORKSHOP_MAINTENANCE else EVENT_TYPE_WEEKLY_INSPECTION,
        )
    }
    var eventMenuExpanded by remember { mutableStateOf(value = false) }
    var kilometraje by remember { mutableStateOf("") }
    var horasMotor by remember { mutableStateOf("") }
    var detalle by remember { mutableStateOf("") }
    var eventPhotoAttached by remember { mutableStateOf(value = false) }

    // Formulario 2: Firma de taller
    var workshopName by remember { mutableStateOf("") }
    var workshopContact by remember { mutableStateOf("") }
    var workOrderNumber by remember { mutableStateOf("") }
    var check1 by remember { mutableStateOf(value = false) }
    var check2 by remember { mutableStateOf(value = false) }
    var check3 by remember { mutableStateOf(value = false) }
    var check4 by remember { mutableStateOf(value = false) }
    var check5 by remember { mutableStateOf(value = false) }
    var pdfAttached by remember { mutableStateOf(value = false) }

    val checkedCount = listOf(check1, check2, check3, check4, check5).count { it }

    // Validación: ambos formularios deben estar completos para poder firmar y registrar
    val isEventFormComplete = eventType.isNotBlank() &&
        kilometraje.isNotBlank() &&
        horasMotor.isNotBlank() &&
        detalle.isNotBlank() &&
        startDate.isNotBlank() &&
        endDate.isNotBlank()

    val isWorkshopFormComplete = workshopName.isNotBlank() &&
        workshopContact.isNotBlank() &&
        workOrderNumber.isNotBlank() &&
        checkedCount > 0

    val canSubmit = isEventFormComplete && isWorkshopFormComplete

    val headerColor = if (showWorkshopTab) Color(0xFF0D47A1) else Color(0xFF1E1E1E)
    val accentColor = if (showWorkshopTab) Color(0xFF0D47A1) else Color(0xFFC62828)

    val missingFormsText = buildList {
        if (!isEventFormComplete) add("Registro de evento")
        if (!isWorkshopFormComplete) add("Firma de taller")
    }.joinToString(" y ")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
    ) {
        // Header dinámico según el formulario activo
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(headerColor)
                .padding(20.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack, modifier = Modifier.size(24.dp)) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (showWorkshopTab) {
                            "CUENTA DE TALLER · ${workshopName.ifBlank { "SIN COMPLETAR" }}"
                        } else {
                            "${vehicle.code} · ${vehicle.name}"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.LightGray
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = if (showWorkshopTab) {
                        "Registrar evento · Firma taller"
                    } else {
                        "Registrar evento"
                    },
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Completa ambos formularios (Evento y Firma de taller) para poder firmar",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }

        // Form content
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Selector entre los 2 formularios obligatorios con indicador de estado
            item {
                Text(
                    text = "Formularios requeridos",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White)
                        .border(1.dp, Color.LightGray, RoundedCornerShape(10.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SignerModeOption(
                        label = "1. Evento",
                        icon = if (isEventFormComplete) Icons.Default.CheckCircle else Icons.Default.LocalFireDepartment,
                        selected = !showWorkshopTab,
                        completed = isEventFormComplete,
                        selectedColor = Color(0xFFC62828),
                        onClick = { showWorkshopTab = false },
                        modifier = Modifier.weight(1f)
                    )
                    SignerModeOption(
                        label = "2. Firma taller",
                        icon = if (isWorkshopFormComplete) Icons.Default.CheckCircle else Icons.Default.Build,
                        selected = showWorkshopTab,
                        completed = isWorkshopFormComplete,
                        selectedColor = Color(0xFF0D47A1),
                        onClick = { showWorkshopTab = true },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (!showWorkshopTab) {
                // --- FORMULARIO 1: REGISTRO DE EVENTO ---
                item {
                    Text(
                        text = "Vehículo a enviar a mantención *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ExposedDropdownMenuBox(
                        expanded = vehicleMenuExpanded,
                        onExpandedChange = { vehicleMenuExpanded = !vehicleMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = "${selectedVehicle.code} · ${selectedVehicle.name}",
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = vehicleMenuExpanded)
                            },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedBorderColor = accentColor
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = vehicleMenuExpanded,
                            onDismissRequest = { vehicleMenuExpanded = false }
                        ) {
                            vehicles.forEach { v ->
                                DropdownMenuItem(
                                    text = { Text("${v.code} · ${v.name}") },
                                    onClick = {
                                        selectedVehicle = v
                                        vehicleMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Información del vehículo",
                                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.DarkGray
                                )
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = when (selectedVehicle.status) {
                                        com.example.huella.model.VehicleStatus.AL_DIA -> Color(0xFFE8F5E9)
                                        com.example.huella.model.VehicleStatus.POR_VENCER -> Color(0xFFFFF3E0)
                                        com.example.huella.model.VehicleStatus.VENCIDO -> Color(0xFFFFEBEE)
                                    }
                                ) {
                                    Text(
                                        text = selectedVehicle.maintenanceInfo,
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = when (selectedVehicle.status) {
                                            com.example.huella.model.VehicleStatus.AL_DIA -> Color(0xFF2E7D32)
                                            com.example.huella.model.VehicleStatus.POR_VENCER -> Color(0xFFEF6C00)
                                            com.example.huella.model.VehicleStatus.VENCIDO -> Color(0xFFC62828)
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = selectedVehicle.details,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.DarkGray
                            )
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Período de mantención programada",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                DatePickerField(
                                    label = "Fecha de inicio *",
                                    value = startDate,
                                    onValueChange = { startDate = it },
                                    accentColor = accentColor,
                                    modifier = Modifier.weight(1f)
                                )

                                DatePickerField(
                                    label = "Fecha de término *",
                                    value = endDate,
                                    onValueChange = { endDate = it },
                                    accentColor = accentColor,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                item {
                    Text(
                        text = "Tipo de evento *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ExposedDropdownMenuBox(
                        expanded = eventMenuExpanded,
                        onExpandedChange = { eventMenuExpanded = !eventMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = eventType,
                            onValueChange = {},
                            readOnly = true,
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = eventMenuExpanded)
                            },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White,
                                focusedBorderColor = accentColor
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = eventMenuExpanded,
                            onDismissRequest = { eventMenuExpanded = false }
                        ) {
                            EVENT_TYPES.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        eventType = option
                                        eventMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Kilometraje *",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = kilometraje,
                                onValueChange = { kilometraje = it },
                                placeholder = { Text("Ej. 84.210") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    focusedBorderColor = accentColor
                                )
                            )
                        }

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Horas motor *",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = horasMotor,
                                onValueChange = { horasMotor = it },
                                placeholder = { Text("Ej. 3.412") },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color.White,
                                    unfocusedContainerColor = Color.White,
                                    focusedBorderColor = accentColor
                                )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Leído desde el lector de diagnóstico del carro",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                item {
                    Text(
                        text = "Detalle *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = detalle,
                        onValueChange = { detalle = it },
                        placeholder = { Text("Describe la inspección o mantención realizada...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = accentColor
                        )
                    )
                }

                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .border(
                                1.dp,
                                if (eventPhotoAttached) Color(0xFF2E7D32) else Color.Gray,
                                RoundedCornerShape(8.dp)
                            )
                            .background(if (eventPhotoAttached) Color(0xFFE8F5E9) else Color.Transparent)
                            .clickable { eventPhotoAttached = !eventPhotoAttached }
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (eventPhotoAttached) Icons.Default.CheckCircle else Icons.Default.AttachFile,
                                contentDescription = null,
                                tint = if (eventPhotoAttached) Color(0xFF2E7D32) else Color.DarkGray
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (eventPhotoAttached) {
                                    "Evidencia adjunta (opcional)"
                                } else {
                                    "Adjuntar foto u orden de trabajo (opcional)"
                                },
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (eventPhotoAttached) Color(0xFF2E7D32) else Color.DarkGray
                            )
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Usuario registrador (Bombero / Oficial)",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Teniente Juan Pérez González",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "RUT: 12.345.678-9 · Oficial de Material Mayor · 2ª Compañía",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            } else {
                // --- FORMULARIO 2: FIRMA DE TALLER ---
                item {
                    Text(
                        text = "Nombre del taller *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = workshopName,
                        onValueChange = { workshopName = it },
                        placeholder = { Text("Ej. Taller Autorizado Central") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = accentColor
                        )
                    )
                }

                item {
                    Text(
                        text = "Número de contacto del taller *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = workshopContact,
                        onValueChange = { workshopContact = it },
                        placeholder = { Text("Ej. +56 9 1234 5678") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = accentColor
                        )
                    )
                }

                item {
                    Text(
                        text = "Orden de trabajo Nº *",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = workOrderNumber,
                        onValueChange = { workOrderNumber = it },
                        placeholder = { Text("Ej. OT-2026-0142") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = accentColor
                        )
                    )
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PAUTA DE MANTENCIÓN *",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = Color.DarkGray
                        )
                        Text(
                            text = "$checkedCount/5 marcados",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (checkedCount > 0) Color(0xFF2E7D32) else Color(0xFFC62828)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            CheckboxItem(
                                checked = check1,
                                onCheckedChange = { check1 = it },
                                title = "Cambio de aceite y filtros"
                            )
                            HorizontalDivider(color = Color.LightGray)
                            CheckboxItem(
                                checked = check2,
                                onCheckedChange = { check2 = it },
                                title = "Revisión de frenos y aire"
                            )
                            HorizontalDivider(color = Color.LightGray)
                            CheckboxItem(
                                checked = check3,
                                onCheckedChange = { check3 = it },
                                title = "Sistema de bomba y válvulas"
                            )
                            HorizontalDivider(color = Color.LightGray)
                            CheckboxItem(
                                checked = check4,
                                onCheckedChange = { check4 = it },
                                title = "Dirección y suspensión"
                            )
                            HorizontalDivider(color = Color.LightGray)
                            CheckboxItem(
                                checked = check5,
                                onCheckedChange = { check5 = it },
                                title = "Luces y balizas"
                            )
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { pdfAttached = !pdfAttached },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (pdfAttached) Color(0xFFE8F5E9) else Color.White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                if (pdfAttached) Icons.Default.CheckCircle else Icons.Default.Description,
                                contentDescription = null,
                                tint = if (pdfAttached) Color(0xFF2E7D32) else Color(0xFF0D47A1),
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = if (pdfAttached) "OT_firmada.pdf adjuntado" else "Adjuntar OT_firmada.pdf (opcional)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "El PDF queda fuera de la red; solo se guarda su huella",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Firma como",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = workshopName.ifBlank { "Cuenta de taller (por completar)" },
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF0D47A1)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Solo una cuenta de taller puede firmar una mantención programada. El Cuerpo no puede crearla ni modificarla por su cuenta.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Una vez firmado, el evento no se puede modificar ni borrar. Las correcciones se agregan como un evento nuevo.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }

        // Bottom CTA area con estado de validación de ambos formularios
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (canSubmit) Color(0xFFE8F5E9) else Color(0xFFFFF3E0))
                        .clickable(enabled = !canSubmit) {
                            showWorkshopTab = isEventFormComplete
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (canSubmit) Icons.Default.CheckCircle else Icons.Default.ErrorOutline,
                        contentDescription = null,
                        tint = if (canSubmit) Color(0xFF2E7D32) else Color(0xFFE65100),
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (canSubmit) {
                            "Ambos formularios completos · listo para firmar"
                        } else {
                            "Falta completar: $missingFormsText (toca para ir)"
                        },
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = if (canSubmit) Color(0xFF2E7D32) else Color(0xFFE65100)
                    )
                }

                Button(
                    onClick = onRegistered,
                    enabled = canSubmit,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentColor,
                        disabledContainerColor = Color(0xFFBDBDBD),
                        disabledContentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Firmar y registrar",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun SignerModeOption(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    completed: Boolean,
    selectedColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bgColor = if (selected) selectedColor else Color.Transparent
    val contentColor = when {
        selected -> Color.White
        completed -> Color(0xFF2E7D32)
        else -> Color.DarkGray
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = contentColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
            color = contentColor
        )
    }
}

@Composable
fun CheckboxItem(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    title: String,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Black
        )
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(checkedColor = Color(0xFF0D47A1))
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DatePickerField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    var showDialog by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text("Ej. 10/03/2026") },
            singleLine = true,
            trailingIcon = {
                IconButton(onClick = { showDialog = true }) {
                    Icon(Icons.Default.DateRange, contentDescription = "Seleccionar fecha", tint = accentColor)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedBorderColor = accentColor
            )
        )
    }

    if (showDialog) {
        DatePickerDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
                            val formattedDate = formatter.format(java.util.Date(millis))
                            onValueChange(formattedDate)
                        }
                        showDialog = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
