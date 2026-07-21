package net.chordify.data_layer.repository

import android.util.Log
import net.chordify.data_layer.mappers.toSong
import net.chordify.data_layer.network.ApiClient
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import net.chordify.domain_layer.utilities.Result
import net.chordify.domain_layer.utilities.failure
import net.chordify.domain_layer.utilities.success
import retrofit2.HttpException
import java.io.IOException
import kotlinx.coroutines.CancellationException
import javax.inject.Inject

class SongsRepository @Inject constructor(
    private val apiClient: ApiClient
) : SongsRepositoryInterface {

    override suspend fun getSongs(chord: String): Result<List<Song>, ErrorTypes> {
        return try {
            val response = apiClient.chordsService.searchSongs(query = chord)
            val songs = response.map { it.toSong() }
            success(songs)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            failure(ErrorTypes.NETWORK)
        } catch (e: HttpException) {
            failure(ErrorTypes.SERVER_ERROR)
        } catch (e: Exception) {
            failure(ErrorTypes.UNKNOWN)
        }
    }
}