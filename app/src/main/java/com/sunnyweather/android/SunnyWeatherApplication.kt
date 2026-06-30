package com.sunnyweather.android

import android.app.Application

class SunnyWeatherApplication : Application() {

    companion object {
        // TODO: 前往 https://dashboard.caiyunapp.com/ 注册并替换为你的 Token。
        // 注意：只需要填 Token 字符串，不要填完整 URL。
        // 例如 https://api.caiyunapp.com/v2.6/XXXX/... 中的 XXXX 部分。
        const val TOKEN = "YOUR_TOKEN_HERE"
    }

    override fun onCreate() {
        super.onCreate()
    }
}
