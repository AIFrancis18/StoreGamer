package com.storegamer.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.storegamer.api.RetrofitClient
import com.storegamer.databinding.FragmentCreateUserBinding
import com.storegamer.model.CreateUserRequest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CreateUserFragment : Fragment() {

    private var _binding: FragmentCreateUserBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCreateUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnCreateUser.setOnClickListener {
            createUser()
        }
    }

    private fun createUser() {
        val nombre = binding.etFirstName.text.toString().trim()
        val apellido = binding.etLastName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val contrasena = binding.etPassword.text.toString().trim()
        val rut = binding.etRut.text.toString().trim()
        val direccionDeEnvio = binding.etShippingAddress.text.toString().trim()
        val telefono = binding.etPhone.text.toString().trim()

        if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || contrasena.isEmpty()) {
            Toast.makeText(requireContext(), "Por favor, complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        binding.progress.visibility = View.VISIBLE
        binding.btnCreateUser.isEnabled = false

        val createUserRequest = CreateUserRequest(
            nombre = nombre,
            apellido = apellido,
            email = email,
            contrasena = contrasena,
            rut = if (rut.isBlank()) null else rut,
            direccionDeEnvio = if (direccionDeEnvio.isBlank()) null else direccionDeEnvio,
            telefono = if (telefono.isBlank()) null else telefono
        )

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val authService = RetrofitClient.createAuthService(requireContext())
                val authResponse = withContext(Dispatchers.IO) {
                    authService.register(createUserRequest)
                }

                Toast.makeText(requireContext(), "Usuario creado exitosamente", Toast.LENGTH_LONG).show()
                parentFragmentManager.popBackStack() // Volver a la pantalla anterior.
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error al crear el usuario: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progress.visibility = View.GONE
                binding.btnCreateUser.isEnabled = true
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
