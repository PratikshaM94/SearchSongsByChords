package net.chordify.data_layer.network.entities

import com.google.gson.annotations.SerializedName

data class JsonSearchSong(
    @SerializedName("chordsInSong")
    val chordsInSong: List<String> = emptyList(),
    @SerializedName("artists")
    val artists: List<JsonArtist>? = null,
    @SerializedName("songInfo")
    val songInfo: JsonSongInfo,
    @SerializedName("chordSummary")
    val chordSummary: List<String> = emptyList()
)

data class JsonArtist(
    @SerializedName("name")
    val name: String
)
