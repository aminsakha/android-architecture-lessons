package com.example.myapplication.feature.artist.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.artist.domain.usecase.ObserveArtistHistoryUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArtistHistoryViewModel @Inject constructor(
    observeHistory: ObserveArtistHistoryUseCase
) : ViewModel() {
    private val _uiState =
        MutableStateFlow(ArtistHistoryContract.UiState())
    val uiState: StateFlow<ArtistHistoryContract.UiState> =
        _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            observeHistory().collect { history ->
                _uiState.update {
                    it.copy(history = history)
                }
            }
        }
    }

    private val _sideEffect = MutableSharedFlow<ArtistHistoryContract.SideEffect>()
    val sideEffect: SharedFlow<ArtistHistoryContract.SideEffect> = _sideEffect.asSharedFlow()
}
