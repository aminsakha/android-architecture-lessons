package com.example.myapplication.feature.artist.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.artist.domain.usecase.SearchArtistsUseCase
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
class ArtistSearchViewModel @Inject constructor(
    private val searchArtists: SearchArtistsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ArtistContract.UiState())
    val uiState: StateFlow<ArtistContract.UiState> = _uiState.asStateFlow()

    private val _sideEffect = MutableSharedFlow<ArtistContract.SideEffect>()
    val sideEffect: SharedFlow<ArtistContract.SideEffect> = _sideEffect.asSharedFlow()

    fun onAction(action: ArtistContract.UiAction) {
        when (action) {
            is ArtistContract.UiAction.QueryChanged -> {
                _uiState.update { it.copy(query = action.query, errorMessage = null) }
            }
            ArtistContract.UiAction.Search -> search()
        }
    }

    private fun search() {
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
