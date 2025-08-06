package com.example.a04_deber01.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Equipo(
    val id: Int = 0,
    val nombre: String,
    val fechaCreacion: String,
    val activa: Boolean,
    val numeroJugadores: Int,
    val presupuestoAnual: Double,
    val jugadores: List<jugador> = emptyList()
)