package net.chordify.data_layer.datasource.services

import net.chordify.data_layer.network.entities.JsonSearchSong
import retrofit2.http.GET
import retrofit2.http.Query

interface ChordsServiceInterface {
    @GET("search/songs")
    suspend fun searchSongs(@Query("q") query: String): List<JsonSearchSong>
}