package com.sunnyweather.android.ui.weather

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sunnyweather.android.logic.Repository
import com.sunnyweather.android.logic.model.Weather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val _weatherUiState = MutableStateFlow<Result<Weather>?>(null)
    val weatherUiState: StateFlow<Result<Weather>?> = _weatherUiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    var locationLng = ""
        private set

    var locationLat = ""
        private set

    var placeName by mutableStateOf("")
        private set

    fun refreshWeather(lng: String, lat: String, name: String = placeName) {
        locationLng = lng
        locationLat = lat
        placeName = name
        viewModelScope.launch {
            _isRefreshing.value = true
            _weatherUiState.value = Repository.refreshWeather(lng, lat)
            _isRefreshing.value = false
        }
    }
}
