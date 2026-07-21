package net.chordify.searchsongsbychords.views

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.searchsongsbychords.R
import net.chordify.searchsongsbychords.utilities.Utils.fontSizeResource

@Composable
fun SongsResultList(
    songs: List<Song>,
    isLoading: Boolean,
    error: String?
) {
    Box(modifier = Modifier.fillMaxSize()) {
        when {
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier
                    .align(Alignment.Center)
                    .testTag("loader"))
            }
            error != null -> {
                Text(text = error, modifier = Modifier.align(Alignment.Center))
            }

            else -> {
                LazyColumn(modifier = Modifier.fillMaxSize().padding(start = dimensionResource(R.dimen.margin_default),
                    end = dimensionResource(R.dimen.margin_default),)) {
                    items(songs) { song ->
                        SongResultItem(song)
                    }
                }
            }
        }
    }
}

@Composable
fun SongResultItem(
    song: Song,
    modifier: Modifier = Modifier
) {
    val annotatedString = buildAnnotatedString {
        val artist = song.artistName ?: ""
        val title = song.title ?: stringResource(R.string.unknown_title)

        withStyle(style = SpanStyle()) {
            if (artist.isNotEmpty()) {
                append(artist)
                append(" - ")
            }
            append(title)
        }

        if (song.chordSummary.isNotEmpty()) {
            withStyle(style = SpanStyle()) {
                append(": ")
            }
            val sortedChords = song.chordSummary.sorted()
            sortedChords.forEachIndexed { index, chord ->
                appendChord(chord)
                if (index < sortedChords.size - 1) {
                    withStyle(style = SpanStyle()) {
                        append(", ")
                    }
                }
            }
        }
    }

    Text(
        text = annotatedString,
        color = colorResource(R.color.brownGrey),
        style = MaterialTheme.typography.body2,
        modifier = modifier.padding(vertical = dimensionResource(R.dimen.spacing_small)),
        fontSize = fontSizeResource(R.dimen.text_size_small),
        lineHeight = fontSizeResource(R.dimen.text_size_medium),
    )
}

private fun AnnotatedString.Builder.appendChord(chord: String) {
    val parts = chord.split(":")
    val root = parts[0]
    val label = if (parts.size > 1) parts[1] else ""

    val shorthand = DegreeShorthand.entries.find { it.uiLabel == label }

    withStyle(style = SpanStyle()) {
        append(root)

        if (shorthand != null) {
            val uiLabel = shorthand.uiLabel

            when {
                shorthand == DegreeShorthand.MIN7 -> {
                    withStyle(
                        style = SpanStyle(
                            baselineShift = BaselineShift.Subscript,
                            fontSize = 10.sp
                        )
                    ) {
                        append("m")
                    }
                    withStyle(
                        style = SpanStyle(
                            baselineShift = BaselineShift.Superscript,
                            fontSize = 10.sp
                        )
                    ) {
                        append("7")
                    }
                }

                uiLabel == "m" -> {
                    withStyle(
                        style = SpanStyle(
                            baselineShift = BaselineShift.Subscript,
                            fontSize = 10.sp
                        )
                    ) {
                        append("m")
                    }
                }

                uiLabel.isNotEmpty() -> {
                    withStyle(
                        style = SpanStyle(
                            baselineShift = BaselineShift.Superscript,
                            fontSize = 10.sp
                        )
                    ) {
                        append(uiLabel)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SongResultItemPreview() {
    SongResultItem(
        song = Song(
            title = "While Were Young (Prod. by Fisticuffs)",
            artistName = "Jhene Aiko",
            chordSummary = listOf("G:maj7", "D:maj", "G:7", "G:m7")
        )
    )
}
