package com.triplink.app.data.repository

import com.triplink.app.data.api.AdminApi
import com.triplink.app.data.model.Destination
import com.triplink.app.data.model.User
import com.triplink.app.utils.NetworkUtils
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.utils.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AdminRepository @Inject constructor(
    private val adminApi: AdminApi,
    private val networkUtils: NetworkUtils
) {

    suspend fun getStats(): Flow<ResultWrapper<Map<String, Any>>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.getStats()
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(result.data))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun getUsers(): Flow<ResultWrapper<List<User>>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.getUsers()
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(result.data ?: emptyList()))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun getUserById(id: Int): Flow<ResultWrapper<User>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.getUserById(id)
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data?.let { user ->
                    emit(ResultWrapper.Success(user))
                } ?: emit(ResultWrapper.Error("User not found"))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun suspendUser(id: Int): Flow<ResultWrapper<Unit>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.suspendUser(id)
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(Unit))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun activateUser(id: Int): Flow<ResultWrapper<Unit>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.activateUser(id)
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(Unit))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun deleteUser(id: Int): Flow<ResultWrapper<Unit>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.deleteUser(id)
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(Unit))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun getDestinations(): Flow<ResultWrapper<List<Destination>>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.getDestinations()
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(result.data ?: emptyList()))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun createDestination(destination: Destination): Flow<ResultWrapper<Destination>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.createDestination(destination)
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data?.let { newDestination ->
                    emit(ResultWrapper.Success(newDestination))
                } ?: emit(ResultWrapper.Error("Failed to create destination"))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun updateDestination(id: Int, destination: Destination): Flow<ResultWrapper<Destination>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.updateDestination(id, destination)
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data?.let { updatedDestination ->
                    emit(ResultWrapper.Success(updatedDestination))
                } ?: emit(ResultWrapper.Error("Failed to update destination"))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun deleteDestination(id: Int): Flow<ResultWrapper<Unit>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            adminApi.deleteDestination(id)
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(Unit))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }
}