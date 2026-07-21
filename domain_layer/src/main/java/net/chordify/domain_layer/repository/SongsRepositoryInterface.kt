package net.chordify.domain_layer.repository

import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.utilities.Result

interface SongsRepositoryInterface {
    suspend fun getSongs(chord: String): Result<List<Song>, ErrorTypes>
}