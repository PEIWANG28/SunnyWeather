package com.sunnyweather.android.logic.model

import com.google.gson.annotations.SerializedName

data class Daily(
    val temperature: List<Temperature>,
    val skycon: List<Skycon>,
    @SerializedName("life_index") val lifeIndex: LifeIndex
)

data class Temperature(val max: Float, val min: Float)

data class Skycon(val value: String)

data class LifeIndex(
    @SerializedName("coldRisk") val coldRisk: List<LifeDescription>,
    @SerializedName("carWashing") val carWashing: List<LifeDescription>,
    @SerializedName("ultraviolet") val ultraviolet: List<LifeDescription>,
    @SerializedName("dressing") val dressing: List<LifeDescription>
)

data class LifeDescription(val desc: String)
