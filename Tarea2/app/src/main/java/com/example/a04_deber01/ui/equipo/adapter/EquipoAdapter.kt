package com.example.a04_deber01.ui.equipo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a04_deber01.data.model.Equipo
import com.example.a04_deber01.databinding.ItemEquipoBinding

class EquipoAdapter(
    private val onItemClick: (Equipo) -> Unit,
    private val onDeleteClick: (Int) -> Unit,
    private val onEditClick: (Equipo) -> Unit
) : ListAdapter<Equipo, EquipoAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemEquipoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(equipo: Equipo) {
            binding.tvNombre.text = equipo.nombre
            binding.tvFechaCreacion.text = "Fecha Creación: ${equipo.fechaCreacion}"
            binding.tvActiva.text = "Activa: ${if (equipo.activa) "Sí" else "No"}"
            binding.tvNumeroJugadores.text = "Numero de jugadores: ${equipo.numeroJugadores}"
            binding.tvPresupuesto.text = "Presupuesto: $${equipo.presupuestoAnual}"

            binding.root.setOnClickListener {
                onItemClick(equipo)
            }
            binding.btnDelete.setOnClickListener {
                onDeleteClick(equipo.id)
            }
            binding.btnEdit.setOnClickListener {
                onEditClick(equipo)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEquipoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Equipo>() {
        override fun areItemsTheSame(oldItem: Equipo, newItem: Equipo) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Equipo, newItem: Equipo) = oldItem == newItem
    }
}
