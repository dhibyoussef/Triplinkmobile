package com.triplink.app.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.LoginResponse
import com.triplink.app.data.repository.AuthRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableStateFlow<ResultWrapper<LoginResponse>>(ResultWrapper.Loading)
    val loginState: StateFlow<ResultWrapper<LoginResponse>> = _loginState

    private val _registerState = MutableStateFlow<ResultWrapper<LoginResponse>>(ResultWrapper.Loading)
    val registerState: StateFlow<ResultWrapper<LoginResponse>> = _registerState

    private val _forgotPasswordState = MutableStateFlow<ResultWrapper<Map<String, String>>>(ResultWrapper.Loading)
    val forgotPasswordState: StateFlow<ResultWrapper<Map<String, String>>> = _forgotPasswordState

    fun login(email: String, password: String) {
        viewModelScope.launch {
            authRepository.login(email, password).collect { result ->
                _loginState.value = result
            }
        }
    }

    fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String,
        travelStyles: List<String>,
        interests: List<String>
    ) {
        viewModelScope.launch {
            authRepository.register(
                email = email,
                password = password,
                firstName = firstName,
                lastName = lastName,
                phone = phone,
                travelStyles = travelStyles,
                interests = interests
            ).collect { result ->
                _registerState.value = result
            }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            authRepository.forgotPassword(email).collect { result ->
                _forgotPasswordState.value = result
            }
        }
    }

    fun resetLoginState() {
        _loginState.value = ResultWrapper.Loading
    }

    fun resetRegisterState() {
        _registerState.value = ResultWrapper.Loading
    }

    fun resetForgotPasswordState() {
        _forgotPasswordState.value = ResultWrapper.Loading
    }
}