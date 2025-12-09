package com.triplink.app.data.repository

import com.triplink.app.data.api.DestinationApi
import com.triplink.app.data.model.Destination
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.utils.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class DestinationRepository @Inject constructor(private val destinationApi: DestinationApi) {

    fun getDestinations(): Flow<ResultWrapper<List<Destination>>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { destinationApi.getDestinations() }
        emit(result)
    }

    fun getDestinationById(id: Int): Flow<ResultWrapper<Destination>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { destinationApi.getDestinationById(id) }
        emit(result)
    }

    fun addToWishlist(id: Int): Flow<ResultWrapper<Unit>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { destinationApi.addToWishlist(id) }
        emit(result)
    }

    fun removeFromWishlist(id: Int): Flow<ResultWrapper<Unit>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { destinationApi.removeFromWishlist(id) }
        emit(result)
    }
}
