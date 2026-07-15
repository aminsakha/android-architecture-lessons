package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.data.repository.TrackRepositoryImpl
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow

class ObserveTrackHistoryUseCase(
    private val repository: TrackRepository = TrackRepositoryImpl()
) {
    operator fun invoke(): Flow<List<TrackSearchHistory>> = repository.observeHistory()
}
