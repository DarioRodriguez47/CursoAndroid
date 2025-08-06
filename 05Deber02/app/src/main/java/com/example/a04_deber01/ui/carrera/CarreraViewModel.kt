package com.example.a04_deber01.ui.carrera

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a04_deber01.data.model.Jugador
import com.example.a04_deber01.repository.UniversidadRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CarreraViewModel(
    private val repository: UniversidadRepository,
    private val facultadId: Int
) : ViewModel() {


    fun getCarreras(): Flow<List<Jugador>> = repository.getCarrerasByFacultad(facultadId)

    fun insertCarrera(jugador: Jugador) = viewModelScope.launch {
        repository.insertCarrera(jugador)
    }

    fun updateCarrera(jugador: Jugador) = viewModelScope.launch {
        repository.updateCarrera(jugador)
    }

    fun deleteCarrera(carreraId: Int) = viewModelScope.launch {
        repository.deleteCarreraById(carreraId)
    }
}
