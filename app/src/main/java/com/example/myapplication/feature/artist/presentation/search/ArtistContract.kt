package com.example.myapplication.feature.artist.presentation.search

import com.example.myapplication.feature.artist.domain.model.Artist

object ArtistContract {
    data class UiState(
        val query: String = "",
        val artists: List<Artist> = emptyList(),
        val isLoading: Boolean = false,
        val hasSearched: Boolean = false,
        val errorMessage: String? = null
    )

    sealed interface UiAction {
        data class QueryChanged(val query: String) : UiAction
        data object Search : UiAction
    }

    sealed interface SideEffect
}
