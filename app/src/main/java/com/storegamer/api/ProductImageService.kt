package com.storegamer.api

import com.google.gson.JsonObject
import com.storegamer.model.ProductImage
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductImageService {
    @GET("producto_image")
    suspend fun listImages(): List<ProductImage>

    @POST("producto_image")
    suspend fun createImage(@Body body: JsonObject): ProductImage

    @GET("producto_image/{producto_image_id}")
    suspend fun getImage(@Path("producto_image_id") id: Int): ProductImage

    @PUT("producto_image/{producto_image_id}")
    suspend fun updateImage(
        @Path("producto_image_id") id: Int,
        @Body body: JsonObject
    ): ProductImage

    @DELETE("producto_image/{producto_image_id}")
    suspend fun deleteImage(@Path("producto_image_id") id: Int): ResponseBody
}