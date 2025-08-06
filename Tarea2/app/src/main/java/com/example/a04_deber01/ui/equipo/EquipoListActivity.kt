package com.example.a04_deber01.ui.equipo

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a04_deber01.data.model.Equipo
import com.example.a04_deber01.databinding.ActivityEquipoListBinding
import com.example.a04_deber01.repository.EquipodRepository
import com.example.a04_deber01.ui.jugador.JugadorListActivity
import com.example.a04_deber01.ui.equipo.adapter.EquipoAdapter
import com.example.a04_deber01.utils.showFacultadDialog
import com.example.a04_deber01.utils.showUpdateFacultadDialog
import kotlinx.coroutines.launch

class EquipoListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEquipoListBinding
    private val repository = EquipodRepository()
    private val viewModel = EquipoViewModel(repository)
    private lateinit var adapter: EquipoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEquipoListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupFab()
    }

    private fun setupRecyclerView() {
        adapter = EquipoAdapter(
            onItemClick = { facultad ->
                startActivity(
                    JugadorListActivity.newIntent(this, facultad.id)
                )
            },
            onDeleteClick = { facultadId ->
                viewModel.deleteEquipo(facultadId)
                refreshData()
            },
            onEditClick = { facultad ->
                showUpdateFacultadDialog(
                    context = this,
                    equipo = facultad
                ) { nombre, fechaCreacion, activa, numeroDepartamentos, presupuestoAnual ->
                    viewModel.updateEquipo(
                        facultad.copy(
                            nombre = nombre,
                            fechaCreacion = fechaCreacion,
                            activa = activa,
                            numeroJugadores = numeroDepartamentos,
                            presupuestoAnual = presupuestoAnual
                        )
                    )
                    refreshData()
                }
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@EquipoListActivity)
            adapter = this@EquipoListActivity.adapter
        }
        refreshData()
    }

    private fun refreshData() {
        lifecycleScope.launch {
            val facultades = repository.getAllEquipo()
            adapter.submitList(facultades)
        }
    }

    private fun setupFab() {
        binding.fab.setOnClickListener {
            showFacultadDialog(
                context = this
            ) { nombre, fechaCreacion, activa, numeroDepartamentos, presupuestoAnual ->
                viewModel.insertEquipo(
                    Equipo(
                        id = 0,
                        nombre = nombre,
                        fechaCreacion = fechaCreacion,
                        activa = activa,
                        numeroJugadores = numeroDepartamentos,
                        presupuestoAnual = presupuestoAnual
                    )
                )
                refreshData()
            }
        }
    }

    companion object {
        fun newIntent(context: Context): Intent {
            return Intent(context, EquipoListActivity::class.java)
        }
    }
}
