package com.example.myapplication.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeScreenRoute

@Serializable
object SimpleScreenRoute

@Serializable
data class GreetingScreenRoute(
    val name: String
)
