package com.example.machinetaskpooja.ui.map
import androidx.fragment.app.activityViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.machinetaskpooja.data.local.MarkerEntity
import com.example.machinetaskpooja.data.repository.MarkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MarkerViewModel @Inject constructor(
    private val repo: MarkerRepository
) : ViewModel() {

    val markers = repo.markers.asLiveData()

    fun addMarker(lat: Double, lng: Double) {
        viewModelScope.launch {
            repo.addMarker(MarkerEntity(lat = lat, lng = lng))
        }
    }

    fun deleteMarker(marker: MarkerEntity) {
        viewModelScope.launch {
            repo.deleteMarker(marker)
        }
    }
}