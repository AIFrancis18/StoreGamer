package com.storegamer.api

import com.google.gson.JsonObject
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface EnvioService {
    @GET("envio")
    suspend fun listEnvios(): ResponseBody

    @POST("envio")
    suspend fun createEnvio(@Body body: JsonObject): ResponseBody

    @GET("envio/{envio_id}")
    suspend fun getEnvio(@Path("envio_id") id: Int): ResponseBody

    @PUT("envio/{envio_id}")
    suspend fun updateEnvio(
        @Path("envio_id") id: Int,
        @Body body: JsonObject
    ): ResponseBody

    @DELETE("envio/{envio_id}")
    suspend fun deleteEnvio(@Path("envio_id") id: Int): ResponseBody
}