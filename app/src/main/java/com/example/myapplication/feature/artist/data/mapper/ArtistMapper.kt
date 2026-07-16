package com.example.myapplication.feature.artist.data.mapper

import com.example.myapplication.feature.artist.data.local.ArtistHistoryEntity
import com.example.myapplication.feature.artist.data.remote.ArtistDto
import com.example.myapplication.feature.artist.domain.model.Artist
import com.example.myapplication.feature.artist.domain.model.ArtistSearchHistory

fun ArtistDto.toDomain(): Artist = Artist(
    id = id.orEmpty(),
    name = name.orEmpty(),
    genre = genre.orEmpty(),
    country = country.orEmpty(),
    biography = biography.orEmpty()
)

fun ArtistHistoryEntity.toDomain(): ArtistSearchHistory = ArtistSearchHistory(
    id = id,
    query = query
)
