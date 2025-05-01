package com.bye7.animeexplorer.data.model

data class AnimeDetail(
    val mal_id: Int,
    val title: String,
    val synopsis: String?,
    val type: String,
    val episodes: Int?,
    val status: String,
    val score: Double?,
    val image_url: String
)