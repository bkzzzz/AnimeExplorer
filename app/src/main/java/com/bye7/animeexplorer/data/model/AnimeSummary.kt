package com.bye7.animeexplorer.data.model

data class AnimeSummary(
    val mal_id: Int,
    val title: String,
    val synopsis: String?,
    val images: AnimeImages
)

data class AnimeImages(
    val jpg: AnimeImageJpg
)

data class AnimeImageJpg(
    val image_url: String
)