package com.example.myapplication.feature.track.domain.usecase

import com.example.myapplication.feature.track.domain.repository.TrackRepository
import javax.inject.Inject

class ClearTrackHistoryUseCase @Inject constructor(
    private val repository: TrackRepository
) {
    suspend operator fun invoke() = repository.clearHistory()
}
