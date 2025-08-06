package com.example.a04_deber01.ui.jugador

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a04_deber01.data.model.jugador
import com.example.a04_deber01.repository.EquipodRepository
import kotlinx.coroutines.launch

class juegadorViewModel(
    private val repository: EquipodRepository,
    private val facultadId: Int
) : ViewModel() {

    suspend fun getJugadores() = repository.getjugadoresByEquipo(facultadId)

    fun insertJuegador(jugador: jugador, equipoId: Int) = viewModelScope.launch {
        repository.insertJugador(jugador, equipoId)
    }

    fun updateJuegador(jugador: jugador, equipoId: Int) = viewModelScope.launch {
        repository.updateJugador(jugador, equipoId)
    }

    fun deleteJugador(carreraId: Int, equipoId: Int) = viewModelScope.launch {
        repository.deleteJugador(carreraId, equipoId)
    }
}
