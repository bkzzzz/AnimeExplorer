package com.bye7.animeexplorer.data.remote.service

import com.bye7.animeexplorer.data.model.AnimeDetailResponse
import com.bye7.animeexplorer.data.model.AnimeListResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface JikanService {
    @GET("anime")
    suspend fun getAnimeList(
        @Query("q") query: String? = null,
        @Query("page") page: Int = 1,
        @Query("lang") lang: String? = null
    ): AnimeListResponse

    @GET("anime/{id}")
    suspend fun getAnimeDetail(
        @Path("id") id: Int,
        @Query("lang") lang: String? = null
    ): AnimeDetailResponse
}