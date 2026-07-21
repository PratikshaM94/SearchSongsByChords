package net.chordify.searchsongsbychords.views

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import net.chordify.domain_layer.entities.Song
import org.junit.Rule
import org.junit.Test

class SongsResultListTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun whenLoading_showsCircularProgressIndicator() {
        composeTestRule.setContent {
            SongsResultList(songs = emptyList(), isLoading = true, error = null)
        }

        composeTestRule.onNodeWithTag("loader").assertIsDisplayed()
    }

    @Test
    fun whenError_showsErrorMessage() {
        val errorMsg = "Network Error"
        composeTestRule.setContent {
            SongsResultList(songs = emptyList(), isLoading = false, error = errorMsg)
        }

        composeTestRule.onNodeWithText(errorMsg).assertIsDisplayed()
    }

    @Test
    fun whenSongsProvided_rendersListItems() {val songs = listOf(
        Song(
            title = "Yellow Submarine",
            artistName = "The Beatles",
            chordsInSong = emptyList(),
            chordSummary = listOf("G:maj")
        )
    )

        composeTestRule.setContent {
            SongsResultList(songs = songs, isLoading = false, error = null)
        }

        composeTestRule.waitForIdle()
        composeTestRule
            .onNodeWithText("Yellow Submarine", substring = true, ignoreCase = true)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("The Beatles", substring = true, ignoreCase = true)
            .assertIsDisplayed()
    }
}