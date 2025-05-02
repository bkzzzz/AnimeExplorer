package com.bye7.animeexplorer.data.remote.service

import com.bye7.animeexplorer.data.model.LibreTranslateResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface LibreService {
    @FormUrlEncoded
    @POST("translate")
    suspend fun translateRaw(
        @Field("q")       q:      String,
        @Field("source")  source: String,
        @Field("target")  target: String,
        @Field("api_key") apiKey: String
    ): Response<LibreTranslateResponse>
}
