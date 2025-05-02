package com.bye7.animeexplorer.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bye7.animeexplorer.data.remote.NetworkModule
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val service = NetworkModule.weatherService
    private val _temp = MutableStateFlow<Double?>(null)
    val temp: StateFlow<Double?> = _temp

    fun load(lat: Double, lon: Double) {
        viewModelScope.launch {
            _temp.value = try {
                service.getCurrentWeather(lat, lon).current_weather.temperature
            } catch (e: Exception) {
                null
            }
        }
    }
}