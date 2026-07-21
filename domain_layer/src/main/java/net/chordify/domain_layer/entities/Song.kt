package net.chordify.domain_layer.entities

data class Song(
    val title: String? = null,
    val artistName: String? = null,
    val chordsInSong: List<String> = emptyList(),
    val chordSummary: List<String> = emptyList()
)