package net.chordify.searchsongsbychords.views

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import org.junit.Rule
import org.junit.Test

class SearchSongsByChordsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun initialState_showsPromptAndTopBar() {
        composeTestRule.setContent {
            SearchSongsByChordsContent(
                selectedRootNote = null,
                selectedChord = null,
                songs = emptyList(),
                isLoading = false,
                errorType = null,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("SearchSongsByChords").assertIsDisplayed()

        composeTestRule.onNodeWithText("Pick a root note to start", ignoreCase = true).assertIsDisplayed()

        composeTestRule.onNodeWithText("A").assertIsDisplayed()
        composeTestRule.onNodeWithText("C").assertIsDisplayed()
    }

    @Test
    fun loadingState_showsProgressIndicator() {
        composeTestRule.setContent {
            SearchSongsByChordsContent(
                selectedRootNote = Natural.C,
                selectedChord = DegreeShorthand.MAJ7,
                songs = emptyList(),
                isLoading = true,
                errorType = null,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithTag("loader").assertIsDisplayed()    }

    @Test
    fun errorState_showsMappedErrorMessage() {
        composeTestRule.setContent {
            SearchSongsByChordsContent(
                selectedRootNote = Natural.G,
                selectedChord = DegreeShorthand.DOM7,
                songs = emptyList(),
                isLoading = false,
                errorType = ErrorTypes.NETWORK,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("internet", substring = true, ignoreCase = true).assertIsDisplayed()
    }

    @Test
    fun successState_showsSongList() {
        val testSongs = listOf(
            Song("Yellow Submarine", "The Beatles", emptyList(), emptyList())
        )

        composeTestRule.setContent {
            SearchSongsByChordsContent(
                selectedRootNote = Natural.C,
                selectedChord = DegreeShorthand.MAJ7,
                songs = testSongs,
                isLoading = false,
                errorType = null,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("Yellow Submarine", substring = true).assertIsDisplayed()
        composeTestRule.onNodeWithText("The Beatles", substring = true).assertIsDisplayed()
    }
}