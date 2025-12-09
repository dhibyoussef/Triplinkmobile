package com.triplink.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.Destination
import com.triplink.app.data.model.User
import com.triplink.app.data.repository.AdminRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminViewModel @Inject constructor(
    private val adminRepository: AdminRepository
) : ViewModel() {

    // User-related states
    private val _selectedUser = MutableStateFlow<ResultWrapper<User>>(ResultWrapper.Loading)
    val selectedUser: StateFlow<ResultWrapper<User>> = _selectedUser

    private val _users = MutableStateFlow<ResultWrapper<List<User>>>(ResultWrapper.Loading)
    val users: StateFlow<ResultWrapper<List<User>>> = _users

    // Destination-related states
    private val _selectedDestination = MutableStateFlow<ResultWrapper<Destination>>(ResultWrapper.Loading)
    val selectedDestination: StateFlow<ResultWrapper<Destination>> = _selectedDestination

    private val _destinations = MutableStateFlow<ResultWrapper<List<Destination>>>(ResultWrapper.Loading)
    val destinations: StateFlow<ResultWrapper<List<Destination>>> = _destinations

    // Stats
    private val _stats = MutableStateFlow<ResultWrapper<Map<String, Any>>>(ResultWrapper.Loading)
    val stats: StateFlow<ResultWrapper<Map<String, Any>>> = _stats

    // UI states
    private val _activeTab = MutableStateFlow("overview")
    val activeTab: StateFlow<String> = _activeTab

    private val _searchTerm = MutableStateFlow("")
    val searchTerm: StateFlow<String> = _searchTerm

    private val _filterStatus = MutableStateFlow("")
    val filterStatus: StateFlow<String> = _filterStatus

    // ==================== USER OPERATIONS ====================

    fun loadUserDetails(userId: Int) {
        viewModelScope.launch {
            adminRepository.getUserById(userId).collect { result ->
                _selectedUser.value = result
            }
        }
    }

    fun suspendUser(userId: Int) {
        viewModelScope.launch {
            adminRepository.suspendUser(userId).collect { result ->
                if (result is ResultWrapper.Success) {
                    loadUserDetails(userId)
                }
            }
        }
    }

    fun activateUser(userId: Int) {
        viewModelScope.launch {
            adminRepository.activateUser(userId).collect { result ->
                if (result is ResultWrapper.Success) {
                    loadUserDetails(userId)
                }
            }
        }
    }

    fun deleteUser(userId: Int) {
        viewModelScope.launch {
            adminRepository.deleteUser(userId).collect { result ->
                if (result is ResultWrapper.Success) {
                    _selectedUser.value = ResultWrapper.Error("User deleted successfully")
                }
            }
        }
    }

    fun loadUsers() {
        viewModelScope.launch {
            adminRepository.getUsers().collect { result ->
                _users.value = result
            }
        }
    }

    // ==================== DESTINATION OPERATIONS ====================

    fun loadDestinations() {
        viewModelScope.launch {
            adminRepository.getDestinations().collect { result ->
                _destinations.value = result
            }
        }
    }

    fun createDestination(destination: Destination) {
        viewModelScope.launch {
            adminRepository.createDestination(destination).collect { result ->
                when (result) {
                    is ResultWrapper.Success -> {
                        _selectedDestination.value = result
                        loadDestinations()
                    }
                    is ResultWrapper.Error -> {
                        _selectedDestination.value = result
                    }
                    is ResultWrapper.Loading -> {
                        _selectedDestination.value = result
                    }
                }
            }
        }
    }

    fun updateDestination(destinationId: Int, destination: Destination) {
        viewModelScope.launch {
            adminRepository.updateDestination(destinationId, destination).collect { result ->
                when (result) {
                    is ResultWrapper.Success -> {
                        _selectedDestination.value = result
                        loadDestinations()
                    }
                    is ResultWrapper.Error -> {
                        _selectedDestination.value = result
                    }
                    is ResultWrapper.Loading -> {
                        _selectedDestination.value = result
                    }
                }
            }
        }
    }

    fun deleteDestination(destinationId: Int) {
        viewModelScope.launch {
            adminRepository.deleteDestination(destinationId).collect { result ->
                if (result is ResultWrapper.Success) {
                    _selectedDestination.value = ResultWrapper.Error("Destination deleted successfully")
                    loadDestinations()
                }
            }
        }
    }

    // ==================== STATS OPERATIONS ====================

    fun loadStats() {
        viewModelScope.launch {
            adminRepository.getStats().collect { result ->
                _stats.value = result
            }
        }
    }

    // ==================== UI STATE OPERATIONS ====================

    fun setActiveTab(tab: String) {
        _activeTab.value = tab
    }

    fun setSearchTerm(term: String) {
        _searchTerm.value = term
    }

    fun setFilterStatus(status: String) {
        _filterStatus.value = status
    }
}