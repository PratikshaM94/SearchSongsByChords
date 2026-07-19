package net.chordify.data_layer.mappers

import net.chordify.data_layer.network.entities.JsonSearchSong
import net.chordify.domain_layer.entities.Song

fun JsonSearchSong.toSong() : Song {
    return Song(
        title = songInfo.title
    )
}