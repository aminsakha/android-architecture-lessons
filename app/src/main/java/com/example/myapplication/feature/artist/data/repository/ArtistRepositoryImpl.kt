package com.example.myapplication.feature.artist.data.repository

import com.example.myapplication.feature.artist.data.local.ArtistHistoryDao
import com.example.myapplication.feature.artist.data.local.ArtistHistoryEntity
import com.example.myapplication.feature.artist.data.remote.ArtistApi
import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ArtistRepositoryImpl @Inject constructor(
    private val api: ArtistApi,
    private val historyDao: ArtistHistoryDao
) : ArtistRepository {
    override suspend fun searchArtists(query: String): List<Artist> {
        historyDao.insert(ArtistHistoryEntity(query = query))
        return api.searchArtists(query).artists.orEmpty().map { artist ->
            Artist(
                id = artist.id.orEmpty(),
                name = artist.name.orEmpty(),
                genre = artist.genre.orEmpty(),
                country = artist.country.orEmpty(),
                biography = artist.biography.orEmpty()
            )
        }
    }

    override fun observeHistory(): Flow<List<ArtistSearchHistory>> =
        historyDao.observeAll().map { items ->
            items.map { ArtistSearchHistory(id = it.id, query = it.query) }
        }

    override suspend fun clearHistory() = historyDao.clear()
}
