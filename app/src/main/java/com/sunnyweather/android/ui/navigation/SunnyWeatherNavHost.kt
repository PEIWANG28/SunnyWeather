package com.sunnyweather.android.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.sunnyweather.android.logic.model.Place
import com.sunnyweather.android.logic.model.Location
import com.sunnyweather.android.ui.place.PlaceSearchScreen
import com.sunnyweather.android.ui.weather.WeatherScreen

sealed class Screen(val route: String) {
    data object PlaceSearch : Screen("place_search")
    data object Weather : Screen("weather/{lng}/{lat}/{placeName}")
}

@Composable
fun SunnyWeatherNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.PlaceSearch.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.PlaceSearch.route) {
            PlaceSearchScreen(
                onPlaceClick = { place ->
                    navController.navigate(
                        "weather/${place.location.lng}/${place.location.lat}/${Uri.encode(place.name)}"
                    ) {
                        popUpTo(Screen.PlaceSearch.route) { inclusive = false }
                    }
                }
            )
        }
        composable(
            route = Screen.Weather.route,
            arguments = listOf(
                navArgument("lng") { type = NavType.StringType },
                navArgument("lat") { type = NavType.StringType },
                navArgument("placeName") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val lng = backStackEntry.arguments?.getString("lng") ?: ""
            val lat = backStackEntry.arguments?.getString("lat") ?: ""
            val placeName = backStackEntry.arguments?.getString("placeName") ?: ""
            val place = Place(placeName, Location(lng, lat), placeName)
            WeatherScreen(place = place)
        }
    }
}
