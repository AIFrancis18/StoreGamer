package com.storegamer.api

import com.google.gson.JsonObject
import com.storegamer.model.Orden
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface OrdenService {
    @GET("orden")
    suspend fun listOrdenes(): List<Orden>

    @POST("orden")
    suspend fun createOrden(@Body body: JsonObject): ResponseBody

    @POST("create_order")
    suspend fun createOrderAlias(@Body body: JsonObject): ResponseBody

    @POST("pagar_orden")
    suspend fun pagarOrden(@Body body: JsonObject): ResponseBody

    @GET("orden/{orden_id}")
    suspend fun getOrden(@Path("orden_id") id: Int): Orden

    @PUT("orden/{orden_id}")
    suspend fun updateOrden(
        @Path("orden_id") id: Int,
        @Body body: JsonObject
    ): ResponseBody

    @DELETE("orden/{orden_id}")
    suspend fun deleteOrden(@Path("orden_id") id: Int): ResponseBody

    @POST("crear_envio")
    suspend fun crearEnvio(@Body body: JsonObject): Orden

    @POST("orden/rechazar")
    suspend fun rechazarOrden(@Body body: JsonObject): Orden
}