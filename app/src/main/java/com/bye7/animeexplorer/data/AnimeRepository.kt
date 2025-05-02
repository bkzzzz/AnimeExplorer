package com.bye7.animeexplorer.data

import android.content.Context
import android.util.Log
import com.bye7.animeexplorer.data.model.AnimeDetail
import com.bye7.animeexplorer.data.model.AnimeSummary
import com.bye7.animeexplorer.data.model.LibreTranslateResponse
import com.bye7.animeexplorer.data.remote.NetworkModule
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Response
import java.util.Locale

class AnimeRepository(private val context: Context) {
    private val service = NetworkModule.jikanService
    private val libre   = NetworkModule.libreService

    private val localList: List<AnimeSummary> by lazy {
        context.assets.open("anime.json")
            .bufferedReader().use { it.readText() }
            .let { json ->
                Gson().fromJson<List<AnimeSummary>>(json,
                    object : TypeToken<List<AnimeSummary>>() {}.type
                )
            }
    }

    private fun currentLang(): String = Locale.getDefault().language

    companion object {
        private const val LIBRE_KEY = "90499dde-19d3-48ae-a2d8-dbf735673834"
    }

    suspend fun fetchList(query: String? = null, fromFile: Boolean = false): List<AnimeSummary> {
        return if (fromFile) localList
        else service.getAnimeList(query = query, page = 1, lang = currentLang()).data
    }

    suspend fun fetchDetail(id: Int, fromFile: Boolean = false): AnimeDetail {
        if (fromFile) {
            val s = localList.firstOrNull { it.mal_id == id }
                ?: throw IllegalArgumentException("No local entry for id=$id")
            return AnimeDetail(
                mal_id    = s.mal_id,
                title     = s.title,
                synopsis  = s.synopsis,
                type      = "",
                episodes  = null,
                status    = "",
                score     = null,
                image_url = s.images.jpg.image_url
            )
        }

        val apiDetail = service.getAnimeDetail(id = id, lang = currentLang()).data
        val original  = apiDetail.synopsis.orEmpty()

        if (original.isNotBlank() && currentLang() != "en") {
            try {
                Log.d("AnimeRepo", "Calling translateRaw(q=$original, source=en, target=${currentLang()}, apiKey=$LIBRE_KEY)")
                val raw: Response<LibreTranslateResponse> = libre.translateRaw(
                    q      = original,
                    source = "en",
                    target = currentLang(),
                    apiKey = LIBRE_KEY
                )
                Log.d("AnimeRepo", "HTTP ${raw.code()} ${raw.message()}")
                val respBody = raw.errorBody()?.string() ?: raw.body().toString()
                Log.d("AnimeRepo", "Response body: $respBody")

                if (raw.isSuccessful) {
                    val translated = raw.body()!!.translatedText
                    return apiDetail.copy(
                        synopsis  = translated,
                        image_url = apiDetail.image_url.orEmpty()
                    )
                }
            } catch (e: Exception) {
                Log.e("AnimeRepo", "Translation exception", e)
            }
        }

        return apiDetail.copy(
            synopsis  = original,
            image_url = apiDetail.image_url.orEmpty()
        )
    }
}