package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.domain.repository.TrackRepository

class ClearTrackHistoryUseCase(
    private val repository: TrackRepository
) {
    suspend operator fun invoke() = repository.clearHistory()
}
