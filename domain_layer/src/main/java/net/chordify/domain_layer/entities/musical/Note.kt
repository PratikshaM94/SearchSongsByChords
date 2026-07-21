package net.chordify.domain_layer.entities.musical

class Note(val natural: Natural, val accidental: Accidental)
{
    fun getDisplayName(): String {
        return when (accidental) {
            Accidental.SHARP -> "${natural.name}#"
            Accidental.FLAT -> "${natural.name}b"
            else -> natural.name
        }
    }
}