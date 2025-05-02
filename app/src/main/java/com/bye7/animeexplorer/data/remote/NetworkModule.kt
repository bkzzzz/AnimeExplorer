package com.bye7.animeexplorer.data.remote

import com.bye7.animeexplorer.data.remote.service.JikanService
import com.bye7.animeexplorer.data.remote.service.LibreService
import com.bye7.animeexplorer.data.remote.service.WeatherService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    private const val JIKAN_BASE = "https://api.jikan.moe/v4/"
    private const val LIBRE_BASE = "https://libretranslate.com/"
    private const val WEATHER_BASE = "https://api.open-meteo.com/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val jikanService: JikanService = Retrofit.Builder()
        .baseUrl(JIKAN_BASE)
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()
        .create(JikanService::class.java)

    val libreService: LibreService = Retrofit.Builder()
        .baseUrl(LIBRE_BASE)
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()
        .create(LibreService::class.java)
    val weatherService: WeatherService = Retrofit.Builder()
        .baseUrl(WEATHER_BASE)
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .build()
        .create(WeatherService::class.java)

}
