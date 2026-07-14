package com.example.myapplication.core.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.core.database.MusicDatabase
import com.example.myapplication.core.network.RetrofitProvider
import com.example.myapplication.feature.artist.data.remote.ArtistApi
import com.example.myapplication.feature.artist.data.repository.ArtistRepositoryImpl
import com.example.myapplication.feature.artist.domain.usecase.ClearArtistHistoryUseCase
import com.example.myapplication.feature.artist.domain.usecase.ObserveArtistHistoryUseCase
import com.example.myapplication.feature.artist.domain.usecase.SearchArtistsUseCase
import com.example.myapplication.feature.track.data.remote.TrackApi
import com.example.myapplication.feature.track.data.repository.TrackRepositoryImpl
import com.example.myapplication.feature.track.domain.usecase.ClearTrackHistoryUseCase
import com.example.myapplication.feature.track.domain.usecase.ObserveTrackHistoryUseCase
import com.example.myapplication.feature.track.domain.usecase.SearchTracksUseCase

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder(
        context,
        MusicDatabase::class.java,
        "music.db"
    ).build()

    private val retrofit = RetrofitProvider.create()

    private val artistRepository = ArtistRepositoryImpl(
        api = retrofit.create(ArtistApi::class.java),
        historyDao = database.artistHistoryDao()
    )

    private val trackRepository = TrackRepositoryImpl(
        api = retrofit.create(TrackApi::class.java),
        historyDao = database.trackHistoryDao()
    )

    val searchArtists = SearchArtistsUseCase(artistRepository)
    val observeArtistHistory = ObserveArtistHistoryUseCase(artistRepository)
    val clearArtistHistory = ClearArtistHistoryUseCase(artistRepository)
    val searchTracks = SearchTracksUseCase(trackRepository)
    val observeTrackHistory = ObserveTrackHistoryUseCase(trackRepository)
    val clearTrackHistory = ClearTrackHistoryUseCase(trackRepository)
}
