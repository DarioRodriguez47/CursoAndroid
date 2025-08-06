package com.example.a04_deber01.repository

import com.example.a04_deber01.data.local.EquipoDataStore
import com.example.a04_deber01.data.model.jugador
import com.example.a04_deber01.data.model.Equipo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class EquipodRepository {
    suspend fun getAllEquipo() = withContext(Dispatchers.IO) {
        EquipoDataStore.equipos.toList()
    }

    suspend fun getjugadoresByEquipo(equipoId: Int) = withContext(Dispatchers.IO) {
        EquipoDataStore.equipos.find { it.id == equipoId }?.jugadores ?: emptyList()
    }

    suspend fun insertEquipo(equipo: Equipo) = withContext(Dispatchers.IO) {
        EquipoDataStore.addEquipo(equipo)
    }

    suspend fun updateEquipo(equipo: Equipo) = withContext(Dispatchers.IO) {
        EquipoDataStore.updateEquipo(equipo)
    }

    suspend fun deleteEquipo(equipoId: Int) = withContext(Dispatchers.IO) {
        EquipoDataStore.deleteEquipo(equipoId)
    }

    suspend fun insertJugador(jugador: jugador, equipoId: Int) = withContext(Dispatchers.IO) {
        EquipoDataStore.addCarrera(jugador, equipoId)
    }

    suspend fun updateJugador(jugador: jugador, equipodId: Int) = withContext(Dispatchers.IO) {
        EquipoDataStore.updateCarrera(jugador, equipodId)
    }

    suspend fun deleteJugador(juegadorId: Int, equipoId: Int) = withContext(Dispatchers.IO) {
        EquipoDataStore.deleteCarrera(juegadorId, equipoId)
    }
}
