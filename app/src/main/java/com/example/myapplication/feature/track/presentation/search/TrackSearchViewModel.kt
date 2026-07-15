package com.example.myapplication.feature.track.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.track.domain.usecase.SearchTracksUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TrackSearchViewModel @Inject constructor(
    private val searchTracks: SearchTracksUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(TrackContract.UiState())
    val uiState: StateFlow<TrackContract.UiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<TrackContract.SideEffect>()
    val sideEffect: SharedFlow<TrackContract.SideEffect> = _sideEffect.asSharedFlow()

    fun onAction(action: TrackContract.UiAction) {
        when (action) {
            is TrackContract.UiAction.ArtistQueryChanged -> {
                _uiState.update { it.copy(artistQuery = action.query, errorMessage = null) }
            }
            is TrackContract.UiAction.TrackQueryChanged -> {
                _uiState.update { it.copy(trackQuery = action.query, errorMessage = null) }
            }
            TrackContract.UiAction.Search -> search()
        }
    }

    private fun search() {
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
