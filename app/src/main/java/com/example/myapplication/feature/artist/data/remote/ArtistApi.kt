package com.example.myapplication.feature.artist.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistApi {
    @GET("search.php")
    suspend fun searchArtists(@Query("s") artistName: String): ArtistResponse
}

data class ArtistResponse(
    val artists: List<ArtistDto>?
)

data class ArtistDto(
    @SerializedName("idArtist") val id: String?,
    @SerializedName("strArtist") val name: String?,
    @SerializedName("strGenre") val genre: String?,
    @SerializedName("strCountry") val country: String?,
    @SerializedName("strBiographyEN") val biography: String?
)
