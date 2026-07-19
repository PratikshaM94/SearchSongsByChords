package net.chordify.data_layer.network.entities

import com.google.gson.annotations.SerializedName

data class JsonSongInfo(
    @SerializedName("title")
    val title: String
)
