package com.triplink.app.ui.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.repository.AuthRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _registerState = MutableStateFlow<ResultWrapper<*>?>(null)
    val registerState: StateFlow<ResultWrapper<*>?> = _registerState.asStateFlow()

    private val _currentStep = MutableStateFlow(1)
    val currentStep: StateFlow<Int> = _currentStep.asStateFlow()

    // Form data
    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()

    private val _firstName = MutableStateFlow("")
    val firstName: StateFlow<String> = _firstName.asStateFlow()

    private val _lastName = MutableStateFlow("")
    val lastName: StateFlow<String> = _lastName.asStateFlow()

    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone.asStateFlow()

    private val _travelStyles = MutableStateFlow<List<String>>(emptyList())
    val travelStyles: StateFlow<List<String>> = _travelStyles.asStateFlow()

    private val _interests = MutableStateFlow<List<String>>(emptyList())
    val interests: StateFlow<List<String>> = _interests.asStateFlow()

    private val _showPassword = MutableStateFlow(false)
    val showPassword: StateFlow<Boolean> = _showPassword.asStateFlow()

    fun setEmail(value: String) {
        _email.value = value
    }

    fun setPassword(value: String) {
        _password.value = value
    }

    fun setConfirmPassword(value: String) {
        _confirmPassword.value = value
    }

    fun setFirstName(value: String) {
        _firstName.value = value
    }

    fun setLastName(value: String) {
        _lastName.value = value
    }

    fun setPhone(value: String) {
        _phone.value = value
    }

    fun toggleTravelStyle(style: String) {
        val current = _travelStyles.value.toMutableList()
        if (current.contains(style)) {
            current.remove(style)
        } else {
            current.add(style)
        }
        _travelStyles.value = current
    }

    fun toggleInterest(interest: String) {
        val current = _interests.value.toMutableList()
        if (current.contains(interest)) {
            current.remove(interest)
        } else {
            current.add(interest)
        }
        _interests.value = current
    }

    fun toggleShowPassword() {
        _showPassword.value = !_showPassword.value
    }

    fun nextStep() {
        if (_currentStep.value < 3) {
            _currentStep.value = _currentStep.value + 1
        }
    }

    fun previousStep() {
        if (_currentStep.value > 1) {
            _currentStep.value = _currentStep.value - 1
        }
    }

    fun register() {
        viewModelScope.launch {
            authRepository.register(
                _email.value,
                _password.value,
                _firstName.value,
                _lastName.value,
                _phone.value,
                _travelStyles.value,
                _interests.value
            ).collect { result ->
                _registerState.value = result
            }
        }
    }

    fun resetState() {
        _registerState.value = null
    }
}