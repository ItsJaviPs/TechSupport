package com.cesur.techsupport.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.cesur.techsupport.R
import com.cesur.techsupport.databinding.ItemIncidenciaBinding
import com.cesur.techsupport.model.Incidencia
import com.cesur.techsupport.util.mostrarEstado

class IncidenciaAdapter(
    private val onClick: (Incidencia) -> Unit
) : ListAdapter<Incidencia, IncidenciaAdapter.IncidenciaViewHolder>(IncidenciaDiffCallback()) {

    class IncidenciaViewHolder(val binding: ItemIncidenciaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncidenciaViewHolder {
        val binding = ItemIncidenciaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return IncidenciaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncidenciaViewHolder, position: Int) {
        val incidencia = getItem(position)
        holder.binding.imgIncidencia.setImageResource(incidencia.imagen)
        holder.binding.txtTitulo.text = incidencia.titulo
        holder.binding.txtEquipo.text = incidencia.equipoAula
        holder.binding.txtFechaHora.text = holder.itemView.context.getString(
            R.string.fecha_hora_lista, incidencia.fecha, incidencia.hora
        )
        holder.binding.txtEstado.mostrarEstado(incidencia.resuelta)
        holder.itemView.setOnClickListener { onClick(incidencia) }
    }

    class IncidenciaDiffCallback : DiffUtil.ItemCallback<Incidencia>() {
        override fun areItemsTheSame(oldItem: Incidencia, newItem: Incidencia): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Incidencia, newItem: Incidencia): Boolean {
            return oldItem == newItem
        }
    }
}
