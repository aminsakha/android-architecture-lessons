package com.example.myapplication.feature.track.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.usecase.ClearTrackHistoryUseCase
import com.example.myapplication.feature.track.domain.usecase.ObserveTrackHistoryUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TrackHistoryViewModel @Inject constructor(
    observeHistory: ObserveTrackHistoryUseCase,
    private val clearHistory: ClearTrackHistoryUseCase
) : ViewModel() {
    val history: StateFlow<List<TrackSearchHistory>> = observeHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun clear() {
        viewModelScope.launch { clearHistory() }
    }
}
