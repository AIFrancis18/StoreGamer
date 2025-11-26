package com.storegamer.model

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Orden(
    val id: Int,
    val created_at: Long,
    val user_id: Int,
    val total: Double,
    val estado: String,
    val productos: List<ProductoOrden>?
) : Parcelable

@Parcelize
data class ProductoOrden(
    val id: Int,
    val created_at: Long,
    val producto_id: Int,
    val orden_id: Int,
    val cantidad: Int,
    val precio_unitario: Double
) : Parcelable
