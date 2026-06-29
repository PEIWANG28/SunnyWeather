package com.sunnyweather.android.ui.weather

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sunnyweather.android.R
import com.sunnyweather.android.logic.model.Daily
import com.sunnyweather.android.logic.model.Skycon
import com.sunnyweather.android.logic.model.Temperature
import com.sunnyweather.android.logic.model.getSky
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


@Composable
fun ForecastSection(daily: Daily, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.forecast),
                style = MaterialTheme.typography.titleMedium
            )
            daily.skycon.forEachIndexed { index, skycon ->
                ForecastItem(
                    skycon = skycon,
                    temperature = daily.temperature[index],
                    index = index
                )
            }
        }
    }
}

@Composable
private fun ForecastItem(skycon: Skycon, temperature: Temperature, index: Int) {
    val sky = getSky(skycon.value)
    val date = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, index) }.time
    val dateText = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(date)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = dateText,
            modifier = Modifier.weight(2f),
            style = MaterialTheme.typography.bodyMedium
        )
        Icon(
            imageVector = if (skycon.value.contains("CLEAR")) Icons.Default.WbSunny else Icons.Default.WbCloudy,
            contentDescription = null,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = sky.info,
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp),
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "${temperature.min.toInt()} ~ ${temperature.max.toInt()} °C",
            modifier = Modifier.weight(2f),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ForecastSectionPreview() {
    ForecastSection(
        daily = Daily(
            temperature = listOf(
                Temperature(max = 28f, min = 18f),
                Temperature(max = 26f, min = 17f),
                Temperature(max = 25f, min = 16f)
            ),
            skycon = listOf(
                Skycon("CLEAR_DAY"),
                Skycon("PARTLY_CLOUDY_DAY"),
                Skycon("LIGHT_RAIN")
            ),
            lifeIndex = com.sunnyweather.android.logic.model.LifeIndex(
                coldRisk = emptyList(),
                carWashing = emptyList(),
                ultraviolet = emptyList(),
                dressing = emptyList()
            )
        )
    )
}
