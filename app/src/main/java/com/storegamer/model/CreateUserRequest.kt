package com.storegamer.model

import com.google.gson.annotations.SerializedName

data class CreateUserRequest(
    @SerializedName("nombre")
    val nombre: String,

    @SerializedName("apellido")
    val apellido: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("contrasena")
    val contrasena: String,

    @SerializedName("rut")
    val rut: String? = null,

    @SerializedName("direccion_de_envio")
    val direccionDeEnvio: String? = null,

    @SerializedName("telefono")
    val telefono: String? = null
)
