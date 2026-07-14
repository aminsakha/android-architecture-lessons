package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class SearchTracksUseCaseTest {
    private val repository = FakeTrackRepository()
    private val useCase = SearchTracksUseCase(repository)

    @Test
    fun trimsBothQueriesBeforeSearching() = runBlocking {
        useCase("  Coldplay ", " Yellow  ")

        assertEquals("Coldplay", repository.lastArtistQuery)
        assertEquals("Yellow", repository.lastTrackQuery)
    }

    @Test
    fun rejectsBlankTrackQuery() {
        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking { useCase("Coldplay", " ") }
        }

        assertEquals("Enter a track name.", error.message)
    }
}

private class FakeTrackRepository : TrackRepository {
    var lastArtistQuery: String? = null
    var lastTrackQuery: String? = null

    override suspend fun searchTracks(
        artistQuery: String,
        trackQuery: String
    ): List<Track> {
        lastArtistQuery = artistQuery
        lastTrackQuery = trackQuery
        return emptyList()
    }

    override fun observeHistory(): Flow<List<TrackSearchHistory>> = emptyFlow()
    override suspend fun clearHistory() = Unit
}
