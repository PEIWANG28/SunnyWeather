package com.sunnyweather.android.logic.model

import androidx.compose.ui.graphics.Brush
import com.sunnyweather.android.ui.theme.ClearDayEnd
import com.sunnyweather.android.ui.theme.ClearDayStart
import com.sunnyweather.android.ui.theme.CloudyEnd
import com.sunnyweather.android.ui.theme.CloudyStart
import com.sunnyweather.android.ui.theme.FogEnd
import com.sunnyweather.android.ui.theme.FogStart
import com.sunnyweather.android.ui.theme.RainEnd
import com.sunnyweather.android.ui.theme.RainStart
import com.sunnyweather.android.ui.theme.SnowEnd
import com.sunnyweather.android.ui.theme.SnowStart
import com.sunnyweather.android.ui.theme.WindEnd
import com.sunnyweather.android.ui.theme.WindStart

class Sky(val info: String, val background: Brush)

fun getSky(skycon: String): Sky {
    return when (skycon) {
        "CLEAR_DAY" -> Sky("晴", Brush.verticalGradient(listOf(ClearDayStart, ClearDayEnd)))
        "CLEAR_NIGHT" -> Sky("晴", Brush.verticalGradient(listOf(ClearDayStart, ClearDayEnd)))
        "PARTLY_CLOUDY_DAY" -> Sky("多云", Brush.verticalGradient(listOf(CloudyStart, CloudyEnd)))
        "PARTLY_CLOUDY_NIGHT" -> Sky("多云", Brush.verticalGradient(listOf(CloudyStart, CloudyEnd)))
        "CLOUDY" -> Sky("阴", Brush.verticalGradient(listOf(CloudyStart, CloudyEnd)))
        "WIND" -> Sky("大风", Brush.verticalGradient(listOf(WindStart, WindEnd)))
        "LIGHT_RAIN" -> Sky("小雨", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "MODERATE_RAIN" -> Sky("中雨", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "HEAVY_RAIN" -> Sky("大雨", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "STORM_RAIN" -> Sky("暴雨", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "THUNDER_SHOWER" -> Sky("雷阵雨", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "SLEET" -> Sky("雨夹雪", Brush.verticalGradient(listOf(SnowStart, SnowEnd)))
        "LIGHT_SNOW" -> Sky("小雪", Brush.verticalGradient(listOf(SnowStart, SnowEnd)))
        "MODERATE_SNOW" -> Sky("中雪", Brush.verticalGradient(listOf(SnowStart, SnowEnd)))
        "HEAVY_SNOW" -> Sky("大雪", Brush.verticalGradient(listOf(SnowStart, SnowEnd)))
        "STORM_SNOW" -> Sky("暴雪", Brush.verticalGradient(listOf(SnowStart, SnowEnd)))
        "HAIL" -> Sky("冰雹", Brush.verticalGradient(listOf(RainStart, RainEnd)))
        "LIGHT_HAZE" -> Sky("轻度雾霾", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        "MODERATE_HAZE" -> Sky("中度雾霾", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        "HEAVY_HAZE" -> Sky("重度雾霾", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        "FOG" -> Sky("雾", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        "DUST" -> Sky("浮尘", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        "SAND" -> Sky("沙尘", Brush.verticalGradient(listOf(FogStart, FogEnd)))
        else -> Sky("晴", Brush.verticalGradient(listOf(ClearDayStart, ClearDayEnd)))
    }
}
