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
        startDestination = HomeScreenRoute
    ) {
        composable<HomeScreenRoute> {
            HomeScreen(
                onOpenNoParam = {
                    navController.navigate(SimpleScreenRoute)
                },
                onOpenWithParam = {
                    navController.navigate(GreetingScreenRoute(name = "Amin"))
                }
            )
        }

        composable<SimpleScreenRoute> {
            NoParamScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<GreetingScreenRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<GreetingScreenRoute>()

            WithParamScreen(
                name = route.name,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
