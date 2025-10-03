package com.example.weatherapp

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val location: Location,
    val current: CurrentWeather,
    val forecast: Forecast
)

data class Location(
    val name: String,
    val localtime: String
)

data class CurrentWeather(
    @SerializedName("temp_c") val tempC: Float,
    val condition: Condition
)

data class Condition(
    val text: String,
    val icon: String
)

data class Forecast(
    @SerializedName("forecastday") val forecastDay: List<ForecastDay>
)

data class ForecastDay(
    val hour: List<Hour>
)

data class Hour(
    @SerializedName("time_epoch") val timeEpoch: Long,
    @SerializedName("temp_c") val tempC: Float,
    val condition: Condition,
    @SerializedName("time") val time: String
)