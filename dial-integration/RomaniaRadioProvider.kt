package com.music.bitchord.data.radio

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.json.Json

/**
 * Loads the Romania online-radio catalog.
 *
 * Option A (bundled): ship stations/romania.json in app resources/assets and read it locally.
 * Option B (remote): fetch the raw GitHub JSON so stations can be updated without an app release.
 */
class RomaniaRadioProvider(
    private val http: HttpClient,
    private val json: Json = Json { ignoreUnknownKeys = true },
    private val catalogUrl: String =
        "https://raw.githubusercontent.com/<YOUR_GITHUB_USER>/dial-radio-romania-addon/main/stations/romania.json",
) {
    suspend fun fetch(): OnlineRadioCatalog {
        val text: String = http.get(catalogUrl).body()
        return json.decodeFromString(OnlineRadioCatalog.serializer(), text)
    }
}
