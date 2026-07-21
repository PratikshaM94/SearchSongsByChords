package net.chordify.searchsongsbychords.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.generic.ErrorTypes
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.searchsongsbychords.R
import net.chordify.searchsongsbychords.SearchSongsByChordsViewModel
import net.chordify.searchsongsbychords.utilities.Utils.fontSizeResource

@Composable
fun SearchSongsByChordsScreen(viewModel: SearchSongsByChordsViewModel) {
    val selectedRootNote by viewModel.selectedRootNote.collectAsState()
    val selectedChord by viewModel.selectedChord.collectAsState()
    val songs by viewModel.songs.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorType by viewModel.error.collectAsState()

    SearchSongsByChordsContent(
        selectedRootNote = selectedRootNote,
        selectedChord = selectedChord,
        songs = songs ?: emptyList(),
        isLoading = isLoading,
        errorType = errorType,
        onNoteSelected = { note -> viewModel.onNoteSelected(note) },
        onChordSelected = { quality -> viewModel.onChordSelected(quality) },
        onClearSelection = { viewModel.clearSelection() }
    )

}

@Composable
fun SearchSongsByChordsContent(
    selectedRootNote: Natural?,
    selectedChord: DegreeShorthand?,
    songs: List<Song>,
    isLoading: Boolean,
    errorType: ErrorTypes?,
    onNoteSelected: (Natural) -> Unit,
    onChordSelected: (DegreeShorthand) -> Unit,
    onClearSelection: () -> Unit,
) {
    val chordName = "${selectedRootNote?.name ?: ""} ${selectedChord?.uiLabel ?: ""}"
    val errorMessage = when (errorType) {
        ErrorTypes.NOT_FOUND -> {
            stringResource(R.string.error_not_found, chordName)
        }
        ErrorTypes.NETWORK -> stringResource(R.string.error_network)
        ErrorTypes.SERVER_ERROR -> stringResource(R.string.error_server)
        ErrorTypes.UNKNOWN -> stringResource(R.string.error_unknown)
        null -> null
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimensionResource(R.dimen.top_app_bar_height))
                        .statusBarsPadding(),
                    backgroundColor = colorResource(R.color.swampyGreen),
                    title = {
                        Box(
                            modifier = Modifier.fillMaxHeight(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = stringResource(R.string.app_name),
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White,
                                fontSize = fontSizeResource(R.dimen.text_size_large)
                            )
                        }
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                Column(
                    modifier = Modifier.padding(dimensionResource(R.dimen.margin_default))
                ) {
                    ChordSelector(
                        selectedRootNote = selectedRootNote,
                        selectedChord = selectedChord,
                        onNoteSelected = onNoteSelected,
                        onChordSelected = onChordSelected,
                        onClearSelection = onClearSelection
                    )
                }

                Column(
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.margin_medium),
                        end = dimensionResource(R.dimen.margin_medium)
                    )
                ) {
                    SongsResultList(
                        songs = songs,
                        isLoading = isLoading,
                        error = errorMessage
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSearchScreen() {
    SearchSongsByChordsContent(
        selectedRootNote = Natural.C,
        selectedChord = DegreeShorthand.MAJ7,
        songs = emptyList(),
        isLoading = false,
        errorType = null,
        onNoteSelected = {},
        onChordSelected = {},
        onClearSelection = {}
    )
}
