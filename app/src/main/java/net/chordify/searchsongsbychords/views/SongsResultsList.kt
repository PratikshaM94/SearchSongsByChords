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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.musical.DegreeShorthand

private val DesignGrey = Color(0xFF808080)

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
                LazyColumn(modifier = Modifier.fillMaxSize()) {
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
        val title = song.title ?: "Unknown Title"

        withStyle(style = SpanStyle(color = DesignGrey)) {
            if (artist.isNotEmpty()) {
                append(artist)
                append(" - ")
            }
            append(title)
        }

        if (song.chordSummary.isNotEmpty()) {
            withStyle(style = SpanStyle(color = DesignGrey)) {
                append(": ")
            }
            song.chordSummary.forEachIndexed { index, chord ->
                appendChord(chord)
                if (index < song.chordSummary.size - 1) {
                    withStyle(style = SpanStyle(color = DesignGrey)) {
                        append(", ")
                    }
                }
            }
        }
    }

    Text(
        text = annotatedString,
        style = MaterialTheme.typography.body2,
        modifier = modifier.padding(vertical = 2.dp),
        lineHeight = 18.sp
    )
}

private fun AnnotatedString.Builder.appendChord(chord: String) {
    val parts = chord.split(":")
    val root = parts[0]
    val label = if (parts.size > 1) parts[1] else ""

    val shorthand = DegreeShorthand.entries.find { it.uiLabel == label }

    withStyle(style = SpanStyle(color = DesignGrey)) {
        append(root)

        if (shorthand != null) {
            when (shorthand) {
                DegreeShorthand.MIN7 -> {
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
                else -> {
                    val uiLabel = shorthand.uiLabel
                    if (uiLabel.isNotEmpty() && uiLabel != "maj") {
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
}

@Preview(showBackground = true)
@Composable
private fun SongResultItemPreview() {
    SongResultItem(
        song = Song(
            title = "While Were Young (Prod. by Fisticuffs)",
            artistName = "Jhene Aiko",
            chordSummary = listOf("D:maj7", "G:maj7")
        )
    )
}
