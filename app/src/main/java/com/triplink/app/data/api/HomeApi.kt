package com.triplink.app.data.api

import com.triplink.app.data.model.Destination
import retrofit2.http.GET

interface HomeApi {

    @GET("destinations/popular")
    suspend fun getPopularDestinations(): List<Destination>

    @GET("destinations/recommended")
    suspend fun getRecommendedDestinations(): List<Destination>
}
