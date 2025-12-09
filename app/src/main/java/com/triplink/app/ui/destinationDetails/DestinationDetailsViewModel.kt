package com.triplink.app.ui.destinationDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.triplink.app.data.model.Destination
import com.triplink.app.data.repository.DestinationRepository
import com.triplink.app.utils.ResultWrapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DestinationDetailsViewModel @Inject constructor(
    private val destinationRepository: DestinationRepository
) : ViewModel() {

    private val _destination = MutableStateFlow<ResultWrapper<Destination>>(ResultWrapper.Loading)
    val destination: StateFlow<ResultWrapper<Destination>> = _destination.asStateFlow()

    private val _wishlisted = MutableStateFlow(false)
    val wishlisted: StateFlow<Boolean> = _wishlisted.asStateFlow()

    private val _activeImageIndex = MutableStateFlow(0)
    val activeImageIndex: StateFlow<Int> = _activeImageIndex.asStateFlow()

    fun loadDestination(id: Int) {
        viewModelScope.launch {
            destinationRepository.getDestinationById(id).collect { result ->
                _destination.value = result
                if (result is ResultWrapper.Success<Destination>) {
                    _wishlisted.value = result.data.wishlisted
                }
            }
        }
    }

    fun setActiveImageIndex(index: Int) {
        _activeImageIndex.value = index
    }

    fun toggleWishlist() {
        viewModelScope.launch {
            val currentDestination = _destination.value.let {
                if (it is ResultWrapper.Success) it.data else null
            }

            currentDestination?.let { destination ->
                if (_wishlisted.value) {
                    destinationRepository.removeFromWishlist(destination.id).collect()
                } else {
                    destinationRepository.addToWishlist(destination.id).collect()
                }
            }
        }
    }
}