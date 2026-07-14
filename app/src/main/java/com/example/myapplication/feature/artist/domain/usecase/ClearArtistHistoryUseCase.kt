package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import javax.inject.Inject

class ClearArtistHistoryUseCase @Inject constructor(
    private val repository: ArtistRepository
) {
    suspend operator fun invoke() = repository.clearHistory()
}
