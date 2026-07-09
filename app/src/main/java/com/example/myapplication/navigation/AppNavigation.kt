package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.screen.GreetingScreen
import com.example.myapplication.screen.HomeScreen
import com.example.myapplication.screen.SimpleScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeScreenRoute
    ) {
        composable<HomeScreenRoute> {
            HomeScreen(
                onOpenSimpleScreenClicked = {
                    navController.navigate(SimpleScreenRoute)
                },
                onOpenGreetingScreenClicked = {
                    navController.navigate(GreetingScreenRoute(name = "Amin"))
                }
            )
        }

        composable<SimpleScreenRoute> {
            SimpleScreen(
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }

        composable<GreetingScreenRoute> { backStackEntry ->
            val route = backStackEntry.toRoute<GreetingScreenRoute>()

            GreetingScreen(
                name = route.name,
                onBackClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}
