package com.triplink.app.data.api

import com.triplink.app.data.model.LoginRequest
import com.triplink.app.data.model.LoginResponse
import com.triplink.app.data.model.RegisterRequest
import com.triplink.app.data.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): LoginResponse

    @POST("auth/logout")
    suspend fun logout(): Unit

    @POST("auth/forgot-password")
    suspend fun forgotPassword(@Body request: Map<String, String>): Map<String, String>

    @GET("auth/me")
    suspend fun getCurrentUser(): User
}
