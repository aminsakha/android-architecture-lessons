package com.example.myapplication.feature.track.data.mapper

import com.example.myapplication.feature.track.data.remote.TrackDto
import com.example.myapplication.feature.track.domain.model.Track

fun TrackDto.toDomain(): Track = Track(
    id = id.orEmpty(),
    name = name.orEmpty(),
    artistName = artistName.orEmpty(),
    albumName = albumName.orEmpty(),
    genre = genre.orEmpty()
)
