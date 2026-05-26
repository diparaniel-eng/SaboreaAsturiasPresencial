package com.example.saboreaasturiaspresencial.navigation

sealed class AppDestination(val route: String) {
    data object HomeScreen : AppDestination(route = "home")
    data object FavoriteScreen : AppDestination(route = "favorites")
    data object TodayScreen : AppDestination(route = "today")
    data object DetailsScreen : AppDestination(route = "details/{recetaId}") {
        fun crearRoute(recetaId: Int) = "details/$recetaId"
    }
}
