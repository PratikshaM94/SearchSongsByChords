package net.chordify.data_layer.network.entities

import com.google.gson.annotations.SerializedName

data class JsonSearchSong(
    @SerializedName("songInfo")
    val songInfo: JsonSongInfo
)
