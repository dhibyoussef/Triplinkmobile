package com.triplink.app.data.api

import com.triplink.app.data.model.User
import retrofit2.http.*

interface UserApi {
    @GET("users/profile")
    suspend fun getProfile(): User

    @PUT("users/profile")
    suspend fun updateProfile(@Body user: User): User

    @POST("users/change-password")
    suspend fun changePassword(@Body request: Map<String, String>): Map<String, String>
}
