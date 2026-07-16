package com.example.myapplication.feature.artist.data.repository

import com.example.myapplication.feature.artist.data.local.ArtistHistoryDao
import com.example.myapplication.feature.artist.data.local.ArtistHistoryEntity
import com.example.myapplication.feature.artist.data.mapper.toDomain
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
        return api.searchArtists(query).artists.orEmpty().map { it.toDomain() }
    }

    override fun observeHistory(): Flow<List<ArtistSearchHistory>> {
        return historyDao.observeAll().map { currentDatabaseItems ->
            currentDatabaseItems.map { databaseItem ->
                databaseItem.toDomain()
            }
        }
    }
}
