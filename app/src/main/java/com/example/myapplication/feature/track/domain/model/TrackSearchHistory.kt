package com.example.myapplication.feature.track.domain.model

data class TrackSearchHistory(
    val id: Long,
    val artistQuery: String,
    val trackQuery: String
)
