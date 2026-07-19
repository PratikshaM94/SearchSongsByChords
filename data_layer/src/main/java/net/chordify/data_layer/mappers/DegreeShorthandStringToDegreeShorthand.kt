package net.chordify.data_layer.mappers

import net.chordify.data_layer.entities.DegreeShorthandString
import net.chordify.domain_layer.entities.musical.DegreeShorthand

object DegreeShorthandStringToDegreeShorthand {
    fun map(source: DegreeShorthandString): DegreeShorthand {
        return when (source) {
            DegreeShorthandString.maj -> DegreeShorthand.maj
            DegreeShorthandString.min -> DegreeShorthand.min
            DegreeShorthandString.dim -> DegreeShorthand.dim
            DegreeShorthandString.aug -> DegreeShorthand.aug
            DegreeShorthandString.maj7 -> DegreeShorthand.maj7
            DegreeShorthandString.min7 -> DegreeShorthand.min7
            DegreeShorthandString._7 -> DegreeShorthand._7
            DegreeShorthandString.dim7 -> DegreeShorthand.dim7
            DegreeShorthandString.hdim7 -> DegreeShorthand.hdim7
            DegreeShorthandString.minmaj7 -> DegreeShorthand.minmaj7
            DegreeShorthandString.aug7 -> DegreeShorthand.aug7
            DegreeShorthandString.maj6 -> DegreeShorthand.maj6
            DegreeShorthandString.min6 -> DegreeShorthand.min6
            DegreeShorthandString._9 -> DegreeShorthand._9
            DegreeShorthandString.maj9 -> DegreeShorthand.maj9
            DegreeShorthandString.min9 -> DegreeShorthand.min9
            DegreeShorthandString.min11 -> DegreeShorthand.min11
            DegreeShorthandString.min13 -> DegreeShorthand.min13
            DegreeShorthandString.sus4 -> DegreeShorthand.sus4
            DegreeShorthandString.sus2 -> DegreeShorthand.sus2
            DegreeShorthandString._7sus4 -> DegreeShorthand._7sus4
            DegreeShorthandString._5 -> DegreeShorthand._5
            DegreeShorthandString._11 -> DegreeShorthand._11
            DegreeShorthandString._13 -> DegreeShorthand._13
        }
    }
}