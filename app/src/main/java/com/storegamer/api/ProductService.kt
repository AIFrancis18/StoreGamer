package com.storegamer.api // Paquete del servicio de productos

import com.storegamer.model.* // Importar todos los modelos
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.PUT
import retrofit2.http.DELETE
import retrofit2.http.PATCH

/**
 * ProductService
 * Endpoints de productos, usuarios, etc.
 * Base URL usada: ApiConfig.storeBaseUrl
 */
interface ProductService {
    @GET("producto")
    suspend fun getProducts(): List<Product>

    @GET("producto")
    suspend fun getProductsRaw(): okhttp3.ResponseBody

    @POST("producto")
    suspend fun createProduct(@Body request: CreateProductRequest): CreateProductResponse

    @GET("producto/{producto_id}")
    suspend fun getProduct(@Path("producto_id") id: Int): Product

    @PUT("producto/{producto_id}")
    suspend fun updateProduct(
        @Path("producto_id") id: Int,
        @Body body: com.google.gson.JsonObject
    ): Product

    @DELETE("producto/{producto_id}")
    suspend fun deleteProduct(@Path("producto_id") id: Int): okhttp3.ResponseBody

    @GET("lista_users")
    suspend fun getUsers(): List<User>

    @PATCH("user/{user_id}")
    suspend fun updateUser(
        @Path("user_id") id: Int,
        @Body body: com.google.gson.JsonObject
    ): User

    // Endpoints para bloquear y desbloquear usuarios
    @POST("user/{user_id}/ban")
    suspend fun banUser(@Path("user_id") id: Int): User

    @POST("user/{user_id}/unban")
    suspend fun unbanUser(@Path("user_id") id: Int): User
}