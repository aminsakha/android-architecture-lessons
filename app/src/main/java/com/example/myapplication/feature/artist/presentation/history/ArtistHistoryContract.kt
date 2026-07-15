package com.example.myapplication.feature.artist.presentation.history

import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory

object ArtistHistoryContract {
    data class UiState(
        val history: List<ArtistSearchHistory> = emptyList()
    )

    sealed interface UiAction

    sealed interface SideEffect
}
