package com.storegamer.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.storegamer.databinding.ItemOrderBinding
import com.storegamer.model.Orden

class OrderAdapter(
    private var ordenes: List<Orden>,
    private val onAcceptClick: (Orden) -> Unit,
    private val onRejectClick: (Orden) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding, onAcceptClick, onRejectClick)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(ordenes[position])
    }

    override fun getItemCount(): Int = ordenes.size

    fun updateData(newOrdenes: List<Orden>) {
        ordenes = newOrdenes
        notifyDataSetChanged()
    }

    class OrderViewHolder(
        private val binding: ItemOrderBinding,
        private val onAcceptClick: (Orden) -> Unit,
        private val onRejectClick: (Orden) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(orden: Orden) {
            binding.tvOrderId.text = orden.id.toString()
            binding.tvUserId.text = orden.user_id.toString()
            binding.tvOrderTotal.text = String.format("$%.2f", orden.total)
            binding.tvOrderStatus.text = orden.estado

            if (orden.estado.equals("pendiente", ignoreCase = true)) {
                binding.llOrderActions.visibility = View.VISIBLE
                binding.btnAcceptOrder.setOnClickListener { onAcceptClick(orden) }
                binding.btnRejectOrder.setOnClickListener { onRejectClick(orden) }
            } else {
                binding.llOrderActions.visibility = View.GONE
            }
        }
    }
}