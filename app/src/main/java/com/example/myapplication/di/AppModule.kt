package com.example.myapplication.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.core.database.MusicDatabase
import com.example.myapplication.feature.artist.data.local.ArtistHistoryDao
import com.example.myapplication.feature.artist.data.remote.ArtistApi
import com.example.myapplication.feature.track.data.local.TrackHistoryDao
import com.example.myapplication.feature.track.data.remote.TrackApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl("https://www.theaudiodb.com/api/v1/json/123/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    fun provideArtistApi(retrofit: Retrofit): ArtistApi =
        retrofit.create(ArtistApi::class.java)

    @Provides
    fun provideTrackApi(retrofit: Retrofit): TrackApi =
        retrofit.create(TrackApi::class.java)

    @Provides
    @Singleton
    fun provideMusicDatabase(@ApplicationContext context: Context): MusicDatabase =
        Room.databaseBuilder(context, MusicDatabase::class.java, "music.db").build()

    @Provides
    fun provideArtistHistoryDao(database: MusicDatabase): ArtistHistoryDao =
        database.artistHistoryDao()

    @Provides
    fun provideTrackHistoryDao(database: MusicDatabase): TrackHistoryDao =
        database.trackHistoryDao()
}
