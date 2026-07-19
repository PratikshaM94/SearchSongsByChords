package net.chordify.data_layer.repository

import kotlinx.coroutines.runBlocking
import net.chordify.data_layer.mappers.toSong
import net.chordify.data_layer.network.ApiClient
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import javax.inject.Inject

class SongsRepository @Inject constructor(
    private val apiClient: ApiClient
) : SongsRepositoryInterface {

    override fun getSongs(chord: String) : List<Song> {
        return runBlocking {
            apiClient.chordsService.searchSongs(query = chord).map { jsonSearchSong ->
                jsonSearchSong.toSong()
            }
        }
    }
}