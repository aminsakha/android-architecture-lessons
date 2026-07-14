package com.example.myapplication.feature.artist.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.usecase.SearchArtistsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class ArtistSearchUiState(
    val query: String = "",
    val artists: List<Artist> = emptyList(),
    val isLoading: Boolean = false,
    val hasSearched: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class ArtistSearchViewModel @Inject constructor(
    private val searchArtists: SearchArtistsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArtistSearchUiState())
    val uiState: StateFlow<ArtistSearchUiState> = _uiState.asStateFlow()

    fun onQueryChange(query: String) {
        _uiState.update { it.copy(query = query, errorMessage = null) }
    }

    fun search() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching { searchArtists(_uiState.value.query) }
                .onSuccess { artists ->
                    _uiState.update {
                        it.copy(artists = artists, isLoading = false, hasSearched = true)
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            artists = emptyList(),
                            isLoading = false,
                            hasSearched = true,
                            errorMessage = error.message ?: "Artist search failed."
                        )
                    }
                }
        }
    }
}
