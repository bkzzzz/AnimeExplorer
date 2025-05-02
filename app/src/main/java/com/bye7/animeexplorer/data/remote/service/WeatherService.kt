package com.bye7.animeexplorer.data.remote.service


import retrofit2.http.GET
import retrofit2.http.Query

data class CurrentWeather(val temperature: Double)
data class WeatherResponse(val current_weather: CurrentWeather)

interface WeatherService {
    @GET("v1/forecast")
    suspend fun getCurrentWeather(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("current_weather") current: Boolean = true
    ): WeatherResponse
}