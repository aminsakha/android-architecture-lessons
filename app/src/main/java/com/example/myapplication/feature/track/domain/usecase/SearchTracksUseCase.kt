package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import javax.inject.Inject

class SearchTracksUseCase @Inject constructor(
    private val repository: TrackRepository
) {
    suspend operator fun invoke(artistQuery: String, trackQuery: String): List<Track> {
        val cleanArtistQuery = artistQuery.trim()
        val cleanTrackQuery = trackQuery.trim()
        require(cleanArtistQuery.isNotEmpty()) { "Enter an artist name." }
        require(cleanTrackQuery.isNotEmpty()) { "Enter a track name." }
        return repository.searchTracks(cleanArtistQuery, cleanTrackQuery)
    }
}
