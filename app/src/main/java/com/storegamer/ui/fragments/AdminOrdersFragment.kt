package com.storegamer.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.gson.JsonObject
import com.storegamer.api.RetrofitClient
import com.storegamer.databinding.FragmentAdminOrdersBinding
import com.storegamer.model.Orden
import com.storegamer.ui.adapter.OrderAdapter
import kotlinx.coroutines.launch

class AdminOrdersFragment : Fragment() {

    private var _binding: FragmentAdminOrdersBinding? = null
    private val binding get() = _binding!!

    private lateinit var orderAdapter: OrderAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAdminOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadOrders()
    }

    private fun setupRecyclerView() {
        orderAdapter = OrderAdapter(emptyList(), 
            onAcceptClick = { orden ->
                acceptOrder(orden)
            },
            onRejectClick = { orden ->
                rejectOrder(orden)
            }
        )
        binding.rvOrders.apply {
            adapter = orderAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun loadOrders() {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val ordenService = RetrofitClient.createOrdenService(requireContext())
                val orders = ordenService.listOrdenes()
                orderAdapter.updateData(orders)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al cargar las órdenes: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun acceptOrder(orden: Orden) {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val ordenService = RetrofitClient.createOrdenService(requireContext())
                val body = JsonObject().apply {
                    addProperty("orden_id", orden.id)
                }
                val updatedOrder = ordenService.crearEnvio(body)
                Toast.makeText(requireContext(), "Orden #${updatedOrder.id} ha sido aceptada y marcada como 'Enviado'", Toast.LENGTH_SHORT).show()

                // Recargar la lista para reflejar el cambio de estado
                loadOrders()

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al aceptar la orden: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun rejectOrder(orden: Orden) {
        binding.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val ordenService = RetrofitClient.createOrdenService(requireContext())
                val body = JsonObject().apply {
                    addProperty("orden_id", orden.id)
                }
                val updatedOrder = ordenService.rechazarOrden(body)
                Toast.makeText(requireContext(), "Orden #${updatedOrder.id} ha sido rechazada.", Toast.LENGTH_SHORT).show()

                // Recargar la lista para reflejar el cambio de estado
                loadOrders()

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al rechazar la orden: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}