package com.example.saboreaasturiaspresencial.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.saboreaasturiaspresencial.presentation.details.RecetaDetailsScreen
import com.example.saboreaasturiaspresencial.presentation.home.RecetasListRoute

@Composable
fun AppNavigation(){
    val navController= rememberNavController()

    Scaffold(modifier = Modifier.fillMaxSize(),
        bottomBar ={}

    ) { innerPadding ->
        NavHost(
            navController=navController,
            startDestination = AppDestination.HomeScreen.route,
            modifier=Modifier.padding(innerPadding)
        ){
            composable(route= AppDestination.HomeScreen.route){
                RecetasListRoute(
                    onRecetaClick = {
                        recetaId->navController.navigate(AppDestination.DetailsScreen.route)
                    }
                )
            }

            composable (route= AppDestination.DetailsScreen.route){
                RecetaDetailsScreen()
            }

            composable (route= AppDestination.FavoriteScreen.route){

            }

            composable (route= AppDestination.TodayScreen.route){
                RecetaDetailsScreen()
            }
        }


    }


}