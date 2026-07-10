package com.example.myapplication

import retrofit2.http.GET
import retrofit2.http.Query

interface UsersApi {
    @GET("api/")
    suspend fun getUsers(
        @Query("results") results: Int = 10
    ): UsersResponse
}

