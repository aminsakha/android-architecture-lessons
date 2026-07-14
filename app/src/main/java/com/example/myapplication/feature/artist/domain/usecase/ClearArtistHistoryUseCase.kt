package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.domain.repository.ArtistRepository

class ClearArtistHistoryUseCase(
    private val repository: ArtistRepository
) {
    suspend operator fun invoke() = repository.clearHistory()
}
