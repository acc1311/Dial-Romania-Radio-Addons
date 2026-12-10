package com.music.bitchord.data.radio

import kotlinx.serialization.Serializable

@Serializable
data class OnlineRadioStation(
    val id: String,
    val name: String,
    val slug: String? = null,
    val streamUrl: String,
    val website: String? = null,
    val logo: String? = null,
    val genres: List<String> = emptyList(),
    val source: String? = null,
)

@Serializable
data class OnlineRadioCatalog(
    val name: String,
    val id: String,
    val version: String,
    val description: String? = null,
    val homepage: String? = null,
    val source_project: String? = null,
    val stations: List<OnlineRadioStation> = emptyList(),
)
