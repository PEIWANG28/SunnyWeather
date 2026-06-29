package com.sunnyweather.android

import android.app.Application

class SunnyWeatherApplication : Application() {

    companion object {
        // TODO: 前往 https://dashboard.caiyunapp.com/ 注册并替换为你的 Token
        const val TOKEN = "YOUR_TOKEN_HERE"
    }

    override fun onCreate() {
        super.onCreate()
    }
}
