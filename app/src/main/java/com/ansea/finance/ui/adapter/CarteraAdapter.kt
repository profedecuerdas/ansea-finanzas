package com.ansea.finance.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ansea.finance.R
import com.ansea.finance.data.entity.DeudorConSaldo
import java.text.NumberFormat
import java.util.*

class CarteraAdapter(
    private val onItemClick: (DeudorConSaldo) -> Unit
) : ListAdapter<DeudorConSaldo, CarteraAdapter.DeudorViewHolder>(DeudorDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DeudorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_deudor_card, parent, false)
        return DeudorViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: DeudorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DeudorViewHolder(
        itemView: View,
        private val onItemClick: (DeudorConSaldo) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val tvNombreDeudor: TextView = itemView.findViewById(R.id.tvNombreDeudor)
        private val tvSaldoPendiente: TextView = itemView.findViewById(R.id.tvSaldoPendiente)

        fun bind(deudorConSaldo: DeudorConSaldo) {
            tvNombreDeudor.text = deudorConSaldo.deudor.nombreCompleto
            tvSaldoPendiente.text = formatCurrency(deudorConSaldo.saldoPendiente)
            
            itemView.setOnClickListener {
                onItemClick(deudorConSaldo)
            }
        }

        private fun formatCurrency(amount: Long): String {
            val format = NumberFormat.getCurrencyInstance(Locale("es", "CO"))
            return format.format(amount)
        }
    }

    class DeudorDiffCallback : DiffUtil.ItemCallback<DeudorConSaldo>() {
        override fun areItemsTheSame(oldItem: DeudorConSaldo, newItem: DeudorConSaldo): Boolean {
            return oldItem.deudor.id == newItem.deudor.id
        }

        override fun areContentsTheSame(oldItem: DeudorConSaldo, newItem: DeudorConSaldo): Boolean {
            return oldItem == newItem
        }
    }
}
