package com.example.myapplication.feature.artist.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artist_search_history")
data class ArtistHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val query: String,
    val searchedAt: Long = System.currentTimeMillis()
)
