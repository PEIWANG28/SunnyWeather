package com.sunnyweather.android.logic.model

data class WeatherResponse(val status: String, val result: Result) {

    data class Result(val realtime: Realtime, val daily: Daily)
}
