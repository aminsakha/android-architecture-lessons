package com.example.myapplication.feature.track.data.mapper

import com.example.myapplication.feature.track.data.local.TrackHistoryEntity
import com.example.myapplication.feature.track.data.remote.TrackDto
import com.example.myapplication.feature.track.domain.model.Track
import com.example.myapplication.feature.track.domain.model.TrackSearchHistory

fun TrackDto.toDomain(): Track = Track(
    id = id.orEmpty(),
    name = name.orEmpty(),
    artistName = artistName.orEmpty(),
    albumName = albumName.orEmpty(),
    genre = genre.orEmpty()
)

fun TrackHistoryEntity.toDomain(): TrackSearchHistory = TrackSearchHistory(
    id = id,
    artistQuery = artistQuery,
    trackQuery = trackQuery
)
