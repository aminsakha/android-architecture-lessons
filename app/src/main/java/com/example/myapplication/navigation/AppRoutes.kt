package com.example.myapplication.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
object NoParamRoute

@Serializable
data class WithParamRoute(
    val name: String
)
