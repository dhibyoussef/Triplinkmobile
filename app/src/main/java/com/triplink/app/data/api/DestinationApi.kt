package com.triplink.app.data.api

import com.triplink.app.data.model.Destination
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface DestinationApi {

    @GET("destinations")
    suspend fun getDestinations(): List<Destination>

    @GET("destinations/{id}")
    suspend fun getDestinationById(@Path("id") id: Int): Destination

    @POST("destinations/{id}/wishlist")
    suspend fun addToWishlist(@Path("id") id: Int): Unit

    @POST("destinations/{id}/wishlist/remove")
    suspend fun removeFromWishlist(@Path("id") id: Int): Unit
}
