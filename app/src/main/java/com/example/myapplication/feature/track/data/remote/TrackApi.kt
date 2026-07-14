package com.example.myapplication.feature.track.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Query

interface TrackApi {
    @GET("searchtrack.php")
    suspend fun searchTracks(
        @Query("s") artistName: String,
        @Query("t") trackName: String
    ): TrackResponse
}

data class TrackResponse(
    val track: List<TrackDto>?
)

data class TrackDto(
    @SerializedName("idTrack") val id: String?,
    @SerializedName("strTrack") val name: String?,
    @SerializedName("strArtist") val artistName: String?,
    @SerializedName("strAlbum") val albumName: String?,
    @SerializedName("strGenre") val genre: String?
)
