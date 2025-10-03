package com.example.weatherapp;

import android.os.Handler;
import android.os.Looper;
import com.google.gson.Gson;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

public class WeatherRepository {
    private static final String API_KEY = "3e990573b91a4d83a59105831253009";
    private static final String BASE_URL = "https://api.weatherapi.com/v1/forecast.json";

    public void fetchWeather(final String city, final WeatherCallback callback) {
        new Thread(() -> {
            try {
                URL url = new URL(BASE_URL + "?key=" + API_KEY + "&q=" + city + "&days=1");

                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(5000);

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    String inputLine;
                    StringBuilder content = new StringBuilder();
                    while ((inputLine = in.readLine()) != null) {
                        content.append(inputLine);
                    }
                    in.close();
                    connection.disconnect();

                    Gson gson = new Gson();
                    final WeatherResponse weatherResponse = gson.fromJson(content.toString(), WeatherResponse.class);

                    new Handler(Looper.getMainLooper()).post(() -> callback.onSuccess(weatherResponse));
                } else {
                    new Handler(Looper.getMainLooper()).post(() -> callback.onError("Error fetching data. Response code: " + responseCode));
                }
            } catch (Exception e) {
                new Handler(Looper.getMainLooper()).post(() -> callback.onError(e.getMessage() != null ? e.getMessage() : "An unknown error occurred"));
            }
        }).start();
    }
}
