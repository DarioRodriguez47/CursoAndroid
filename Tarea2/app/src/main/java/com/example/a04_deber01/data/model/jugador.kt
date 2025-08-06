package com.example.a04_deber01.data.model

import kotlinx.serialization.Serializable

@Serializable
data class jugador(
    val id: Int = 0,
    val nombre: String,
    val anioInicio: Int,
    val activo: Boolean,
    val numeroGoles: Int,
    val salario: Double
)