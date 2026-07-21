package net.chordify.searchsongsbychords.views

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import net.chordify.domain_layer.entities.musical.Natural
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

class ChordSelectorTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun whenNoNoteSelected_onlyRootNotesAreVisible() {
        composeTestRule.setContent {
            ChordSelector(
                selectedRootNote = null,
                selectedChord = null,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("A").assertIsDisplayed()

        composeTestRule.onNodeWithText("m7", substring = true).assertDoesNotExist()
    }

    @Test
    fun whenNoteSelected_chordQualitiesBecomeVisible() {
        composeTestRule.setContent {
            ChordSelector(
                selectedRootNote = Natural.C,
                selectedChord = null,
                onNoteSelected = {},
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("C").assertIsDisplayed()
        composeTestRule.onNodeWithText("m7", substring = true).assertIsDisplayed()
    }

    @Test
    fun clickingNote_triggersCallback() {
        var selectedNote: Natural? = null

        composeTestRule.setContent {
            ChordSelector(
                selectedRootNote = null,
                selectedChord = null,
                onNoteSelected = { selectedNote = it },
                onChordSelected = {},
                onClearSelection = {}
            )
        }

        composeTestRule.onNodeWithText("G").performScrollTo().performClick()

        composeTestRule.waitForIdle()
        Assert.assertEquals(Natural.G, selectedNote)
    }
}