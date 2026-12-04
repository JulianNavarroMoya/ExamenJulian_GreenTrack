package com.example.examenjulian_greentrack

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.examenjulian_greentrack.databinding.ItemPlantaBinding

// Adaptador de la lista de plantas
class PlantaAdapter(
    private val alPulsarPlanta: (Planta) -> Unit
) : ListAdapter<Planta, PlantaAdapter.PlantaViewHolder>(DiffCallback) {

    // Guarda las vistas de una tarjeta de la lista
    class PlantaViewHolder(val binding: ItemPlantaBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val binding = ItemPlantaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PlantaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        val planta = getItem(position)

        holder.binding.imagenPlanta.setImageResource(planta.imagen)
        holder.binding.imagenPlanta.contentDescription = planta.nombre
        holder.binding.nombrePlanta.text = planta.nombre
        holder.binding.ubicacionPlanta.text = planta.ubicacion
        holder.binding.textoRiego.text = holder.itemView.context.getString(
            R.string.ultimo_riego,
            formatearRiego(planta.fechaUltimoRiego, planta.horaUltimoRiego)
        )

        val esSaludable = planta.estadoSalud == EstadoSalud.SALUDABLE
        holder.binding.estadoSalud.text = holder.itemView.context.getString(
            if (esSaludable) R.string.estado_saludable else R.string.estado_necesita_atencion
        )
        holder.binding.estadoSalud.setBackgroundResource(
            if (esSaludable) R.drawable.bg_status_healthy else R.drawable.bg_status_warning
        )
        holder.binding.estadoSalud.setTextColor(
            holder.itemView.context.getColor(
                if (esSaludable) R.color.exito_texto else R.color.aviso_texto
            )
        )
        holder.binding.root.setOnClickListener { alPulsarPlanta(planta) }
    }

    object DiffCallback : DiffUtil.ItemCallback<Planta>() { // DiffUtil indica cuándo cambia una planta
        override fun areItemsTheSame(oldItem: Planta, newItem: Planta): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Planta, newItem: Planta): Boolean =
            oldItem == newItem
    }
}
