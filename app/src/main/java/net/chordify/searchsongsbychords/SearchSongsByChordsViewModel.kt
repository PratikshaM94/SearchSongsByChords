package net.chordify.searchsongsbychords

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import net.chordify.domain_layer.usecases.GetSongsInteractor
import net.chordify.domain_layer.utilities.Result
import net.chordify.searchsongsbychords.mappers.toChordOrNull
import net.chordify.searchsongsbychords.mappers.toStringOrNull
import javax.inject.Inject

@HiltViewModel
class SearchSongsByChordsViewModel @Inject constructor(
    private val getSongsInteractor: GetSongsInteractor
) : ViewModel() {

    private val _onSongs = MutableLiveData<String>()
    val onSongs: LiveData<String> = _onSongs

    private val _onError = MutableLiveData<String>()
    val onError: LiveData<String> = _onError

    fun searchSongs(query: String) {
        viewModelScope.launch {
            query.toChordOrNull()?.let { chord ->
                _onSongs.value = when (val result = getSongsInteractor.get(GetSongsInteractor.RequestValues(query))) {
                    is Result.Failure -> null
                    is Result.Success -> result.result.joinToString(separator = "") { song ->
                        song.toStringOrNull() ?: ""
                    }
                }
            } ?: run { _onError.value = query }
        }
    }
}