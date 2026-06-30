package com.sunnyweather.android.logic

import android.util.Log
import com.sunnyweather.android.logic.model.Place
import com.sunnyweather.android.logic.model.Weather
import com.sunnyweather.android.logic.network.SunnyWeatherNetwork

object Repository {

    private const val TAG = "Repository"

    suspend fun searchPlaces(query: String): Result<List<Place>> {
        return try {
            val response = SunnyWeatherNetwork.searchPlaces(query)
            if (response.status == "ok") {
                val places = response.places
                Result.success(places)
            } else {
                Result.failure(RuntimeException("response status is ${response.status}"))
            }
        } catch (e: Exception) {
            Log.e(TAG, "searchPlaces failed", e)
            Result.failure(e)
        }
    }

    suspend fun refreshWeather(lng: String, lat: String): Result<Weather> {
        return try {
            val response = SunnyWeatherNetwork.getWeather(lng, lat)
            if (response.status == "ok") {
                val weather = Weather(
                    response.result.realtime,
                    response.result.daily
                )
                Result.success(weather)
            } else {
                Result.failure(RuntimeException("response status is ${response.status}"))
            }
        } catch (e: Exception) {
            Log.e(TAG, "refreshWeather failed for ($lng, $lat)", e)
            Result.failure(e)
        }
    }
}
