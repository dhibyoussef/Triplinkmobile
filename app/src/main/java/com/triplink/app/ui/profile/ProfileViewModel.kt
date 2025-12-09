package com.triplink.app.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.User
import com.triplink.app.data.repository.AuthRepository
import com.triplink.app.data.repository.UserRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user.asStateFlow()

    private val _updateState = MutableStateFlow<ResultWrapper<*>?>(null)
    val updateState: StateFlow<ResultWrapper<*>?> = _updateState.asStateFlow()

    private val _logoutState = MutableStateFlow<ResultWrapper<*>?>(null)
    val logoutState: StateFlow<ResultWrapper<*>?> = _logoutState.asStateFlow()

    private val _showDeleteConfirm = MutableStateFlow(false)
    val showDeleteConfirm: StateFlow<Boolean> = _showDeleteConfirm.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            userRepository.getProfile().collect { result ->
                if (result is ResultWrapper.Success) {
                    _user.value = result.data
                }
            }
        }
    }

    fun updateProfile(user: User) {
        viewModelScope.launch {
            userRepository.updateProfile(user).collect { result ->
                _updateState.value = result
                if (result is ResultWrapper.Success) {
                    _user.value = result.data
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout().collect { result ->
                _logoutState.value = result
            }
        }
    }

    fun showDeleteConfirmation() {
        _showDeleteConfirm.value = true
    }

    fun hideDeleteConfirmation() {
        _showDeleteConfirm.value = false
    }

    fun resetStates() {
        _updateState.value = null
        _logoutState.value = null
    }
}