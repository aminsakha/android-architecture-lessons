package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.screen.HomeScreen
import com.example.myapplication.screen.NoParamScreen
import com.example.myapplication.screen.WithParamScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onOpenNoParam = {
                    navController.navigate(NoParamRoute)
                },
                onOpenWithParam = {
                    navController.navigate(WithParamRoute(name = "Amin"))
                }
            )
        }

        composable<NoParamRoute> {
            NoParamScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<WithParamRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<WithParamRoute>()

            WithParamScreen(
                name = route.name,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
