package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveArtistHistoryUseCase @Inject constructor(
    private val repository: ArtistRepository
) {
    operator fun invoke(): Flow<List<ArtistSearchHistory>> = repository.observeHistory()
}
