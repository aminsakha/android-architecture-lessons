package com.example.myapplication.feature.track.data.repository

import com.example.myapplication.core.database.MusicDatabase
import com.example.myapplication.core.network.RetrofitProvider
import com.example.myapplication.feature.track.data.local.TrackHistoryDao
import com.example.myapplication.feature.track.data.local.TrackHistoryEntity
import com.example.myapplication.feature.track.data.mapper.toDomain
import com.example.myapplication.feature.track.data.remote.TrackApi
import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TrackRepositoryImpl(
    private val api: TrackApi = RetrofitProvider.create().create(TrackApi::class.java),
    private val historyDao: TrackHistoryDao = MusicDatabase.getInstance().trackHistoryDao()
) : TrackRepository {
    override suspend fun searchTracks(
        artistQuery: String,
        trackQuery: String
    ): List<Track> {
        historyDao.insert(
            TrackHistoryEntity(
                artistQuery = artistQuery,
                trackQuery = trackQuery
            )
        )
        return api.searchTracks(artistQuery, trackQuery).track.orEmpty().map { it.toDomain() }
    }

    override fun observeHistory(): Flow<List<TrackSearchHistory>> =
        historyDao.observeAll().map { items ->
            items.map {
                TrackSearchHistory(
                    id = it.id,
                    artistQuery = it.artistQuery,
                    trackQuery = it.trackQuery
                )
            }
        }
}
