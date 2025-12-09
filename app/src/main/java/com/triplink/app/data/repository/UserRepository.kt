package com.triplink.app.data.repository

import com.triplink.app.data.api.UserApi
import com.triplink.app.data.local.UserDao
import com.triplink.app.data.model.User
import com.triplink.app.utils.NetworkUtils
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.utils.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userApi: UserApi,
    private val userDao: UserDao,
    private val networkUtils: NetworkUtils
) {

    suspend fun getProfile(): Flow<ResultWrapper<User>> = flow {
        // Try local first
        val localUser = userDao.getCurrentUser()
        if (localUser != null) {
            emit(ResultWrapper.Success(localUser))
        }

        if (!networkUtils.isNetworkAvailable()) {
            if (localUser == null) {
                emit(ResultWrapper.Error("No internet connection and no cached data"))
            }
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            userApi.getProfile()
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data?.let { user ->
                    userDao.insertUser(user)
                    emit(ResultWrapper.Success(user))
                } ?: emit(ResultWrapper.Error("User not found"))
            }
            is ResultWrapper.Error -> {
                if (localUser != null) {
                    emit(ResultWrapper.Success(localUser))
                } else {
                    emit(ResultWrapper.Error(result.message))
                }
            }
            else -> {}
        }
    }

    suspend fun updateProfile(user: User): Flow<ResultWrapper<User>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            userApi.updateProfile(user)
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data?.let { updatedUser ->
                    userDao.insertUser(updatedUser)
                    emit(ResultWrapper.Success(updatedUser))
                } ?: emit(ResultWrapper.Error("Failed to update profile"))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun changePassword(
        currentPassword: String,
        newPassword: String
    ): Flow<ResultWrapper<Map<String, String>>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            userApi.changePassword(mapOf(
                "currentPassword" to currentPassword,
                "newPassword" to newPassword
            ))
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(result.data))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }
}