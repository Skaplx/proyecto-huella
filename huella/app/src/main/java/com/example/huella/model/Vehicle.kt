package com.example.huella.model

enum class VehicleStatus {
    AL_DIA, POR_VENCER, VENCIDO
}

data class Vehicle(
    val id: String,
    val code: String, // e.g. "B-1", "R-2", "Q-3"
    val name: String, // e.g. "Bomba", "Rescate", "Escala"
    val status: VehicleStatus,
    val maintenanceInfo: String, // e.g. "Próxima mantención en 48 días"
    val extraInfo: String? = null, // e.g. "donado" or specific notes
    val details: String = "Detalles técnicos, inventario de material mayor, bomba centrifugal, mangueras de 70mm y 50mm, equipo autónomo.",
    val patente: String = "ABCD-12",
    val year: String = "2020",
    val mileage: String = "45.000 km",
    val company: String = "2ª Compañía"
)
