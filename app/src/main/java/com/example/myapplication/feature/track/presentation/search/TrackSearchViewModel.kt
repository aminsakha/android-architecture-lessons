package com.example.myapplication.feature.track.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.usecase.SearchTracksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

data class TrackSearchUiState(
    val artistQuery: String = "",
    val trackQuery: String = "",
    val tracks: List<Track> = emptyList(),
    val isLoading: Boolean = false,
    val hasSearched: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class TrackSearchViewModel @Inject constructor(
    private val searchTracks: SearchTracksUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(TrackSearchUiState())
    val uiState: StateFlow<TrackSearchUiState> = _uiState.asStateFlow()

    fun onArtistQueryChange(query: String) {
        _uiState.update { it.copy(artistQuery = query, errorMessage = null) }
    }

    fun onTrackQueryChange(query: String) {
        _uiState.update { it.copy(trackQuery = query, errorMessage = null) }
    }

    fun search() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                searchTracks(
                    artistQuery = _uiState.value.artistQuery,
                    trackQuery = _uiState.value.trackQuery
                )
            }.onSuccess { tracks ->
                _uiState.update {
                    it.copy(tracks = tracks, isLoading = false, hasSearched = true)
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        tracks = emptyList(),
                        isLoading = false,
                        hasSearched = true,
                        errorMessage = error.message ?: "Track search failed."
                    )
                }
            }
        }
    }
}
