package com.storegamer.api

import com.google.gson.JsonObject
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CarritoService {
    @GET("carrito")
    suspend fun listCarrito(): ResponseBody

    @POST("carrito")
    suspend fun createCarrito(@Body body: JsonObject): ResponseBody

    @GET("carrito/{carrito_id}")
    suspend fun getCarrito(@Path("carrito_id") id: Int): ResponseBody

    @PUT("carrito/{carrito_id}")
    suspend fun updateCarrito(
        @Path("carrito_id") id: Int,
        @Body body: JsonObject
    ): ResponseBody

    @DELETE("carrito/{carrito_id}")
    suspend fun deleteCarrito(@Path("carrito_id") id: Int): ResponseBody
}