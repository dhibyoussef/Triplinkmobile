package com.triplink.app.data.repository

import com.triplink.app.data.api.AuthApi
import com.triplink.app.data.local.UserDao
import com.triplink.app.data.model.LoginRequest
import com.triplink.app.data.model.LoginResponse
import com.triplink.app.data.model.RegisterRequest
import com.triplink.app.utils.NetworkUtils
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.utils.safeApiCall
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val authApi: AuthApi,
    private val userDao: UserDao,
    private val networkUtils: NetworkUtils
) {

    suspend fun login(email: String, password: String): Flow<ResultWrapper<LoginResponse>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            authApi.login(LoginRequest(email, password))
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data.user.let { userDao.insertUser(it) }
                emit(ResultWrapper.Success(result.data))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String,
        travelStyles: List<String>,
        interests: List<String>
    ): Flow<ResultWrapper<LoginResponse>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            authApi.register(RegisterRequest(email, password, firstName, lastName, phone, travelStyles, interests))
        }

        when (result) {
            is ResultWrapper.Success -> {
                result.data.user.let { userDao.insertUser(it) }
                emit(ResultWrapper.Success(result.data))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun logout(): Flow<ResultWrapper<Unit>> = flow {
        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            authApi.logout()
        }

        when (result) {
            is ResultWrapper.Success -> {
                userDao.deleteAllUsers()
                emit(ResultWrapper.Success(Unit))
            }
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }

    suspend fun getCurrentUser() = userDao.getCurrentUser()

    suspend fun forgotPassword(email: String): Flow<ResultWrapper<Map<String, String>>> = flow {
        if (!networkUtils.isNetworkAvailable()) {
            emit(ResultWrapper.Error("No internet connection"))
            return@flow
        }

        emit(ResultWrapper.Loading)

        val result = safeApiCall {
            authApi.forgotPassword(mapOf("email" to email))
        }

        when (result) {
            is ResultWrapper.Success -> emit(ResultWrapper.Success(result.data))
            is ResultWrapper.Error -> emit(ResultWrapper.Error(result.message))
            else -> {}
        }
    }
}
