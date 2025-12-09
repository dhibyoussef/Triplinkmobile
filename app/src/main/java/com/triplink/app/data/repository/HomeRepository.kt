package com.triplink.app.data.repository

import com.triplink.app.data.api.HomeApi
import com.triplink.app.data.model.Destination
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.utils.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HomeRepository @Inject constructor(private val homeApi: HomeApi) {

    fun getPopularDestinations(): Flow<ResultWrapper<List<Destination>>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { homeApi.getPopularDestinations() }
        emit(result)
    }

    fun getRecommendedDestinations(): Flow<ResultWrapper<List<Destination>>> = flow {
        emit(ResultWrapper.Loading)
        val result = safeApiCall { homeApi.getRecommendedDestinations() }
        emit(result)
    }
}
