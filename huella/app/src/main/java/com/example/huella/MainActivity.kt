package com.example.huella

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.huella.model.Vehicle
import com.example.huella.model.VehicleStatus
import com.example.huella.ui.alerts.AlertsScreen
import com.example.huella.ui.charts.ChartsScreen
import com.example.huella.ui.dashboard.DashboardScreen
import com.example.huella.ui.detail.InventoryScreen
import com.example.huella.ui.detail.MaintenanceAlertScreen
import com.example.huella.ui.detail.RegisterEventScreen
import com.example.huella.ui.detail.VehicleDetailScreen
import com.example.huella.ui.detail.WorkshopSignScreen
import com.example.huella.ui.detail.VehicleHistoryScreen
import com.example.huella.ui.login.LoginScreen
import com.example.huella.ui.scanner.ScannerScreen
import com.example.huella.ui.theme.HuellaTheme
import com.example.huella.ui.user.UserProfileScreen
import com.example.huella.ui.user.VehicleManagementScreen
import com.example.huella.ui.user.UserManagementScreen
import com.example.huella.ui.user.FirefighterUser
import com.example.huella.ui.workshop.WorkshopScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HuellaTheme {
                HuellaApp()
            }
        }
    }
}

enum class AppScreen {
    LOGIN, DASHBOARD, VEHICLE_DETAIL, REGISTER_EVENT, WORKSHOP_SIGN, MAINTENANCE_ALERT, INVENTORY, SCANNER, ALERTS, WORKSHOP, CHARTS, PROFILE, VEHICLE_MANAGEMENT, USER_MANAGEMENT, VEHICLE_HISTORY
}

