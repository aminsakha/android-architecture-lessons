package com.example.myapplication.feature.track.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackHistoryDao {
    @Insert
    suspend fun insert(item: TrackHistoryEntity)

    @Query("SELECT * FROM track_search_history ORDER BY searchedAt DESC")
    fun observeAll(): Flow<List<TrackHistoryEntity>>

    @Query("DELETE FROM track_search_history")
    suspend fun clear()
}
