package net.chordify.data_layer.mappers

import net.chordify.data_layer.network.entities.JsonSearchSong
import net.chordify.domain_layer.entities.Chord
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.musical.Accidental
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.domain_layer.entities.musical.Note

fun JsonSearchSong.toSong() : Song {
    return Song(
        title = songInfo.title,
        artistName = artists?.firstOrNull()?.name,
        chordsInSong = chordsInSong,
        chordSummary = chordSummary.map { chordString ->
            val parsedChord = parseChordString(chordString)
            "${parsedChord.note.getDisplayName()}:${parsedChord.degreeShorthand.uiLabel}"
        }
    )
}

fun parseChordString(chord: String): Chord {
    val parts = chord.split(":")
    val rootPart = parts[0]

    val natural = try {
        Natural.valueOf(rootPart.take(1).uppercase())
    } catch (_: Exception) {
        Natural.C
    }

    val accidental = when {
        rootPart.contains("#") -> Accidental.SHARP
        rootPart.contains("b") -> Accidental.FLAT
        else -> Accidental.NONE
    }

    val shorthand = if (parts.size > 1) {
        DegreeShorthand.entries.find { it.apiLabel == parts[1] } ?: DegreeShorthand.MAJ
    } else {
        DegreeShorthand.MAJ
    }

    return Chord(Note(natural, accidental), shorthand)
}