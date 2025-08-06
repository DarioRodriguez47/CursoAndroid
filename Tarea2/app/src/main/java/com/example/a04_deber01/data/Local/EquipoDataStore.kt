package com.example.a04_deber01.data.local

import com.example.a04_deber01.data.model.jugador
import com.example.a04_deber01.data.model.Equipo

object EquipoDataStore {
    private var equipoIdCounter = 1
    private var carreraIdCounter = 1

    val equipos = mutableListOf<Equipo>()

    // Facultades
    fun addEquipo(equipo: Equipo): Boolean {
        val newFacultad = equipo.copy(id = equipoIdCounter++)
        equipos.add(newFacultad)
        return true
    }

    fun updateEquipo(equipo: Equipo): Boolean {
        val index = equipos.indexOfFirst { it.id == equipo.id }
        return if (index != -1) {
            equipos[index] = equipo
            true
        } else false
    }

    fun deleteEquipo(equipoId: Int): Boolean {
        val index = equipos.indexOfFirst { it.id == equipoId }
        return if (index != -1) {
            equipos.removeAt(index)
            true
        } else false
    }

    // Carreras
    fun addCarrera(jugador: jugador, equipoId: Int): Boolean {
        val equipoIndex = equipos.indexOfFirst { it.id == equipoId }
        if (equipoIndex != -1) {
            val newjuegador = jugador.copy(id = carreraIdCounter++)
            equipos[equipoIndex] = equipos[equipoIndex].copy(
                jugadores = equipos[equipoIndex].jugadores + newjuegador
            )
            return true
        }
        return false
    }

    fun updateCarrera(jugador: jugador, equipodId: Int): Boolean {
        val equipoIndex = equipos.indexOfFirst { it.id == equipodId }
        if (equipoIndex != -1) {
            val jugadoresActualizadas = equipos[equipoIndex].jugadores.map {
                if (it.id == jugador.id) jugador else it
            }
            equipos[equipoIndex] = equipos[equipoIndex].copy(
                jugadores = jugadoresActualizadas
            )
            return true
        }
        return false
    }

    fun deleteCarrera(jugadorId: Int, equipoId: Int): Boolean {
        val equipoIndex = equipos.indexOfFirst { it.id == equipoId }
        if (equipoIndex != -1) {
            val jugadoresActualizados = equipos[equipoIndex].jugadores.filter {
                it.id != jugadorId
            }
            equipos[equipoIndex] = equipos[equipoIndex].copy(
                jugadores = jugadoresActualizados
            )
            return true
        }
        return false
    }
}
