package com.sunnyweather.android.ui.weather

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.android.R
import com.sunnyweather.android.logic.model.AirQuality
import com.sunnyweather.android.logic.model.Aqi
import com.sunnyweather.android.logic.model.Realtime
import com.sunnyweather.android.logic.model.getSky

@Composable
fun NowWeatherSection(realtime: Realtime, placeName: String, modifier: Modifier = Modifier) {
    val sky = getSky(realtime.skycon)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(sky.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = placeName,
                color = Color.White,
                fontSize = 20.sp
            )
            Text(
                text = "${realtime.temperature.toInt()} °C",
                color = Color.White,
                fontSize = 96.sp,
                fontWeight = MaterialTheme.typography.displayLarge.fontWeight
            )
            Text(
                text = sky.info,
                color = Color.White,
                fontSize = 20.sp
            )
            Text(
                text = stringResource(R.string.aqi_label, realtime.airQuality.aqi.value.toInt()),
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 240)
@Composable
private fun NowWeatherSectionPreview() {
    NowWeatherSection(
        realtime = Realtime(
            temperature = 26.5f,
            skycon = "CLEAR_DAY",
            airQuality = AirQuality(Aqi(45f))
        ),
        placeName = "北京市"
    )
}
