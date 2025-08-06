package com.example.a04_deber01.ui.jugador.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a04_deber01.data.model.jugador
import com.example.a04_deber01.databinding.ItemJugadorBinding

class JugadorAdapter(
    private val onDeleteClick: (Int) -> Unit,
    private val onEditClick: (jugador) -> Unit
) : ListAdapter<jugador, JugadorAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemJugadorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(jugador: jugador) {
            binding.tvNombreJuegador.text = jugador.nombre
            binding.tvAnioInicio.text = "Año Inicio: ${jugador.anioInicio}"
            binding.tvActivo.text = "Activo: ${if (jugador.activo) "Sí" else "No"}"
            binding.tvCreditosTotales.text = "Créditos: ${jugador.numeroGoles}"
            binding.tvMensualidad.text = "Salario: $${jugador.salario}"

            binding.btnDeleteCarrera.setOnClickListener {
                onDeleteClick(jugador.id)
            }
            binding.btnEditCarrera.setOnClickListener {
                onEditClick(jugador)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemJugadorBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<jugador>() {
        override fun areItemsTheSame(oldItem: jugador, newItem: jugador) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: jugador, newItem: jugador) = oldItem == newItem
    }
}
