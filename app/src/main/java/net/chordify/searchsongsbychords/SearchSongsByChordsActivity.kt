package net.chordify.searchsongsbychords

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dagger.hilt.android.AndroidEntryPoint
import net.chordify.searchsongsbychords.views.SearchSongsByChordsScreen

@AndroidEntryPoint
class SearchSongsByChordsActivity : AppCompatActivity() {

    private val viewModel: SearchSongsByChordsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_SearchSongsByChords_NoActionBar)

        enableEdgeToEdge()

        setContent {
            SearchSongsByChordsScreen(viewModel = viewModel)
        }
    }
}
