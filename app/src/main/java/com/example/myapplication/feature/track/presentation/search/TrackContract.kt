package com.example.myapplication.feature.track.presentation.search

import com.example.myapplication.feature.track.domain.model.Track

object TrackContract {
    data class UiState(
        val artistQuery: String = "",
        val trackQuery: String = "",
        val tracks: List<Track> = emptyList(),
        val isLoading: Boolean = false,
        val hasSearched: Boolean = false,
        val errorMessage: String? = null
    )

    sealed interface UiAction {
        data class ArtistQueryChanged(val query: String) : UiAction
        data class TrackQueryChanged(val query: String) : UiAction
        data object Search : UiAction
    }

    sealed interface SideEffect
}
