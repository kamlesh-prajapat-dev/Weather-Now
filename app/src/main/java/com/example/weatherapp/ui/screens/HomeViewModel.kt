package com.example.weatherapp.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.responsemodel.WeatherResponse
import com.example.weatherapp.network.WeatherApi
import kotlinx.coroutines.launch
import java.io.IOException

/**
 * UI state for the Home screen
 */
sealed interface WeatherUiState {
    data class Success(val currentWeather: WeatherResponse) : WeatherUiState
    object Error : WeatherUiState
    object Loading : WeatherUiState
}

class WeatherViewModel : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var weatherUiState: WeatherUiState by mutableStateOf(WeatherUiState.Loading)
        private set

    init {
        getWeatherData()
    }

    fun getWeatherData(
        lat: Double = 9.442317,
        lon: Double = 76.724209
    ) {
        viewModelScope.launch {
            try {
                val currentWeather = WeatherApi.retrofitService.getWeatherData(
                    latitude = lat,
                    longitude = lon
                )
                weatherUiState = WeatherUiState.Success(currentWeather = currentWeather)
            } catch (e: IOException) {
                weatherUiState = WeatherUiState.Error
            }
        }
    }
}