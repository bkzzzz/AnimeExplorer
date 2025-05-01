package com.bye7.animeexplorer.data.model

data class AnimeListResponse(
    val data: List<AnimeSummary>,
    val pagination: Pagination
)