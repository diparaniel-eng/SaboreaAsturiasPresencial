package com.example.saboreaasturiaspresencial.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Hls
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Today
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.saboreaasturiaspresencial.R

data class BottomNavItem(
    val destination: AppDestination,
     @StringRes val labelRes:Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)


val bottomNavItems = listOf(
    BottomNavItem(
        destination = AppDestination.HomeScreen,
        labelRes = R.string.bottom_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    BottomNavItem(
        destination = AppDestination.FavoriteScreen,
        labelRes = R.string.bottom_favorites,
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    ),
    BottomNavItem(
        destination = AppDestination.TodayScreen,
        labelRes = R.string.bottom_today,
        selectedIcon = Icons.Filled.Today,
        unselectedIcon = Icons.Outlined.Today
    )

)


val bottomBarDestination = setOf(
    AppDestination.HomeScreen.route,
    AppDestination.FavoriteScreen.route,
    AppDestination.TodayScreen.route
)