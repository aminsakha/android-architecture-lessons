package com.example.myapplication.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.feature.artist.presentation.history.ArtistHistoryViewModel
import com.example.myapplication.feature.artist.presentation.search.ArtistSearchViewModel
import com.example.myapplication.feature.track.presentation.history.TrackHistoryViewModel
import com.example.myapplication.feature.track.presentation.search.TrackSearchViewModel

class MusicViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(ArtistSearchViewModel::class.java) ->
            ArtistSearchViewModel(container.searchArtists) as T
        modelClass.isAssignableFrom(ArtistHistoryViewModel::class.java) ->
            ArtistHistoryViewModel(
                container.observeArtistHistory,
                container.clearArtistHistory
            ) as T
        modelClass.isAssignableFrom(TrackSearchViewModel::class.java) ->
            TrackSearchViewModel(container.searchTracks) as T
        modelClass.isAssignableFrom(TrackHistoryViewModel::class.java) ->
            TrackHistoryViewModel(
                container.observeTrackHistory,
                container.clearTrackHistory
            ) as T
        else -> error("Unknown ViewModel: ${modelClass.name}")
    }
}
