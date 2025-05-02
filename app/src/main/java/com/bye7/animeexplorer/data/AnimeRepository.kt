package com.bye7.animeexplorer.data

import android.content.Context
import com.bye7.animeexplorer.data.model.AnimeDetail
import com.bye7.animeexplorer.data.model.AnimeSummary
import com.bye7.animeexplorer.data.remote.NetworkModule
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.Locale

class AnimeRepository(private val context: Context) {
    private val service = NetworkModule.jikanService

    private val localList: List<AnimeSummary> by lazy {
        context.assets.open("anime.json")
            .bufferedReader()
            .use { it.readText() }
            .let { json ->
                Gson().fromJson<List<AnimeSummary>>(json,
                    object : TypeToken<List<AnimeSummary>>() {}.type
                )
            }
    }

    private fun currentLang(): String =
        Locale.getDefault().language // e.g. "en", "es"

    suspend fun fetchList(query: String? = null, fromFile: Boolean = false): List<AnimeSummary> {
        return if (fromFile) {
            localList
        } else {
            service.getAnimeList(
                query = query,
                page = 1,
                lang = currentLang()
            ).data
        }
    }

    suspend fun fetchDetail(id: Int, fromFile: Boolean = false): AnimeDetail {
        return if (fromFile) {
            val s = localList.firstOrNull { it.mal_id == id }
                ?: throw IllegalArgumentException("No local entry for id=$id")
            AnimeDetail(
                mal_id    = s.mal_id,
                title     = s.title,
                synopsis  = s.synopsis,
                type      = "",
                episodes  = null,
                status    = "",
                score     = null,
                image_url = s.images.jpg.image_url
            )
        } else {
            service.getAnimeDetail(
                id = id,
                lang = currentLang()
            ).data
        }
    }
}
