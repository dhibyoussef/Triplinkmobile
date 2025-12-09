package com.triplink.app.ui.destinations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.Destination
import com.triplink.app.data.repository.DestinationRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DestinationsViewModel @Inject constructor(
    private val destinationRepository: DestinationRepository
) : ViewModel() {

    private val _destinations = MutableStateFlow<ResultWrapper<List<Destination>>>(ResultWrapper.Loading)
    val destinations: StateFlow<ResultWrapper<List<Destination>>> = _destinations

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _showFilters = MutableStateFlow(false)
    val showFilters: StateFlow<Boolean> = _showFilters

    private val _selectedDestinations = MutableStateFlow<Set<Int>>(emptySet())
    val selectedDestinations: StateFlow<Set<Int>> = _selectedDestinations

    init {
        loadDestinations()
    }

    fun loadDestinations() {
        viewModelScope.launch {
            destinationRepository.getDestinations().collect { 
                _destinations.value = it
            }
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFilters() {
        _showFilters.value = !_showFilters.value
    }

    fun toggleMap() {
        // Not implemented
    }

    fun setSelectedCountry(country: String) {
        // Not implemented
    }

    fun setSelectedCategory(category: String) {
        // Not implemented
    }

    fun setPriceMin(price: String) {
        // Not implemented
    }

    fun setPriceMax(price: String) {
        // Not implemented
    }

    fun clearSelection() {
        _selectedDestinations.value = emptySet()
    }

    fun toggleWishlist(id: Int) {
        // Not implemented
    }

    fun toggleDestinationSelection(id: Int) {
        val currentSelection = _selectedDestinations.value.toMutableSet()
        if (currentSelection.contains(id)) {
            currentSelection.remove(id)
        } else {
            currentSelection.add(id)
        }
        _selectedDestinations.value = currentSelection
    }
}