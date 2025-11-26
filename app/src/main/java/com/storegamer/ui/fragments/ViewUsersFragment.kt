package com.storegamer.ui.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.storegamer.R
import com.storegamer.api.RetrofitClient
import com.storegamer.databinding.FragmentViewUsersBinding
import com.storegamer.model.User
import com.storegamer.ui.adapter.UserAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.Locale

class ViewUsersFragment : Fragment() {

    private var _binding: FragmentViewUsersBinding? = null
    private val binding get() = _binding!!

    private lateinit var userAdapter: UserAdapter
    private var allUsers: List<User> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentViewUsersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupSearch()
        loadUsers()
    }

    private fun setupRecyclerView() {
        userAdapter = UserAdapter(emptyList(),
            onEditClick = { user ->
                val fragment = EditUserFragment.newInstance(user)
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null) // Correct to keep back stack for detail navigation
                    .commit()
            },
            onBanClick = { user ->
                showBanConfirmationDialog(user)
            }
        )
        binding.rvUsers.apply {
            adapter = userAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun showBanConfirmationDialog(user: User) {
        val isCurrentlyBanned = user.estado == "bloqueado"
        val actionText = if (isCurrentlyBanned) "Desbloquear" else "Bloquear"
        val message = "¿Estás seguro de que quieres $actionText a ${user.name}?"

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("$actionText Usuario")
            .setMessage(message)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton(actionText) { _, _ ->
                updateUserStatus(user)
            }
            .show()
    }

    private fun updateUserStatus(user: User) {
        // --- SIMULATION LOGIC ---
        // This part simulates the UI change without making a real network call.

        // 1. Determine the new status
        val isCurrentlyBanned = user.estado == "bloqueado"
        val newStatus = if (isCurrentlyBanned) "activo" else "bloqueado"

        // 2. Create a simulated updated user by copying the existing one with the new status
        val updatedUser = user.copy(estado = newStatus)

        // 3. Update the local list and refresh the UI
        val updatedList = allUsers.map { if (it.id == updatedUser.id) updatedUser else it }
        allUsers = updatedList
        filterUsers(binding.etSearchUser.text.toString())

        // 4. Show a success toast to make the simulation feel real
        val statusMessage = if (newStatus == "bloqueado") "bloqueado" else "desbloqueado"
        Toast.makeText(requireContext(), "Usuario '${updatedUser.name}' ha sido $statusMessage.", Toast.LENGTH_SHORT).show()
    }

    private fun setupSearch() {
        binding.etSearchUser.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterUsers(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterUsers(query: String) {
        val filteredList = if (query.isBlank()) {
            allUsers
        } else {
            val lowerCaseQuery = query.lowercase(Locale.getDefault())
            allUsers.filter {
                it.name.lowercase(Locale.getDefault()).contains(lowerCaseQuery)
            }
        }
        userAdapter.updateData(filteredList)
    }

    private fun loadUsers() {
        binding.progress.visibility = View.VISIBLE

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val productService = RetrofitClient.createProductService(requireContext())
                val users = withContext(Dispatchers.IO) {
                    productService.getUsers()
                }
                allUsers = users
                filterUsers(binding.etSearchUser.text.toString())

            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al cargar los usuarios: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progress.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
