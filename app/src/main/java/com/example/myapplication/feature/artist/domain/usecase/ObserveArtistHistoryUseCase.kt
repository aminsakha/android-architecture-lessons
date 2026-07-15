package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.data.repository.ArtistRepositoryImpl
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository
import kotlinx.coroutines.flow.Flow

class ObserveArtistHistoryUseCase(
    private val repository: ArtistRepository = ArtistRepositoryImpl()
) {
    operator fun invoke(): Flow<List<ArtistSearchHistory>> = repository.observeHistory()
}
