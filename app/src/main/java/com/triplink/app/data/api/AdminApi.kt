package com.triplink.app.data.api

import com.triplink.app.data.model.Destination
import com.triplink.app.data.model.User
import retrofit2.http.*

interface AdminApi {
    @GET("admin/stats")
    suspend fun getStats(): Map<String, Any>

    @GET("admin/users")
    suspend fun getUsers(): List<User>

    @GET("admin/users/{id}")
    suspend fun getUserById(@Path("id") id: Int): User

    @POST("admin/users/{id}/suspend")
    suspend fun suspendUser(@Path("id") id: Int): Unit

    @POST("admin/users/{id}/activate")
    suspend fun activateUser(@Path("id") id: Int): Unit

    @DELETE("admin/users/{id}")
    suspend fun deleteUser(@Path("id") id: Int): Unit

    @GET("admin/destinations")
    suspend fun getDestinations(): List<Destination>

    @POST("admin/destinations")
    suspend fun createDestination(@Body destination: Destination): Destination

    @PUT("admin/destinations/{id}")
    suspend fun updateDestination(
        @Path("id") id: Int,
        @Body destination: Destination
    ): Destination

    @DELETE("admin/destinations/{id}")
    suspend fun deleteDestination(@Path("id") id: Int): Unit
}
