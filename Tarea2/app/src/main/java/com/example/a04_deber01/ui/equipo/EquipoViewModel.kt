    package com.example.a04_deber01.ui.equipo

    import androidx.lifecycle.ViewModel
    import androidx.lifecycle.viewModelScope
    import com.example.a04_deber01.data.model.Equipo
    import com.example.a04_deber01.repository.EquipodRepository
    import kotlinx.coroutines.launch

    class EquipoViewModel(
        private val repository: EquipodRepository
    ) : ViewModel() {

        fun insertEquipo(equipo: Equipo) = viewModelScope.launch {
            repository.insertEquipo(equipo)
        }

        fun updateEquipo(equipo: Equipo) = viewModelScope.launch {
            repository.updateEquipo(equipo)
        }

        fun deleteEquipo(equipoId: Int) = viewModelScope.launch {
            repository.deleteEquipo(equipoId)
        }
    }
