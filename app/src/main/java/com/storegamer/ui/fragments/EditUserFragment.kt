package com.storegamer.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.gson.JsonNull
import com.google.gson.JsonObject
import com.storegamer.R
import com.storegamer.api.RetrofitClient
import com.storegamer.databinding.FragmentEditUserBinding
import com.storegamer.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.HttpException

class EditUserFragment : Fragment() {

    private var _binding: FragmentEditUserBinding? = null
    private val binding get() = _binding!!

    private var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        user = arguments?.getParcelable(ARG_USER)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditUserBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRoleDropdown()

        user?.let {
            binding.etUserName.setText(it.name)
            binding.etUserApellido.setText(it.apellido)
            binding.etUserEmail.setText(it.email)
            binding.actvUserRole.setText(it.role, false)
            binding.etUserRut.setText(it.rut)
            binding.etUserDireccion.setText(it.direccionDeEnvio)
            binding.etUserTelefono.setText(it.telefono)
        }

        binding.btnSaveUser.setOnClickListener {
            saveUserChanges()
        }
    }

    private fun setupRoleDropdown() {
        val roles = listOf("member", "admin")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, roles)
        binding.actvUserRole.setAdapter(adapter)
    }

    private fun saveUserChanges() {
        val updatedName = binding.etUserName.text.toString().trim()
        
        val email = binding.etUserEmail.text.toString()
        val apellido = binding.etUserApellido.text.toString().trim()
        val role = binding.actvUserRole.text.toString()
        val rut = binding.etUserRut.text.toString().trim()
        val direccion = binding.etUserDireccion.text.toString().trim()
        val telefono = binding.etUserTelefono.text.toString().trim()

        if (updatedName.isBlank()) {
            Toast.makeText(requireContext(), "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show()
            return
        }

        user?.let { currentUser ->
            binding.btnSaveUser.isEnabled = false

            lifecycleScope.launch {
                try {
                    val productService = RetrofitClient.createProductService(requireContext())

                    val updatedBody = JsonObject().apply {
                        addProperty("name", updatedName)
                        addProperty("email", email)
                        addProperty("role", role)
                        addProperty("estado", currentUser.estado ?: "activo")

                        if (apellido.isBlank()) add("apellido", JsonNull.INSTANCE) else addProperty("apellido", apellido)
                        if (rut.isBlank()) add("rut", JsonNull.INSTANCE) else addProperty("rut", rut)
                        if (direccion.isBlank()) add("direccion_de_envio", JsonNull.INSTANCE) else addProperty("direccion_de_envio", direccion)
                        if (telefono.isBlank()) add("telefono", JsonNull.INSTANCE) else addProperty("telefono", telefono)
                    }

                    val updatedUser = withContext(Dispatchers.IO) {
                        productService.updateUser(currentUser.id, updatedBody)
                    }

                    Toast.makeText(requireContext(), "¡Usuario '${updatedUser.name}' actualizado con éxito!", Toast.LENGTH_LONG).show()

                    parentFragmentManager.popBackStack()

                } catch (e: Exception) {
                    var errorMessage = e.localizedMessage ?: "Error desconocido"
                    if (e is HttpException) {
                        val errorBody = e.response()?.errorBody()?.string()
                        if (!errorBody.isNullOrBlank()) {
                            errorMessage = errorBody
                        }
                    }
                    withContext(Dispatchers.Main) {
                        MaterialAlertDialogBuilder(requireContext())
                            .setTitle("Error Detallado de la API")
                            .setMessage(errorMessage)
                            .setPositiveButton("Entendido", null)
                            .show()
                    }
                } finally {
                    binding.btnSaveUser.isEnabled = true
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_USER = "user_arg"

        fun newInstance(user: User): EditUserFragment {
            val fragment = EditUserFragment()
            val args = Bundle()
            args.putParcelable(ARG_USER, user)
            fragment.arguments = args
            return fragment
        }
    }
}
