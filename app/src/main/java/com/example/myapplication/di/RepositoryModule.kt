package com.example.myapplication.di

import com.example.myapplication.feature.artist.data.repository.ArtistRepositoryImpl
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import com.example.myapplication.feature.track.data.repository.TrackRepositoryImpl
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    fun provideArtistRepository(implementation: ArtistRepositoryImpl): ArtistRepository =
        implementation

    @Provides
    fun provideTrackRepository(implementation: TrackRepositoryImpl): TrackRepository =
        implementation
}
