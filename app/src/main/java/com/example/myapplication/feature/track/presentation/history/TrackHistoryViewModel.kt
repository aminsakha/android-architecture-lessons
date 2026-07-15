package com.example.myapplication.feature.track.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.track.domain.usecase.ObserveTrackHistoryUseCase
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
class TrackHistoryViewModel @Inject constructor(
    observeHistory: ObserveTrackHistoryUseCase
) : ViewModel() {
    val uiState: StateFlow<TrackHistoryContract.UiState> = observeHistory()
        .map { history -> TrackHistoryContract.UiState(history = history) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = TrackHistoryContract.UiState()
        )

    private val _sideEffect = MutableSharedFlow<TrackHistoryContract.SideEffect>()
    val sideEffect: SharedFlow<TrackHistoryContract.SideEffect> = _sideEffect.asSharedFlow()
}
