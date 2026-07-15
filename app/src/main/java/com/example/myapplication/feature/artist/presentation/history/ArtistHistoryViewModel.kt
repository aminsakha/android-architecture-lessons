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
import javax.inject.Inject

@HiltViewModel
class ArtistHistoryViewModel @Inject constructor(
    observeHistory: ObserveArtistHistoryUseCase
) : ViewModel() {
    val uiState: StateFlow<ArtistHistoryContract.UiState> = observeHistory()
        .map { history -> ArtistHistoryContract.UiState(history = history) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ArtistHistoryContract.UiState()
        )

    private val _sideEffect = MutableSharedFlow<ArtistHistoryContract.SideEffect>()
    val sideEffect: SharedFlow<ArtistHistoryContract.SideEffect> = _sideEffect.asSharedFlow()
}
