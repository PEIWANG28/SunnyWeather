package com.sunnyweather.android.logic.model

import com.google.gson.annotations.SerializedName

data class RealtimeResponse(val status: String, val result: Result) {

    data class Result(val realtime: Realtime)
}

data class Realtime(
    val temperature: Float,
    @SerializedName("skycon") val skycon: String,
    @SerializedName("air_quality") val airQuality: AirQuality
)

data class AirQuality(val aqi: Aqi)

data class Aqi(@SerializedName("chn") val value: Float)
