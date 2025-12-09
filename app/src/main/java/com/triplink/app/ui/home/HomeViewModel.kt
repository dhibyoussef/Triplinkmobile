package com.triplink.app.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.Destination
import com.triplink.app.data.repository.HomeRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository
) : ViewModel() {

    private val _popularDestinations = MutableStateFlow<ResultWrapper<List<Destination>>>(ResultWrapper.Loading)
    val popularDestinations: StateFlow<ResultWrapper<List<Destination>>> = _popularDestinations

    private val _recommendedDestinations = MutableStateFlow<ResultWrapper<List<Destination>>>(ResultWrapper.Loading)
    val recommendedDestinations: StateFlow<ResultWrapper<List<Destination>>> = _recommendedDestinations

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    init {
        loadPopularDestinations()
        loadRecommendedDestinations()
    }

    fun loadPopularDestinations() {
        viewModelScope.launch {
            homeRepository.getPopularDestinations().collect { 
                _popularDestinations.value = it
            }
        }
    }

    fun loadRecommendedDestinations() {
        viewModelScope.launch {
            homeRepository.getRecommendedDestinations().collect { 
                _recommendedDestinations.value = it
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun toggleWishlist(id: Int) {
        // Not implemented
    }
}
