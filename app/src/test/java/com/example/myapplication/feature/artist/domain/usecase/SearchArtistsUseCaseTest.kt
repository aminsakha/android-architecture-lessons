package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class SearchArtistsUseCaseTest {
    private val repository = FakeArtistRepository()
    private val useCase = SearchArtistsUseCase(repository)

    @Test
    fun trimsQueryBeforeSearching() = runBlocking {
        useCase("  Coldplay  ")

        assertEquals("Coldplay", repository.lastQuery)
    }

    @Test
    fun rejectsBlankQuery() {
        val error = assertThrows(IllegalArgumentException::class.java) {
            runBlocking { useCase("   ") }
        }

        assertEquals("Enter an artist name.", error.message)
    }
}

private class FakeArtistRepository : ArtistRepository {
    var lastQuery: String? = null

    override suspend fun searchArtists(query: String): List<Artist> {
        lastQuery = query
        return emptyList()
    }

    override fun observeHistory(): Flow<List<ArtistSearchHistory>> = emptyFlow()
    override suspend fun clearHistory() = Unit
}
