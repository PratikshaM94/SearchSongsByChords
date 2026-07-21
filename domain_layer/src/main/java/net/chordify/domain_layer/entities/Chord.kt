package net.chordify.domain_layer.entities

import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Note

data class Chord(val note: Note, val degreeShorthand: DegreeShorthand) {

    fun toQueryString(): String {
        return "${note.natural.name}:${degreeShorthand.apiLabel}"
    }
}