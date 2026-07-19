package net.chordify.searchsongsbychords

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.ViewCompositionStrategy
import dagger.hilt.android.AndroidEntryPoint
import net.chordify.searchsongsbychords.databinding.ActivitySearchSongsByChordsBinding
import net.chordify.searchsongsbychords.views.ChordSearchQuery
import net.chordify.searchsongsbychords.views.ChordSearchQueryAction

@AndroidEntryPoint
class SearchSongsByChordsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchSongsByChordsBinding
    private val viewModel: SearchSongsByChordsViewModel by viewModels()
    private var searchQuery: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_SearchSongsByChords_NoActionBar)

        binding = ActivitySearchSongsByChordsBinding.inflate(layoutInflater)

        setupBindings()
        setupObservers()

        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
    }

    private fun setupBindings() {
        binding.buttonSearch.setOnClickListener {
            searchQuery?.let { viewModel.searchSongs(it) }
        }

        binding.textinputlayoutChord.apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                ChordSearchQuery { onAction ->
                    when (onAction) {
                        ChordSearchQueryAction.SearchSongs -> searchQuery?.let {
                            viewModel.searchSongs(it)
                        } ?: run { binding.textviewSearchResult.text = getString(R.string.error_no_query) }
                        is ChordSearchQueryAction.QueryChanged -> searchQuery = onAction.query
                    }
                }
            }
        }
    }

    private fun setupObservers() {
        viewModel.onSongs.observe(this) {
            it?.let {
                binding.textviewSearchResult.text = it
            } ?: run { binding.textviewSearchResult.text = getString(R.string.no_songs_found) }
        }

        viewModel.onError.observe(this) {
            binding.textviewSearchResult.text = getString(R.string.error_parsing_query, it)
        }
    }
}