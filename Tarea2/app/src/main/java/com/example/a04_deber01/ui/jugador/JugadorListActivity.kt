package com.example.a04_deber01.ui.jugador

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a04_deber01.data.model.jugador
import com.example.a04_deber01.databinding.ActivityJugadorListBinding
import com.example.a04_deber01.repository.EquipodRepository
import com.example.a04_deber01.ui.jugador.adapter.JugadorAdapter
import com.example.a04_deber01.utils.showCarreraDialog
import com.example.a04_deber01.utils.showUpdateCarreraDialog
import kotlinx.coroutines.launch

class JugadorListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityJugadorListBinding
    private lateinit var adapter: JugadorAdapter
    private lateinit var viewModel: juegadorViewModel

    private var facultadId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityJugadorListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        facultadId = intent.getIntExtra(EXTRA_FACULTAD_ID, 0)
        viewModel = juegadorViewModel(EquipodRepository(), facultadId)

        setupRecyclerView()
        setupFab()
    }

    private fun setupRecyclerView() {
        adapter = JugadorAdapter(
            onDeleteClick = { carreraId ->
                viewModel.deleteJugador(carreraId, facultadId)
                refreshData()
            },
            onEditClick = { carrera ->
                showUpdateCarreraDialog(
                    context = this,
                    jugador = carrera
                ) { nombre, anioInicio, acreditada, creditosTotales, mensualidad ->
                    viewModel.updateJuegador(
                        carrera.copy(
                            nombre = nombre,
                            anioInicio = anioInicio,
                            activo = acreditada,
                            numeroGoles = creditosTotales,
                            salario = mensualidad
                        ),
                        facultadId
                    )
                    refreshData()
                }
            }
        )

        binding.recyclerViewCarrera.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCarrera.adapter = adapter

        refreshData()
    }

    private fun setupFab() {
        binding.fabCarrera.setOnClickListener {
            showCarreraDialog(
                context = this
            ) { nombre, anioInicio, acreditada, creditosTotales, mensualidad ->
                viewModel.insertJuegador(
                    jugador(
                        id = 0,
                        nombre = nombre,
                        anioInicio = anioInicio,
                        activo = acreditada,
                        numeroGoles = creditosTotales,
                        salario = mensualidad
                    ),
                    facultadId
                )
                refreshData()
            }
        }
    }

    private fun refreshData() {
        lifecycleScope.launch {
            val carreras = viewModel.getJugadores()
            adapter.submitList(carreras)
        }
    }

    companion object {
        private const val EXTRA_FACULTAD_ID = "extra_facultad_id"

        fun newIntent(context: Context, facultadId: Int): Intent {
            return Intent(context, JugadorListActivity::class.java).apply {
                putExtra(EXTRA_FACULTAD_ID, facultadId)
            }
        }
    }
}
