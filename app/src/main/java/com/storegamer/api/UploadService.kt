package com.storegamer.api // Paquete del servicio de subida de imágenes

// ¡IMPORTANTE! Asegúrate de tener esta importación, ya que la usaremos en la respuesta.
import com.storegamer.model.ProductImage
import okhttp3.MultipartBody // Import para construir partes multipart (archivo)
import retrofit2.http.Multipart // Import para indicar que el endpoint usa multipart/form-data
import retrofit2.http.POST // Import de anotación para métodoo HTTP POST
import retrofit2.http.Part // Import para anotación de parámetro de parte

/**
 * UploadService
 * Servicio para subir imágenes a Xano usando multipart/form-data.
 */
interface UploadService {

    @Multipart
    @POST("upload_product_image")
    suspend fun uploadImage(
        @Part image: MultipartBody.Part
    ): List<ProductImage>
}
