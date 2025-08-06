package com.example.a04_deber01.ui.carrera.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a04_deber01.data.model.Jugador
import com.example.a04_deber01.databinding.ItemCarreraBinding

class CarreraAdapter(
    private val onDeleteClick: (Int) -> Unit,
    private val onEditClick: (Jugador) -> Unit
) : ListAdapter<Jugador, CarreraAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemCarreraBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(jugador: Jugador) {
            binding.tvNombreCarrera.text = jugador.nombre
            binding.tvAnioInicio.text = "Año Inicio: ${jugador.anioInicio}"
            binding.tvAcreditada.text = "Acreditada: ${if (jugador.acreditada) "Sí" else "No"}"
            binding.tvCreditosTotales.text = "Créditos: ${jugador.creditosTotales}"
            binding.tvMensualidad.text = "Mensualidad: $${jugador.mensualidad}"

            binding.btnDeleteCarrera.setOnClickListener {
                onDeleteClick(jugador.id)
            }
            binding.btnEditCarrera.setOnClickListener {
                onEditClick(jugador)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCarreraBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Jugador>() {
        override fun areItemsTheSame(oldItem: Jugador, newItem: Jugador) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Jugador, newItem: Jugador) = oldItem == newItem
    }
}
