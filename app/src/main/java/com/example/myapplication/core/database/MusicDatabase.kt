package com.example.myapplication.core.database

import android.content.Context
import androidx.room.Room
import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication.feature.artist.data.local.ArtistHistoryDao
import com.example.myapplication.feature.artist.data.local.ArtistHistoryEntity
import com.example.myapplication.feature.track.data.local.TrackHistoryDao
import com.example.myapplication.feature.track.data.local.TrackHistoryEntity

@Database(
    entities = [ArtistHistoryEntity::class, TrackHistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MusicDatabase : RoomDatabase() {
    abstract fun artistHistoryDao(): ArtistHistoryDao
    abstract fun trackHistoryDao(): TrackHistoryDao

    companion object {
        @Volatile
        private var instance: MusicDatabase? = null

        fun initialize(context: Context) {
            if (instance != null) return

            synchronized(this) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                        context,
                        MusicDatabase::class.java,
                        "music.db"
                    ).build()
                }
            }
        }

        fun getInstance(): MusicDatabase = checkNotNull(instance) {
            "MusicDatabase must be initialized before use."
        }
    }
}
