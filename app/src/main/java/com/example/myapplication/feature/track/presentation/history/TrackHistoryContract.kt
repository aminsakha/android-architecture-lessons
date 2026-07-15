package com.example.myapplication.feature.track.presentation.history

import com.example.myapplication.feature.track.domain.model.TrackSearchHistory

object TrackHistoryContract {
    data class UiState(
        val history: List<TrackSearchHistory> = emptyList()
    )

    sealed interface UiAction

    sealed interface SideEffect
}
