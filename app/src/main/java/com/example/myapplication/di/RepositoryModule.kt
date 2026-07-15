package com.example.myapplication.di

import com.example.myapplication.feature.artist.data.repository.ArtistRepositoryImpl
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import com.example.myapplication.feature.track.data.repository.TrackRepositoryImpl
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindArtistRepository(implementation: ArtistRepositoryImpl): ArtistRepository

    @Binds
    abstract fun bindTrackRepository(implementation: TrackRepositoryImpl): TrackRepository
}
