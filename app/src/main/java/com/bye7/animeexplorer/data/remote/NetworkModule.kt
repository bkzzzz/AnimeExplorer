package com.bye7.animeexplorer.data.remote

import com.bye7.animeexplorer.data.remote.service.JikanService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    private const val BASE_URL = "https://api.jikan.moe/v4/"
    val jikanService: JikanService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(JikanService::class.java)
}