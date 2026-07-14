package com.example.myapplication.feature.track.domain.repository

import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import kotlinx.coroutines.flow.Flow

interface TrackRepository {
    suspend fun searchTracks(artistQuery: String, trackQuery: String): List<Track>
    fun observeHistory(): Flow<List<TrackSearchHistory>>
    suspend fun clearHistory()
}
