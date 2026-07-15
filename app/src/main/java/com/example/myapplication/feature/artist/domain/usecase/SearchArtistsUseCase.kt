package com.example.myapplication.feature.artist.domain.usecase

import com.example.myapplication.feature.artist.data.repository.ArtistRepositoryImpl
import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.repository.ArtistRepository

class SearchArtistsUseCase(
    private val repository: ArtistRepository = ArtistRepositoryImpl()
) {
    suspend operator fun invoke(query: String): List<Artist> {
        val cleanQuery = query.trim()
        require(cleanQuery.isNotEmpty()) { "Enter an artist name." }
        return repository.searchArtists(cleanQuery)
    }
}
