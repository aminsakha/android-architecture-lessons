package com.example.myapplication.feature.artist.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtistHistoryDao {
    @Insert
    suspend fun insert(item: ArtistHistoryEntity)

    @Query("SELECT * FROM artist_search_history ORDER BY searchedAt DESC")
    fun observeAll(): Flow<List<ArtistHistoryEntity>>

    @Query("DELETE FROM artist_search_history")
    suspend fun clear()
}
