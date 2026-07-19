package net.chordify.searchsongsbychords.mappers

import net.chordify.domain_layer.entities.Song

fun Song.toStringOrNull() : String? {
    return this.title
}