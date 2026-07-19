package net.chordify.searchsongsbychords.mappers

import net.chordify.data_layer.entities.DegreeShorthandString
import net.chordify.data_layer.mappers.toDegreeShorthand
import net.chordify.domain_layer.entities.Chord
import net.chordify.domain_layer.entities.musical.Accidental
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.domain_layer.entities.musical.Note

fun String.toChordOrNull() : Chord? {
    val componentsChord = this.split(":")
    if (componentsChord.size < 2) return null

    val componentNote = componentsChord[0].split(Regex("(?!^)"))
    val natural = when (componentNote[0]) {
        "A" -> Natural.A
        "B" -> Natural.B
        "C" -> Natural.C
        "D" -> Natural.D
        "E" -> Natural.E
        "F" -> Natural.F
        "G" -> Natural.G
        else -> return null
    }

    val accidental = if (componentNote.size > 1) {
        when (componentNote[1]) {
            "#" -> Accidental.SHARP
            "b" -> Accidental.FLAT
            else -> Accidental.NONE
        }
    } else {
        Accidental.NONE
    }

    val note = Note(natural, accidental)
    val degreeShorthand = DegreeShorthandString.entries.find {
        it.value == componentsChord[1]
    }?.toDegreeShorthand() ?: return null

    return Chord(
        note = note,
        degreeShorthand = degreeShorthand
    )
}
