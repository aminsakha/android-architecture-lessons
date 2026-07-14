package com.example.myapplication.feature.artist.domain.repository

import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import kotlinx.coroutines.flow.Flow

interface ArtistRepository {
    suspend fun searchArtists(query: String): List<Artist>
    fun observeHistory(): Flow<List<ArtistSearchHistory>>
    suspend fun clearHistory()
}
