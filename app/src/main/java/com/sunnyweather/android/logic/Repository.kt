package com.sunnyweather.android.logic

import android.util.Log
import com.sunnyweather.android.logic.model.Place
import com.sunnyweather.android.logic.model.Weather
import com.sunnyweather.android.logic.network.SunnyWeatherNetwork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext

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
            withContext(Dispatchers.IO) {
                val deferredRealtime = async {
                    SunnyWeatherNetwork.getRealtimeWeather(lng, lat)
                }
                val deferredDaily = async {
                    SunnyWeatherNetwork.getDailyWeather(lng, lat)
                }
                val realtimeResponse = deferredRealtime.await()
                val dailyResponse = deferredDaily.await()
                if (realtimeResponse.status == "ok" && dailyResponse.status == "ok") {
                    val weather = Weather(
                        realtimeResponse.result.realtime,
                        dailyResponse.result.daily
                    )
                    Result.success(weather)
                } else {
                    Result.failure(
                        RuntimeException(
                            "realtime response status is ${realtimeResponse.status}" +
                                " daily response status is ${dailyResponse.status}"
                        )
                    )
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "refreshWeather failed for ($lng, $lat)", e)
            Result.failure(e)
        }
    }
}
