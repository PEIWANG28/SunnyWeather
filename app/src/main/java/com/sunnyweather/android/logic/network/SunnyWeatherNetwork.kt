package com.sunnyweather.android.logic.network

object SunnyWeatherNetwork {

    private val placeService = ServiceCreator.create<PlaceService>()

    private val weatherService = ServiceCreator.create<WeatherService>()

    suspend fun searchPlaces(query: String) = placeService.searchPlaces(query)

    suspend fun getWeather(lng: String, lat: String) =
        weatherService.getWeather(lng, lat)
}
