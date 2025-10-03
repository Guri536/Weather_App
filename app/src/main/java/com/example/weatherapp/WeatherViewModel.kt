package com.example.weatherapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Properties
sealed class WeatherUiState {
    object Loading : WeatherUiState()
    data class Success(val weatherResponse: WeatherResponse) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}

class WeatherViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()


    private val weatherRepository = WeatherRepository()

    init {
        fetchWeather("Chandigarh")
    }

    fun fetchWeather(city: String) {
        _uiState.value = WeatherUiState.Loading
        weatherRepository.fetchWeather(city, object : WeatherCallback {
            override fun onSuccess(weatherResponse: WeatherResponse) {
                _uiState.value = WeatherUiState.Success(weatherResponse)
            }

            override fun onError(message: String) {
                _uiState.value = WeatherUiState.Error(message)
            }
        })
    }
}
