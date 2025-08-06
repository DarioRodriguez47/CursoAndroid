    package com.example.a04_deber01.utils

    import android.app.AlertDialog
    import android.content.Context
    import android.view.LayoutInflater
    import com.example.a04_deber01.databinding.DialogAddJugadorBinding
    import com.example.a04_deber01.data.model.Jugador
    import com.example.a04_deber01.data.model.Equipo
    import com.example.a04_deber01.databinding.DialogAddEquipoBinding

    /**
     * Diálogo para crear nueva jugador
     */
    fun showFacultadDialog(
        context: Context,
        onSave: (String, String, Boolean, Int, Double) -> Unit
    ) {
        val binding = DialogAddEquipoBinding.inflate(LayoutInflater.from(context))

        AlertDialog.Builder(context)
            .setTitle("Nuevo Equipo")
            .setView(binding.root)
            .setPositiveButton("Guardar") { _, _ ->
                val nombre = binding.etNombre.text.toString()
                val fechaCreacion = binding.etFechaCreacion.text.toString()
                val activa = binding.cbActiva.isChecked
                val numeroJugadores = binding.etNumeroJuegadores.text.toString().toIntOrNull() ?: 0
                val presupuestoAnual = binding.etPresupuestoAnual.text.toString().toDoubleOrNull() ?: 0.0

                if (nombre.isNotEmpty() && fechaCreacion.isNotEmpty() && numeroJugadores > 0 && presupuestoAnual > 0.0) {
                    onSave(nombre, fechaCreacion, activa, numeroJugadores, presupuestoAnual)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    /**
     * Diálogo para actualizar Equipo
     */
    fun showUpdateFacultadDialog(
        context: Context,
        equipo: Equipo,
        onUpdate: (String, String, Boolean, Int, Double) -> Unit
    ) {
        val binding = DialogAddEquipoBinding.inflate(LayoutInflater.from(context))

        // Rellenamos los campos con los valores actuales
        binding.etNombre.setText(equipo.nombre)
        binding.etFechaCreacion.setText(equipo.fechaCreacion)
        binding.cbActiva.isChecked = equipo.activa
        binding.etNumeroJuegadores.setText(equipo.numeroJugadores.toString())
        binding.etPresupuestoAnual.setText(equipo.presupuestoAnual.toString())

        AlertDialog.Builder(context)
            .setTitle("Editar Facultad")
            .setView(binding.root)
            .setPositiveButton("Actualizar") { _, _ ->
                val nombre = binding.etNombre.text.toString()
                val fechaCreacion = binding.etFechaCreacion.text.toString()
                val activa = binding.cbActiva.isChecked
                val numeroDepartamentos = binding.etNumeroJuegadores.text.toString().toIntOrNull() ?: 0
                val presupuestoAnual = binding.etPresupuestoAnual.text.toString().toDoubleOrNull() ?: 0.0

                if (nombre.isNotEmpty() && fechaCreacion.isNotEmpty() && numeroDepartamentos > 0 && presupuestoAnual > 0.0) {
                    onUpdate(nombre, fechaCreacion, activa, numeroDepartamentos, presupuestoAnual)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    /**
     * Diálogo para crear nueva jugadores
     */
    fun showCarreraDialog(
        context: Context,
        onSave: (String, Int, Boolean, Int, Double) -> Unit
    ) {
        val binding = DialogAddJugadorBinding.inflate(LayoutInflater.from(context))

        AlertDialog.Builder(context)
            .setTitle("Nuevo Jugador")
            .setView(binding.root)
            .setPositiveButton("Guardar") { _, _ ->
                val nombre = binding.etNombreJugador.text.toString()
                val anioInicio = binding.etAnioInicio.text.toString().toIntOrNull() ?: 0
                val acreditada = binding.cbActivo.isChecked
                val creditosTotales = binding.etGolesTotales.text.toString().toIntOrNull() ?: 0
                val mensualidad = binding.etSalario.text.toString().toDoubleOrNull() ?: 0.0

                if (nombre.isNotEmpty() && anioInicio > 0 && creditosTotales > 0 && mensualidad > 0.0) {
                    onSave(nombre, anioInicio, acreditada, creditosTotales, mensualidad)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }



    /**
     * Diálogo para actualizar jugadores
     */
    fun showUpdateCarreraDialog(
        context: Context,
        jugador: Jugador,
        onUpdate: (String, Int, Boolean, Int, Double) -> Unit
    ) {
        val binding = DialogAddJugadorBinding.inflate(LayoutInflater.from(context))

        // Rellenamos los campos con los valores actuales
        binding.etNombreJugador.setText(jugador.nombre)
        binding.etAnioInicio.setText(jugador.anioUnionJugador.toString())
        binding.cbActivo.isChecked = jugador.activo
        binding.etGolesTotales.setText(jugador.numeroGoles.toString())
        binding.etSalario.setText(jugador.numeroGoles.toString())

        AlertDialog.Builder(context)
            .setTitle("Editar jugador")
            .setView(binding.root)
            .setPositiveButton("Actualizar") { _, _ ->
                val nombre = binding.etNombreJugador.text.toString()
                val anioInicio = binding.etAnioInicio.text.toString().toIntOrNull() ?: 0
                val acreditada = binding.cbActivo.isChecked
                val creditosTotales = binding.etGolesTotales.text.toString().toIntOrNull() ?: 0
                val mensualidad = binding.etSalario.text.toString().toDoubleOrNull() ?: 0.0

                if (nombre.isNotEmpty() && anioInicio > 0 && creditosTotales > 0 && mensualidad > 0.0) {
                    onUpdate(nombre, anioInicio, acreditada, creditosTotales, mensualidad)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
