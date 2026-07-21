package net.chordify.data_layer.repository

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import net.chordify.data_layer.network.ApiClient
import net.chordify.data_layer.network.entities.JsonSearchSong
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.utilities.Result
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import java.io.IOException

class SongsRepositoryTest {

    private val apiClient: ApiClient = mockk()
    private val repository = SongsRepository(apiClient)

    @Test
    fun `when api returns success, repository returns mapped songs`() = runTest {
        val jsonSongs = listOf(mockk<JsonSearchSong>(relaxed = true))
        coEvery { apiClient.chordsService.searchSongs(any()) } returns jsonSongs

        val result = repository.getSongs("C:maj7")

        assertTrue(result is Result.Success)
        assertEquals(jsonSongs.size, (result as Result.Success).result.size)
    }

    @Test
    fun `when network throws IOException, repository returns NETWORK error`() = runTest {
        coEvery { apiClient.chordsService.searchSongs(any()) } throws IOException()

        val result = repository.getSongs("C:7")

        assertTrue(result is Result.Failure)
        assertEquals(ErrorTypes.NETWORK, (result as Result.Failure).error)
    }

    @Test
    fun `when api throws HttpException 500, repository returns SERVER_ERROR`() = runTest {
        val httpException = mockk<HttpException>()
        coEvery { httpException.code() } returns 500
        coEvery { apiClient.chordsService.searchSongs(any()) } throws httpException

        val result = repository.getSongs("G:min7")

        assertTrue(result is Result.Failure)
        assertEquals(ErrorTypes.SERVER_ERROR, (result as Result.Failure).error)
    }
}