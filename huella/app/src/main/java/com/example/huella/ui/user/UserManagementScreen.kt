package com.example.huella.ui.user

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

data class FirefighterUser(
    val id: String,
    val name: String,
    val rut: String,
    val role: String,
    val company: String,
    val email: String = "juan.perez@bomberos.cl",
    val phone: String = "+56 9 1234 5678",
    val region: String = "Región Metropolitana de Santiago",
    val city: String = "Santiago",
    val hasPhoto: Boolean = false
)

private val CHILE_REGIONS_MAP = linkedMapOf(
    "Región de Arica y Parinacota" to listOf("Arica", "Camarones", "General Lagos", "Putre"),
    "Región de Tarapacá" to listOf("Alto Hospicio", "Camiña", "Colchane", "Huara", "Iquique", "Pica", "Pozo Almonte"),
    "Región de Antofagasta" to listOf("Antofagasta", "Calama", "María Elena", "Mejillones", "Ollagüe", "San Pedro de Atacama", "Sierra Gorda", "Taltal", "Tocopilla"),
    "Región de Atacama" to listOf("Alto del Carmen", "Caldera", "Chañaral", "Copiapó", "Diego de Almagro", "Freirina", "Huasco", "Tierra Amarilla", "Vallenar"),
    "Región de Coquimbo" to listOf("Andacollo", "Canela", "Combarbalá", "Coquimbo", "Illapel", "La Higuera", "La Serena", "Los Vilos", "Monte Patria", "Ovalle", "Paihuano", "Punitaqui", "Río Hurtado", "Salamanca", "Vicuña"),
    "Región de Valparaíso" to listOf("Algarrobo", "Cabildo", "Calle Larga", "Cartagena", "Casablanca", "Catemu", "Concón", "El Quisco", "El Tabo", "Hijuelas", "Isla de Pascua", "Juan Fernández", "La Calera", "La Cruz", "La Ligua", "Limache", "Llaillay", "Los Andes", "Nogales", "Olmué", "Panquehue", "Papudo", "Petorca", "Puchuncaví", "Putaendo", "Quillota", "Quilpué", "Quintero", "Rinconada", "San Antonio", "San Esteban", "San Felipe", "Santa María", "Santo Domingo", "Valparaíso", "Villa Alemana", "Viña del Mar", "Zapallar"),
    "Región Metropolitana de Santiago" to listOf("Alhué", "Buin", "Calera de Tango", "Cerrillos", "Cerro Navia", "Colina", "Conchalí", "Curacaví", "El Bosque", "El Monte", "Estación Central", "Huechuraba", "Independencia", "Isla de Maipo", "La Cisterna", "La Florida", "La Granja", "La Pintana", "La Reina", "Lampa", "Las Condes", "Lo Barnechea", "Lo Espejo", "Lo Prado", "Macul", "Maipú", "María Pinto", "Melipilla", "Ñuñoa", "Padre Hurtado", "Paine", "Pedro Aguirre Cerda", "Peñaflor", "Peñalolén", "Pirque", "Providencia", "Pudahuel", "Puente Alto", "Quilicura", "Quinta Normal", "Recoleta", "Renca", "San Bernardo", "San Joaquín", "San José de Maipo", "San Miguel", "San Pedro", "San Ramón", "Santiago", "Talagante", "Tiltil", "Vitacura"),
    "Región del Libertador General Bernardo O'Higgins" to listOf("Chépica", "Chimbarongo", "Codegua", "Coinco", "Coltauco", "Doñihue", "Graneros", "La Estrella", "Las Cabras", "Litueche", "Lolol", "Machalí", "Malloa", "Marchihue", "Mostazal", "Nancagua", "Navidad", "Olivar", "Palmilla", "Paredones", "Peralillo", "Peumo", "Pichidegua", "Pichilemu", "Placilla", "Pumanque", "Quinta de Tilcoco", "Rancagua", "Rengo", "Requínoa", "San Fernando", "Santa Cruz", "San Vicente"),
    "Región del Maule" to listOf("Cauquenes", "Chanco", "Colbún", "Constitución", "Curepto", "Curicó", "Empedrado", "Hualañé", "Licantén", "Linares", "Longaví", "Maule", "Molina", "Parral", "Pelarco", "Pelluhue", "Pencahue", "Rauco", "Retiro", "Río Claro", "Romeral", "Sagrada Familia", "San Clemente", "San Javier", "San Rafael", "Talca", "Teno", "Vichuquén", "Villa Alegre", "Yerbas Buenas"),
    "Región de Ñuble" to listOf("Bulnes", "Chillán", "Chillán Viejo", "Cobquecura", "Coelemu", "Coihueco", "El Carmen", "Ninhue", "Ñiquén", "Pemuco", "Pinto", "Portezuelo", "Quillón", "Quirihue", "Ránquil", "San Carlos", "San Fabián", "San Ignacio", "San Nicolás", "Treguaco", "Yungay"),
    "Región del Biobío" to listOf("Alto Biobío", "Antuco", "Arauco", "Cabrero", "Cañete", "Chiguayante", "Concepción", "Contulmo", "Coronel", "Curanilahue", "Florida", "Hualpén", "Hualqui", "Laja", "Lebu", "Los Álamos", "Los Ángeles", "Lota", "Mulchén", "Nacimiento", "Negrete", "Penco", "Quilaco", "Quilleco", "San Pedro de la Paz", "San Rosendo", "Santa Bárbara", "Santa Juana", "Talcahuano", "Tirúa", "Tomé", "Tucapel", "Yumbel"),
    "Región de La Araucanía" to listOf("Angol", "Carahue", "Cholchol", "Collipulli", "Cunco", "Curacautín", "Curarrehue", "Ercilla", "Freire", "Galvarino", "Gorbea", "Lautaro", "Loncoche", "Lonquimay", "Los Sauces", "Lumaco", "Melipeuco", "Nueva Imperial", "Padre Las Casas", "Perquenco", "Pitrufquén", "Pucón", "Purén", "Renaico", "Saavedra", "Temuco", "Teodoro Schmidt", "Toltén", "Traiguén", "Victoria", "Vilcún", "Villarrica"),
    "Región de Los Ríos" to listOf("Corral", "Futrono", "Lago Ranco", "Lanco", "La Unión", "Los Lagos", "Máfil", "Mariquina", "Paillaco", "Panguipulli", "Río Bueno", "Valdivia"),
    "Región de Los Lagos" to listOf("Ancud", "Calbuco", "Castro", "Chaitén", "Chonchi", "Cochamó", "Curaco de Vélez", "Dalcahue", "Fresia", "Frutillar", "Futaleufú", "Hualaihué", "Llanquihue", "Los Muermos", "Maullín", "Osorno", "Palena", "Puerto Montt", "Puerto Octay", "Puerto Varas", "Puqueldón", "Purranque", "Puyehue", "Queilén", "Quellón", "Quemchi", "Quinchao", "Río Negro", "San Juan de la Costa", "San Pablo"),
    "Región de Aysén del General Carlos Ibáñez del Campo" to listOf("Aysén", "Chile Chico", "Cisnes", "Cochrane", "Coyhaique", "Guaitecas", "Lago Verde", "O'Higgins", "Río Ibáñez", "Tortel"),
    "Región de Magallanes y de la Antártica Chilena" to listOf("Antártica", "Cabo de Hornos", "Laguna Blanca", "Natales", "Porvenir", "Primavera", "Punta Arenas", "Río Verde", "San Gregorio", "Timaukel", "Torres del Paine")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserManagementScreen(
    onBack: () -> Unit
) {
    var usersList by remember {
        mutableStateOf(
            listOf(
                FirefighterUser("1", "Teniente Juan Pérez González", "12.345.678-9", "Oficial de Material Mayor", "2ª Compañía", "juan.perez@bomberos.cl", "+56 9 1234 5678", "Región Metropolitana de Santiago", "Santiago", true),
                FirefighterUser("2", "Capitán Carlos Soto", "9.876.543-2", "Capitán de Compañía", "2ª Compañía", "carlos.soto@bomberos.cl", "+56 9 8765 4321", "Región Metropolitana de Santiago", "Santiago", false)
            )
        )
    }

    var showUserDialog by remember { mutableStateOf(false) }
    var editingUser by remember { mutableStateOf<FirefighterUser?>(null) }
    var uName by remember { mutableStateOf("") }
    var uRut by remember { mutableStateOf("") }
    var uRole by remember { mutableStateOf("") }
    var uCompany by remember { mutableStateOf("") }
    var uEmail by remember { mutableStateOf("") }
    var uPhone by remember { mutableStateOf("") }
    var uRegion by remember { mutableStateOf(CHILE_REGIONS_MAP.keys.first()) }
    var uCity by remember { mutableStateOf(CHILE_REGIONS_MAP.values.first().first()) }
    var uPhotoAttached by remember { mutableStateOf(false) }

    var regionMenuExpanded by remember { mutableStateOf(false) }
    var cityMenuExpanded by remember { mutableStateOf(false) }

    val currentComunas = CHILE_REGIONS_MAP[uRegion] ?: listOf(uCity)

    LaunchedEffect(uRegion) {
        if (!currentComunas.contains(uCity)) {
            uCity = currentComunas.firstOrNull() ?: ""
        }
    }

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
                        text = "Gestión de Usuarios",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Button(
                        onClick = {
                            editingUser = null
                            uName = ""
                            uRut = ""
                            uRole = ""
                            uCompany = ""
                            uEmail = ""
                            uPhone = ""
                            uRegion = CHILE_REGIONS_MAP.keys.first()
                            uCity = CHILE_REGIONS_MAP.values.first().first()
                            uPhotoAttached = false
                            showUserDialog = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Nuevo Usuario", color = Color.White)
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
            usersList.forEach { user ->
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
                                    text = user.name,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = Color.Black
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${user.rut} · ${user.role} (${user.company})",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "📧 ${user.email} · 📞 ${user.phone} · 📍 ${user.city}, ${user.region}${if (user.hasPhoto) " · 📷 Con foto" else ""}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.DarkGray
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                IconButton(
                                    onClick = {
                                        editingUser = user
                                        uName = user.name
                                        uRut = user.rut
                                        uRole = user.role
                                        uCompany = user.company
                                        uEmail = user.email
                                        uPhone = user.phone
                                        uRegion = user.region
                                        uCity = user.city
                                        uPhotoAttached = user.hasPhoto
                                        showUserDialog = true
                                    }
                                ) {
                                    Icon(Icons.Default.Edit, contentDescription = "Editar", tint = Color(0xFF0D47A1))
                                }
                                IconButton(
                                    onClick = {
                                        usersList = usersList.filter { it.id != user.id }
                                    }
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

    if (showUserDialog) {
        AlertDialog(
            onDismissRequest = { showUserDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFF0D47A1)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.PersonAdd, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = if (editingUser == null) "Ingresar Nuevo Usuario" else "Editar Usuario",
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
                        value = uName,
                        onValueChange = { uName = it },
                        label = { Text("Nombre completo") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uRut,
                        onValueChange = { uRut = it },
                        label = { Text("RUT (ej. 15.123.456-K)") },
                        leadingIcon = { Icon(Icons.Default.Badge, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uRole,
                        onValueChange = { uRole = it },
                        label = { Text("Cargo (ej. Teniente 1º)") },
                        leadingIcon = { Icon(Icons.Default.Work, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uCompany,
                        onValueChange = { uCompany = it },
                        label = { Text("Compañía (ej. 2ª Compañía)") },
                        leadingIcon = { Icon(Icons.Default.Business, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uEmail,
                        onValueChange = { uEmail = it },
                        label = { Text("Correo electrónico") },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = uPhone,
                        onValueChange = { uPhone = it },
                        label = { Text("Número de contacto") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = Color(0xFF0D47A1)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Region Dropdown
                    ExposedDropdownMenuBox(
                        expanded = regionMenuExpanded,
                        onExpandedChange = { regionMenuExpanded = !regionMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = uRegion,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Región de Chile") },
                            leadingIcon = { Icon(Icons.Default.Map, contentDescription = null, tint = Color(0xFF0D47A1)) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = regionMenuExpanded) },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = regionMenuExpanded,
                            onDismissRequest = { regionMenuExpanded = false }
                        ) {
                            CHILE_REGIONS_MAP.keys.forEach { reg ->
                                DropdownMenuItem(
                                    text = { Text(reg) },
                                    onClick = {
                                        uRegion = reg
                                        regionMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Comuna Dropdown (dependent on selected region)
                    ExposedDropdownMenuBox(
                        expanded = cityMenuExpanded,
                        onExpandedChange = { cityMenuExpanded = !cityMenuExpanded }
                    ) {
                        OutlinedTextField(
                            value = uCity,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Comuna") },
                            leadingIcon = { Icon(Icons.Default.LocationCity, contentDescription = null, tint = Color(0xFF0D47A1)) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = cityMenuExpanded) },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = cityMenuExpanded,
                            onDismissRequest = { cityMenuExpanded = false }
                        ) {
                            currentComunas.forEach { comuna ->
                                DropdownMenuItem(
                                    text = { Text(comuna) },
                                    onClick = {
                                        uCity = comuna
                                        cityMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Profile photo attachment
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .border(
                                1.5.dp,
                                if (uPhotoAttached) Color(0xFF2E7D32) else Color(0xFF0D47A1).copy(alpha = 0.5f),
                                RoundedCornerShape(12.dp)
                            )
                            .background(if (uPhotoAttached) Color(0xFFE8F5E9) else Color(0xFFE3F2FD).copy(alpha = 0.4f))
                            .clickable { uPhotoAttached = !uPhotoAttached }
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                if (uPhotoAttached) Icons.Default.CheckCircle else Icons.Default.AddAPhoto,
                                contentDescription = null,
                                tint = if (uPhotoAttached) Color(0xFF2E7D32) else Color(0xFF0D47A1),
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = if (uPhotoAttached) "¡Foto de perfil adjunta con éxito!" else "Adjuntar fotografía de perfil",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = if (uPhotoAttached) Color(0xFF2E7D32) else Color(0xFF0D47A1)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (uName.isNotBlank() && uRut.isNotBlank()) {
                            if (editingUser == null) {
                                val newUser = FirefighterUser(
                                    id = System.currentTimeMillis().toString(),
                                    name = uName,
                                    rut = uRut,
                                    role = uRole.ifBlank { "Bombero" },
                                    company = uCompany.ifBlank { "1ª Compañía" },
                                    email = uEmail.ifBlank { "juan.perez@bomberos.cl" },
                                    phone = uPhone.ifBlank { "+56 9 1234 5678" },
                                    region = uRegion,
                                    city = uCity,
                                    hasPhoto = uPhotoAttached
                                )
                                usersList = usersList + newUser
                            } else {
                                usersList = usersList.map {
                                    if (it.id == editingUser!!.id) {
                                        it.copy(
                                            name = uName,
                                            rut = uRut,
                                            role = uRole,
                                            company = uCompany,
                                            email = uEmail,
                                            phone = uPhone,
                                            region = uRegion,
                                            city = uCity,
                                            hasPhoto = uPhotoAttached
                                        )
                                    } else it
                                }
                            }
                            showUserDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D47A1)),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guardar Usuario", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold))
                }
            },
            dismissButton = {
                TextButton(onClick = { showUserDialog = false }) {
                    Text("Cancelar", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold), color = Color.Gray)
                }
            }
        )
    }
}
