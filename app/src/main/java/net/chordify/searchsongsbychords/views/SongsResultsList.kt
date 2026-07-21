package net.chordify.searchsongsbychords.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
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
import net.chordify.searchsongsbychords.R

private val DesignGrey = Color(0xFF808080)

@Composable
fun SongsResultList(
    songs: List<Song>,
    isLoading: Boolean,
    error: String?,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        when {
            error != null && songs.isEmpty() -> {
                Text(
                    text = error,
                    color = Color.Red,
                    style = MaterialTheme.typography.body1,
                    modifier = Modifier.padding(dimensionResource(R.dimen.margin_larger))
                )
            }

            isLoading -> {
                CircularProgressIndicator(
                    modifier = Modifier.padding(dimensionResource(R.dimen.margin_larger))
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.padding(
                        start = 0.dp,
                        end = dimensionResource(R.dimen.margin_default)
                    )
                ) {
                    items(songs) { song ->
                        SongResultItem(song = song)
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
    // 1. Split the chord (e.g., "C#:m7" -> root: "C#", label: "m7")
    val parts = chord.split(":")
    val root = parts[0]
    val label = if (parts.size > 1) parts[1] else ""

    // 2. Resolve the shorthand Enum using the uiLabel
    // This ensures consistency with the ChordSelector UI logic
    val shorthand = DegreeShorthand.entries.find { it.uiLabel == label }

    withStyle(style = SpanStyle(color = DesignGrey)) {
        // Append the root exactly as provided (handles C# correctly)
        append(root)

        if (shorthand != null) {
            // Styling logic aligned with ChordSelector/ChordText
            when (shorthand) {
                DegreeShorthand.MIN7 -> {
                    // Requirement: m in Subscript, 7 in Superscript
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
                    // For others (maj7, 7, etc.), use Superscript if label isn't "maj"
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
