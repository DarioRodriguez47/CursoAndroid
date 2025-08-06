package com.example.a04_deber01.data.local

import androidx.room.*
import com.example.a04_deber01.data.model.Jugador
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDao {

    @Query("SELECT * FROM carreras WHERE facultad_id = :jugadorId")
    fun getJugadoresByFacultad(jugadorId: Int): Flow<List<Jugador>>

    @Insert
    suspend fun insertJugador(jugador: Jugador)

    @Update
    suspend fun updateJugador(jugador: Jugador)

    @Query("DELETE FROM carreras WHERE id = :jugadorId")
    suspend fun deleteJugadorById(jugadorId: Int)
}