package com.example.myapplication.core.di

import com.example.myapplication.feature.artist.data.remote.ArtistApi
import com.example.myapplication.feature.track.data.remote.TrackApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl("https://www.theaudiodb.com/api/v1/json/123/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides
    @Singleton
    fun provideArtistApi(retrofit: Retrofit): ArtistApi =
        retrofit.create(ArtistApi::class.java)

    @Provides
    @Singleton
    fun provideTrackApi(retrofit: Retrofit): TrackApi =
        retrofit.create(TrackApi::class.java)
}
