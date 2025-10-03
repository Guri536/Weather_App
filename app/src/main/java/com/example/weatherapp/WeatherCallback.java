package com.example.weatherapp;

public interface WeatherCallback {
    void onSuccess(WeatherResponse weatherResponse);
    void onError(String message);
}
