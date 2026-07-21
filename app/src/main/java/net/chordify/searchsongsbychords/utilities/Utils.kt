package net.chordify.searchsongsbychords.utilities

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.TextUnit

object Utils {

    @Composable
    fun fontSizeResource(id: Int): TextUnit {
        return with(LocalDensity.current) { dimensionResource(id).toSp() }
    }
}