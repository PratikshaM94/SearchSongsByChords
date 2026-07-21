package net.chordify.searchsongsbychords

import app.cash.turbine.test
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.domain_layer.usecases.GetSongsInteractor
import net.chordify.domain_layer.utilities.Result
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SearchSongsByChordsViewModelTest {

    private val interactor: GetSongsInteractor = mockk()
    private lateinit var viewModel: SearchSongsByChordsViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = SearchSongsByChordsViewModel(interactor)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `onChordSelected updates loading state then posts success results`() = runTest {
        val mockSongs = listOf(Song("Title", "Artist", emptyList(), emptyList()))
        coEvery { interactor.get(any()) } returns Result.Success(mockSongs)

        viewModel.onNoteSelected(Natural.C)

        viewModel.isLoading.test {
            assertEquals(false, awaitItem())
            viewModel.onChordSelected(DegreeShorthand.MAJ7)
            assertEquals(true, awaitItem())
            assertEquals(false, awaitItem())
        }

        assertEquals(mockSongs, viewModel.songs.value)
    }

    @Test
    fun `onChordSelected posts error state when interactor fails`() = runTest {
        coEvery { interactor.get(any()) } returns Result.Failure(ErrorTypes.NETWORK)

        viewModel.onNoteSelected(Natural.A)
        viewModel.onChordSelected(DegreeShorthand.MIN7)
        advanceUntilIdle()

        assertEquals(ErrorTypes.NETWORK, viewModel.error.value)
        assertEquals(null, viewModel.songs.value)
    }
}
