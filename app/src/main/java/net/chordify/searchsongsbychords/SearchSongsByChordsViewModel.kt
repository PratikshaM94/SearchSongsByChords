package net.chordify.searchsongsbychords

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import net.chordify.domain_layer.entities.Chord
import net.chordify.domain_layer.entities.Song
import net.chordify.domain_layer.entities.musical.Accidental
import net.chordify.domain_layer.entities.musical.DegreeShorthand
import net.chordify.domain_layer.entities.musical.Natural
import net.chordify.domain_layer.entities.musical.Note
import net.chordify.domain_layer.usecases.GetSongsInteractor
import net.chordify.domain_layer.utilities.Result
import net.chordify.domain_layer.entities.generic.ErrorTypes
import javax.inject.Inject

@HiltViewModel
class SearchSongsByChordsViewModel @Inject constructor(
    private val getSongsInteractor: GetSongsInteractor
) : ViewModel() {

    private val _selectedRootNote = MutableStateFlow<Natural?>(null)
    private val _selectedChord = MutableStateFlow<DegreeShorthand?>(null)
    private val _songs = MutableStateFlow<List<Song>?>(null)
    private val _isLoading = MutableStateFlow(false)
    private val  _error = MutableStateFlow<ErrorTypes?>(null)

    val selectedRootNote: StateFlow<Natural?> = _selectedRootNote.asStateFlow()
    val selectedChord: StateFlow<DegreeShorthand?> = _selectedChord.asStateFlow()
    val songs: StateFlow<List<Song>?> = _songs.asStateFlow()
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    val error: StateFlow<ErrorTypes?> =  _error.asStateFlow()

    fun onNoteSelected(note: Natural) {
        _selectedRootNote.value = note
        _selectedChord.value = null
        _songs.value = null
        _error.value = null
    }

    fun onChordSelected(shorthand: DegreeShorthand) {
        val rootNatural = _selectedRootNote.value ?: return
        _selectedChord.value = shorthand

        val chord = Chord(
            note = Note(rootNatural, Accidental.NONE),
            degreeShorthand = shorthand
        )

        searchSongs(chord.toQueryString())
    }

    fun clearSelection() {
        _selectedRootNote.value = null
        _selectedChord.value = null
        _songs.value = null
        _error.value = null
        _isLoading.value = false
    }

    private fun searchSongs(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            when (val result = getSongsInteractor.get(
                GetSongsInteractor.RequestValues(query)
            )) {

                is Result.Failure -> {
                    _error.value = result.error
                    _songs.value = null
                }

                is Result.Success -> {
                    _songs.value = result.result
                }
            }

            _isLoading.value = false
        }
    }
}