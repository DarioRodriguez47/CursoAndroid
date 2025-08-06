package com.example.a04_deber01.repository

import com.example.a04_deber01.data.local.JugadorDao
import com.example.a04_deber01.data.local.EquipoDao
import com.example.a04_deber01.data.model.Jugador
import com.example.a04_deber01.data.model.Facultad
import kotlinx.coroutines.flow.Flow

class UniversidadRepository(
    private val equipoDao: EquipoDao,
    private val jugadorDao: JugadorDao
) {
    // Facultades
    fun getAllFacultades(): Flow<List<Facultad>> = equipoDao.getAllFacultades()
    suspend fun insertFacultad(facultad: Facultad) = equipoDao.insertFacultad(facultad)
    suspend fun updateFacultad(facultad: Facultad) = equipoDao.updateFacultad(facultad)
    suspend fun deleteFacultadById(facultadId: Int) = equipoDao.deleteFacultadById(facultadId)

    // Carreras
     fun getCarrerasByFacultad(facultadId: Int): Flow<List<Jugador>> = jugadorDao.getJugadoresByFacultad(facultadId)
    suspend fun insertCarrera(jugador: Jugador) = jugadorDao.insertJugador(jugador)
    suspend fun updateCarrera(jugador: Jugador) = jugadorDao.updateJugador(jugador)
    suspend fun deleteCarreraById(carreraId: Int) = jugadorDao.deleteJugadorById(carreraId)
}