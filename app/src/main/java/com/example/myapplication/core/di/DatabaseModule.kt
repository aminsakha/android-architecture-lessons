package com.example.myapplication.core.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.core.database.MusicDatabase
import com.example.myapplication.feature.artist.data.local.ArtistHistoryDao
import com.example.myapplication.feature.track.data.local.TrackHistoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MusicDatabase =
        Room.databaseBuilder(
            context,
            MusicDatabase::class.java,
            "music.db"
        ).build()

    @Provides
    fun provideArtistHistoryDao(database: MusicDatabase): ArtistHistoryDao =
        database.artistHistoryDao()

    @Provides
    fun provideTrackHistoryDao(database: MusicDatabase): TrackHistoryDao =
        database.trackHistoryDao()
}
