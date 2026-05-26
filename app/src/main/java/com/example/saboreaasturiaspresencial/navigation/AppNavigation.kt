package com.example.saboreaasturiaspresencial.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.saboreaasturiaspresencial.presentation.details.RecetaDetailsScreen
import com.example.saboreaasturiaspresencial.presentation.favorites.FavoritesRoute
import com.example.saboreaasturiaspresencial.presentation.home.RecetasListRoute
import com.example.saboreaasturiaspresencial.presentation.today.TodayRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = currentDestination?.hierarchy?.any { destination ->
        destination.route in bottomBarDestination
    } ?: false

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                MainBottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.HomeScreen.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = AppDestination.HomeScreen.route) {
                RecetasListRoute(
                    onRecetaClick = { recetaId ->
                        navController.navigate(AppDestination.DetailsScreen.crearRoute(recetaId))
                    }
                )
            }

            composable(route = AppDestination.FavoriteScreen.route) {
                FavoritesRoute(
                    onRecetaClick = { recetaId ->
                        navController.navigate(AppDestination.DetailsScreen.crearRoute(recetaId))
                    }
                )
            }

            composable(route = AppDestination.TodayScreen.route) {
                TodayRoute(
                    onRecetaClick = { recetaId ->
                        navController.navigate(AppDestination.DetailsScreen.crearRoute(recetaId))
                    }
                )
            }

            composable(
                route = AppDestination.DetailsScreen.route,
                arguments = listOf(
                    navArgument(name = "recetaId") {
                        type = NavType.IntType
                    }
                )
            ) { navBackStackEntry ->
                val recetaId = navBackStackEntry.arguments?.getInt("recetaId") ?: 0

                RecetaDetailsScreen(
                    recetaId = recetaId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
