package net.chordify.searchsongsbychords.views

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.searchsongsbychords.R
import net.chordify.searchsongsbychords.utilities.Utils.fontSizeResource

private val ROOT_NOTES = Natural.entries
private val CHORD_QUALITIES = listOf(
    DegreeShorthand.MAJ7,
    DegreeShorthand.DOM7,
    DegreeShorthand.MIN7
)

private val BorderColor = Color.Gray.copy(alpha = 0.5f)
private val SelectedHighlight = Color(0xFFDDEEEF)
@Composable
fun ChordSelector(
    selectedRootNote: Natural?,
    selectedChord: DegreeShorthand?,
    onNoteSelected: (Natural) -> Unit,
    onChordSelected: (DegreeShorthand) -> Unit,
    onClearSelection: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = dimensionResource(R.dimen.spacing_large),
                vertical = dimensionResource(
                    R.dimen.spacing_small
                )
            ),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_medium))
    ) {
        Box(
            modifier = Modifier
                .height(dimensionResource(R.dimen.chord_selector_height))
                .then(
                    if (selectedRootNote == null) Modifier.fillMaxWidth()
                    else Modifier.width(dimensionResource(R.dimen.chord_button_width_min))
                )
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, BorderColor, RoundedCornerShape(8.dp))
        ) {
            if (selectedRootNote == null) {
                RootNotesSelector(
                    rootNotes = ROOT_NOTES,
                    onRootNoteSelected = onNoteSelected
                )
            } else {
                SelectedRootView(
                    note = selectedRootNote,
                    onClick = onClearSelection
                )
            }
        }

        if (selectedRootNote != null) {
            Box(
                modifier = Modifier
                    .height(dimensionResource(R.dimen.chord_selector_height))
                    .weight(1f)
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.chord_card_corner_radius)))
                    .border(
                        dimensionResource(R.dimen.border_thickness),
                        BorderColor,
                        RoundedCornerShape(dimensionResource(R.dimen.chord_card_corner_radius))
                    )
            ) {
                ChordQualitiesSelector(
                    rootNote = selectedRootNote,
                    chordQualities = CHORD_QUALITIES,
                    selectedChord = selectedChord,
                    onChordSelected = onChordSelected
                )
            }
        }
    }
}

@Composable
fun RootNotesSelector(
    rootNotes: List<Natural>,
    onRootNoteSelected: (Natural) -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val visibleItemsCount = 5f
        val itemWidth = if (rootNotes.size > 5) {
            maxWidth / visibleItemsCount
        } else {
            maxWidth / rootNotes.size.toFloat()
        }

        Row(
            modifier = Modifier
                .fillMaxHeight()
                .horizontalScroll(rememberScrollState())
        ) {
            rootNotes.forEachIndexed { index, note ->
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(itemWidth)
                        .clickable { onRootNoteSelected(note) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = note.name, fontSize = fontSizeResource(R.dimen.text_size_large))
                    if (index < rootNotes.size - 1) {
                        Divider(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(1.dp)
                                .align(Alignment.CenterEnd),
                            color = BorderColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SelectedRootView(note: Natural, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .clickable(onClick = onClick)
            .padding(horizontal = dimensionResource(R.dimen.spacing_large)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = note.name, fontSize = fontSizeResource(R.dimen.text_size_selected_root))
        Text(
            text = ">",
            fontSize = fontSizeResource(R.dimen.text_size_medium),
            color = Color.Gray,
            fontWeight = FontWeight.Light
        )
    }
}

@Composable
fun ChordQualitiesSelector(
    rootNote: Natural,
    chordQualities: List<DegreeShorthand>,
    selectedChord: DegreeShorthand?,
    onChordSelected: (DegreeShorthand) -> Unit
) {
    Row(modifier = Modifier.fillMaxSize()) {
        chordQualities.forEachIndexed { index, shorthand ->
            val isSelected = selectedChord == shorthand
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .background(if (isSelected) SelectedHighlight else Color.Transparent)
                    .clickable { onChordSelected(shorthand) },
                contentAlignment = Alignment.Center
            ) {
                ChordText(rootNote.name, shorthand.uiLabel)
                if (index < chordQualities.size - 1) {
                    Divider(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(1.dp)
                            .align(Alignment.CenterEnd),
                        color = BorderColor
                    )
                }
            }
        }
    }
}

@Composable
fun ChordText(root: String, quality: String, fontSize: TextUnit = 24.sp) {
    val superScriptSize = (fontSize.value * 0.6).sp
    Text(
        text = buildAnnotatedString {
            append(root)

            if (quality == "m7") {
                withStyle(
                    style = SpanStyle(
                        baselineShift = BaselineShift.Subscript,
                        fontSize = superScriptSize
                    )
                ) {
                    append("m")
                }
                withStyle(
                    style = SpanStyle(
                        baselineShift = BaselineShift.Superscript,
                        fontSize = superScriptSize
                    )
                ) {
                    append("7")
                }
            } else if (quality.isNotEmpty()) {
                withStyle(
                    style = SpanStyle(
                        baselineShift = BaselineShift.Superscript,
                        fontSize = superScriptSize
                    )
                ) {
                    append(quality)
                }
            }
        },
        fontSize = fontSize,
        fontWeight = FontWeight.Normal
    )
}

@Preview(showBackground = true, name = "Full Selector - Root Selected")
@Composable
fun PreviewChordSelectorFull() {
    ChordSelector(
        selectedRootNote = Natural.G,
        selectedChord = DegreeShorthand.MAJ7,
        onNoteSelected = {},
        onChordSelected = {},
        onClearSelection = {}
    )
}

@Preview(showBackground = true, name = "Full Selector - Empty State")
@Composable
fun PreviewChordSelectorEmpty() {
    ChordSelector(
        selectedRootNote = null,
        selectedChord = null,
        onNoteSelected = {},
        onChordSelected = {},
        onClearSelection = {}
    )
}