@Composable
fun HuellaApp() {
    var currentScreen by remember { mutableStateOf(AppScreen.LOGIN) }
    var bottomNavSelectedTab by remember { mutableIntStateOf(0) }
    var selectedVehicleId by remember { mutableStateOf("1") }

    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val isTablet = screenWidthDp >= 600

    var vehicles by remember {
        mutableStateOf(
            listOf(
                Vehicle(
                    id = "1",
                    code = "B-1",
                    name = "Bomba",
                    status = VehicleStatus.AL_DIA,
                    maintenanceInfo = "Próxima mantención en 48 días",
                    details = "Bomba CB10 Firefighter, caudal 3000 L/min, estanque 4000L. Operativa sin observaciones."
                ),
                Vehicle(
                    id = "2",
                    code = "R-2",
                    name = "Rescate",
                    status = VehicleStatus.POR_VENCER,
                    maintenanceInfo = "Mantención en 9 días",
                    details = "Unidad de rescate vehicular pesado, herramientas hidráulicas Hurst, cojines de levante."
                ),
                Vehicle(
                    id = "3",
                    code = "Q-3",
                    name = "Escala",
                    status = VehicleStatus.VENCIDO,
                    maintenanceInfo = "Vencida hace 12 días",
                    extraInfo = "donado",
                    details = "Escala telescópica de 30 metros. Fuera de servicio temporal por revisión de sistema hidráulico principal y certificación."
                )
            )
        )
    }

    var currentUser by remember {
        mutableStateOf(
            FirefighterUser(
                id = "1",
                name = "Teniente Juan Pérez González",
                rut = "12.345.678-9",
                role = "Oficial de Material Mayor",
                company = "2ª Compañía",
                email = "juan.perez@bomberos.cl",
                phone = "+56 9 1234 5678",
                region = "Región Metropolitana de Santiago",
                city = "Santiago",
                hasPhoto = true
            )
        )
    }

    val currentVehicle = vehicles.find { it.id == selectedVehicleId } ?: vehicles.first()

    if (currentScreen == AppScreen.LOGIN) {
        LoginScreen(
            onLoginSuccess = {
                currentScreen = AppScreen.DASHBOARD
                bottomNavSelectedTab = 0
            }
        )
    } else {
        if (isTablet) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = Color(0xFF1E1E1E),
                    contentColor = Color.White
                ) {
                    Spacer(modifier = Modifier.height(24.dp))
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.DASHBOARD || currentScreen == AppScreen.VEHICLE_DETAIL || currentScreen == AppScreen.VEHICLE_HISTORY,
                        onClick = {
                            bottomNavSelectedTab = 0
                            currentScreen = AppScreen.DASHBOARD
                        },
                        icon = { Icon(Icons.Default.DirectionsCar, contentDescription = "Carros") },
                        label = { Text("Carros", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.SCANNER,
                        onClick = {
                            bottomNavSelectedTab = 1
                            currentScreen = AppScreen.SCANNER
                        },
                        icon = { Icon(Icons.Default.QrCodeScanner, contentDescription = "Escanear") },
                        label = { Text("Escanear", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.ALERTS || currentScreen == AppScreen.MAINTENANCE_ALERT,
                        onClick = {
                            bottomNavSelectedTab = 2
                            currentScreen = AppScreen.ALERTS
                        },
                        icon = { Icon(Icons.Default.Notifications, contentDescription = "Alertas") },
                        label = { Text("Alertas", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.INVENTORY,
                        onClick = {
                            currentScreen = AppScreen.INVENTORY
                        },
                        icon = { Icon(Icons.Default.Inventory, contentDescription = "Inventario") },
                        label = { Text("Inventario", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.CHARTS,
                        onClick = {
                            bottomNavSelectedTab = 3
                            currentScreen = AppScreen.CHARTS
                        },
                        icon = { Icon(Icons.Default.BarChart, contentDescription = "Gráficos") },
                        label = { Text("Gráficos", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                    NavigationRailItem(
                        selected = currentScreen == AppScreen.PROFILE || currentScreen == AppScreen.VEHICLE_MANAGEMENT || currentScreen == AppScreen.USER_MANAGEMENT,
                        onClick = {
                            bottomNavSelectedTab = 4
                            currentScreen = AppScreen.PROFILE
                        },
                        icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Perfil") },
                        label = { Text("Perfil", color = Color.White) },
                        colors = NavigationRailItemDefaults.colors(
                            selectedIconColor = Color(0xFFC62828),
                            unselectedIconColor = Color.Gray
                        )
                    )
                }

                Box(modifier = Modifier.weight(1f)) {
                    ScreenContent(
                        currentScreen = currentScreen,
                        vehicles = vehicles,
                        currentVehicle = currentVehicle,
                        currentUser = currentUser,
                        onUpdateUser = { currentUser = it },
                        onScanQrClicked = {
                            currentScreen = AppScreen.SCANNER
                            bottomNavSelectedTab = 1
                        },
                        onVehicleClick = { v ->
                            selectedVehicleId = v.id
                            currentScreen = AppScreen.VEHICLE_DETAIL
                        },
                        onViewHistory = { currentScreen = AppScreen.VEHICLE_HISTORY },
                        onBack = { currentScreen = AppScreen.DASHBOARD },
                        onRegisterEvent = { currentScreen = AppScreen.REGISTER_EVENT },
                        onOpenInventory = { currentScreen = AppScreen.INVENTORY },
                        onRegistered = { currentScreen = AppScreen.VEHICLE_DETAIL },
                        onSigned = { currentScreen = AppScreen.DASHBOARD },
                        onScheduleWorkshop = { currentScreen = AppScreen.WORKSHOP_SIGN },
                        onLogout = { currentScreen = AppScreen.LOGIN },
                        isTablet = true,
                        onNavigate = { currentScreen = it },
                        onAddVehicle = { newV -> vehicles = vehicles + newV },
                        onEditVehicle = { editedV ->
                            vehicles = vehicles.map { if (it.id == editedV.id) editedV else it }
                        },
                        onDeleteVehicle = { vId ->
                            vehicles = vehicles.filter { it.id != vId }
                        }
                    )
                }
            }
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                bottomBar = {
                    NavigationBar(
                        containerColor = Color.White
                    ) {
                        NavigationBarItem(
                            selected = bottomNavSelectedTab == 0,
                            onClick = {
                                bottomNavSelectedTab = 0
                                currentScreen = AppScreen.DASHBOARD
                            },
                            icon = { Icon(Icons.Default.DirectionsCar, contentDescription = "Carros") },
                            label = { Text("Carros") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFC62828), indicatorColor = Color(0xFFFFEBEE))
                        )
                        NavigationBarItem(
                            selected = bottomNavSelectedTab == 1,
                            onClick = {
                                bottomNavSelectedTab = 1
                                currentScreen = AppScreen.SCANNER
                            },
                            icon = { Icon(Icons.Default.QrCodeScanner, contentDescription = "Escanear") },
                            label = { Text("Escanear") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFC62828), indicatorColor = Color(0xFFFFEBEE))
                        )
                        NavigationBarItem(
                            selected = bottomNavSelectedTab == 2,
                            onClick = {
                                bottomNavSelectedTab = 2
                                currentScreen = AppScreen.ALERTS
                            },
                            icon = { Icon(Icons.Default.Notifications, contentDescription = "Alertas") },
                            label = { Text("Alertas") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFC62828), indicatorColor = Color(0xFFFFEBEE))
                        )
                        NavigationBarItem(
                            selected = bottomNavSelectedTab == 3,
                            onClick = {
                                bottomNavSelectedTab = 3
                                currentScreen = AppScreen.CHARTS
                            },
                            icon = { Icon(Icons.Default.BarChart, contentDescription = "Gráficos") },
                            label = { Text("Gráficos") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFC62828), indicatorColor = Color(0xFFFFEBEE))
                        )
                        NavigationBarItem(
                            selected = bottomNavSelectedTab == 4 || currentScreen == AppScreen.VEHICLE_MANAGEMENT || currentScreen == AppScreen.USER_MANAGEMENT,
                            onClick = {
                                bottomNavSelectedTab = 4
                                currentScreen = AppScreen.PROFILE
                            },
                            icon = { Icon(Icons.Default.AccountCircle, contentDescription = "Perfil") },
                            label = { Text("Perfil") },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFC62828), indicatorColor = Color(0xFFFFEBEE))
                        )
                    }
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    ScreenContent(
                        currentScreen = currentScreen,
                        vehicles = vehicles,
                        currentVehicle = currentVehicle,
                        currentUser = currentUser,
                        onUpdateUser = { currentUser = it },
                        onScanQrClicked = {
                            currentScreen = AppScreen.SCANNER
                            bottomNavSelectedTab = 1
                        },
                        onVehicleClick = { v ->
                            selectedVehicleId = v.id
                            currentScreen = AppScreen.VEHICLE_DETAIL
                        },
                        onViewHistory = { currentScreen = AppScreen.VEHICLE_HISTORY },
                        onBack = { currentScreen = AppScreen.DASHBOARD },
                        onRegisterEvent = { currentScreen = AppScreen.REGISTER_EVENT },
                        onOpenInventory = { currentScreen = AppScreen.INVENTORY },
                        onRegistered = { currentScreen = AppScreen.VEHICLE_DETAIL },
                        onSigned = { currentScreen = AppScreen.DASHBOARD },
                        onScheduleWorkshop = { currentScreen = AppScreen.WORKSHOP_SIGN },
                        onLogout = { currentScreen = AppScreen.LOGIN },
                        isTablet = false,
                        onNavigate = { currentScreen = it },
                        onAddVehicle = { newV -> vehicles = vehicles + newV },
                        onEditVehicle = { editedV ->
                            vehicles = vehicles.map { if (it.id == editedV.id) editedV else it }
                        },
                        onDeleteVehicle = { vId ->
                            vehicles = vehicles.filter { it.id != vId }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ScreenContent(
    currentScreen: AppScreen,
    vehicles: List<Vehicle>,
    currentVehicle: Vehicle,
    currentUser: FirefighterUser,
    onUpdateUser: (FirefighterUser) -> Unit,
    onScanQrClicked: () -> Unit,
    onVehicleClick: (Vehicle) -> Unit,
    onViewHistory: () -> Unit,
    onBack: () -> Unit,
    onRegisterEvent: () -> Unit,
    onOpenInventory: () -> Unit,
    onRegistered: () -> Unit,
    onSigned: () -> Unit,
    onScheduleWorkshop: () -> Unit,
    onLogout: () -> Unit,
    isTablet: Boolean,
    onNavigate: (AppScreen) -> Unit,
    onAddVehicle: (Vehicle) -> Unit,
    onEditVehicle: (Vehicle) -> Unit,
    onDeleteVehicle: (String) -> Unit
) {
    when (currentScreen) {
        AppScreen.DASHBOARD -> DashboardScreen(
            vehicles = vehicles,
            onScanQrClicked = onScanQrClicked,
            onVehicleClick = onVehicleClick,
            onViewHistory = onViewHistory,
            onOpenInventory = onOpenInventory,
            isTablet = isTablet
        )
        AppScreen.VEHICLE_DETAIL -> VehicleDetailScreen(
            vehicle = currentVehicle,
            onBack = onBack,
            onRegisterEvent = onRegisterEvent,
            onOpenInventory = onOpenInventory
        )
        AppScreen.VEHICLE_HISTORY -> VehicleHistoryScreen(
            vehicle = currentVehicle,
            onBack = { onNavigate(AppScreen.DASHBOARD) }
        )
        AppScreen.REGISTER_EVENT -> RegisterEventScreen(
            vehicle = currentVehicle,
            vehicles = vehicles,
            onBack = { onNavigate(AppScreen.VEHICLE_DETAIL) },
            onRegistered = onRegistered
        )
        AppScreen.WORKSHOP_SIGN -> WorkshopSignScreen(
            vehicle = currentVehicle,
            vehicles = vehicles,
            onBack = onBack,
            onSigned = onSigned
        )
        AppScreen.MAINTENANCE_ALERT -> MaintenanceAlertScreen(
            vehicle = currentVehicle,
            onBack = onBack,
            onScheduleWorkshop = onScheduleWorkshop,
            onViewHistory = onViewHistory
        )
        AppScreen.INVENTORY -> InventoryScreen(
            vehicle = currentVehicle,
            onBack = { onNavigate(AppScreen.DASHBOARD) }
        )
        AppScreen.SCANNER -> ScannerScreen(
            onScanFinished = { onNavigate(AppScreen.VEHICLE_DETAIL) }
        )
        AppScreen.ALERTS -> AlertsScreen()
        AppScreen.WORKSHOP -> WorkshopScreen(
            onNavigate = onNavigate
        )
        AppScreen.CHARTS -> ChartsScreen()
        AppScreen.PROFILE -> UserProfileScreen(
            currentUser = currentUser,
            onUpdateUser = onUpdateUser,
            onNavigateToVehicles = { onNavigate(AppScreen.VEHICLE_MANAGEMENT) },
            onNavigateToUsers = { onNavigate(AppScreen.USER_MANAGEMENT) },
            onLogout = onLogout
        )
        AppScreen.VEHICLE_MANAGEMENT -> VehicleManagementScreen(
            vehicles = vehicles,
            onAddVehicle = onAddVehicle,
            onEditVehicle = onEditVehicle,
            onDeleteVehicle = onDeleteVehicle,
            onBack = { onNavigate(AppScreen.PROFILE) }
        )
        AppScreen.USER_MANAGEMENT -> UserManagementScreen(
            onBack = { onNavigate(AppScreen.PROFILE) }
        )
        else -> {}
    }
}
