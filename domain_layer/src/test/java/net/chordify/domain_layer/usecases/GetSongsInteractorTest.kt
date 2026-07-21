package net.chordify.domain_layer.usecases

import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.repository.SongsRepositoryInterface
import net.chordify.domain_layer.utilities.Result
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetSongsInteractorTest {

    private val songsRepository: SongsRepositoryInterface = mockk()
    private val interactor = GetSongsInteractor(songsRepository)

    @Test
    fun `when repository returns success with songs, interactor returns success`() = runTest {
        val mockSongs = listOf(mockk<Song>(), mockk<Song>())
        val query = "C:maj7"
        coEvery { songsRepository.getSongs(query) } returns Result.Success(mockSongs)

        val result = interactor.get(GetSongsInteractor.RequestValues(query))

        assertTrue(result is Result.Success)
        assertEquals(mockSongs, (result as Result.Success).result)
    }

    @Test
    fun `when repository returns empty list, interactor returns NOT_FOUND failure`() = runTest {
        val query = "G:7"
        coEvery { songsRepository.getSongs(query) } returns Result.Success(emptyList())

        val result = interactor.get(GetSongsInteractor.RequestValues(query))

        assertTrue(result is Result.Failure)
        assertEquals(ErrorTypes.NOT_FOUND, (result as Result.Failure).error)
    }

    @Test
    fun `when repository returns failure, interactor propagates the same error`() = runTest {
        val query = "A:min7"
        val expectedError = ErrorTypes.NETWORK
        coEvery { songsRepository.getSongs(query) } returns Result.Failure(expectedError)

        val result = interactor.get(GetSongsInteractor.RequestValues(query))

        assertTrue(result is Result.Failure)
        assertEquals(expectedError, (result as Result.Failure).error)
    }
}