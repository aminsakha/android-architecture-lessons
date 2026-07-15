package com.example.myapplication.feature.artist.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import com.example.myapplication.feature.artist.domain.usecase.ObserveArtistHistoryUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ArtistHistoryViewModel @Inject constructor(
    observeHistory: ObserveArtistHistoryUseCase
) : ViewModel() {
    val history: StateFlow<List<ArtistSearchHistory>> = observeHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
