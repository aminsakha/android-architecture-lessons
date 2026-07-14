package com.example.myapplication.feature.track.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "track_search_history")
data class TrackHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val artistQuery: String,
    val trackQuery: String,
    val searchedAt: Long = System.currentTimeMillis()
)
