package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.domain.model.TrackSearchHistory
import com.example.myapplication.feature.track.domain.repository.TrackRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveTrackHistoryUseCase @Inject constructor(
    private val repository: TrackRepository
) {
    operator fun invoke(): Flow<List<TrackSearchHistory>> = repository.observeHistory()
}
