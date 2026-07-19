package net.chordify.searchsongsbychords.views

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import net.chordify.searchsongsbychords.R

@Composable
fun ChordSearchQuery(
    modifier: Modifier = Modifier,
    onAction: (ChordSearchQueryAction) -> Unit
) {
    var text by remember { mutableStateOf("") }

    TextField(
        modifier = modifier,
        value = text,
        onValueChange = {
            text = it
            onAction(ChordSearchQueryAction.QueryChanged(it))
        },
        placeholder = { Text(stringResource(R.string.type_a_chord)) },
        label = { },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text, imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = {
            onAction(ChordSearchQueryAction.SearchSongs)
        })
    )
}

sealed class ChordSearchQueryAction {
    object SearchSongs : ChordSearchQueryAction()
    class QueryChanged(val query: String) : ChordSearchQueryAction()
}

@Preview(showBackground = true)
@Composable
private fun ChordSearchQueryPreview() {
    ChordSearchQuery {

    }
}