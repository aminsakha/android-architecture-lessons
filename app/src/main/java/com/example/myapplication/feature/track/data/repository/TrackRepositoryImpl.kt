package com.example.myapplication.feature.track.data.repository

import com.example.myapplication.feature.track.data.local.TrackHistoryDao
import com.example.myapplication.feature.track.data.local.TrackHistoryEntity
import com.example.myapplication.feature.track.data.remote.TrackApi
import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TrackRepositoryImpl @Inject constructor(
    private val api: TrackApi,
    private val historyDao: TrackHistoryDao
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
        return api.searchTracks(artistQuery, trackQuery).track.orEmpty().map { track ->
            Track(
                id = track.id.orEmpty(),
                name = track.name.orEmpty(),
                artistName = track.artistName.orEmpty(),
                albumName = track.albumName.orEmpty(),
                genre = track.genre.orEmpty()
            )
        }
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

    override suspend fun clearHistory() = historyDao.clear()
}
