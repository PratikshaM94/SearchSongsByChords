package net.chordify.domain_layer.repository

import net.chordify.domain_layer.entities.Song

interface SongsRepositoryInterface {
    fun getSongs(chord: String): List<Song>
}