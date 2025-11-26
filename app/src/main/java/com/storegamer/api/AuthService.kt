package com.storegamer.api

import com.storegamer.model.AuthResponse
import com.storegamer.model.CreateUserRequest
import com.storegamer.model.LoginRequest
import com.storegamer.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * AuthService
 * Define los endpoints de autenticación de la API de Xano.
 */
interface AuthService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: CreateUserRequest): AuthResponse

    @GET("auth/me")
    suspend fun getMe(): User
}
