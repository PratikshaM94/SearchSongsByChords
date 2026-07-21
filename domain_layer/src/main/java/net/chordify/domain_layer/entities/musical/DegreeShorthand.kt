package net.chordify.domain_layer.entities.musical

enum class DegreeShorthand(val apiLabel: String, val uiLabel: String) {
    MAJ("maj", "maj"),

    MIN("min", "m"),
    DIM("dim", "dim"),
    AUG("aug", "aug"),
    MAJ7("maj7", "maj7"),
    MIN7("min7", "m7"),
    DOM7("7", "7"),
    DIM7("dim7", "dim7"),
    HDIM7("hdim7", "ø7"),
    MINMAJ7("minmaj7", "m(maj7)"),
    AUG7("aug7", "+7"),
    MAJ6("maj6", "6"),
    MIN6("min6", "m6"),
    NINE("9", "9"),
    MAJ9("maj9", "maj9"),
    MIN9("min9", "m9"),
    MIN11("min11", "m11"),
    MIN13("min13", "m13"),
    SUS4("sus4", "sus4"),
    SUS2("sus2", "sus2"),
    DOM7SUS4("7sus4", "7sus4"),
    FIVE("5", "5"),
    ELEVEN("11", "11"),
    THIRTEEN("13", "13")
}