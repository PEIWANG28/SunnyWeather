package com.sunnyweather.android.ui.weather

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sunnyweather.android.R
import com.sunnyweather.android.logic.model.LifeDescription
import com.sunnyweather.android.logic.model.LifeIndex

@Composable
fun LifeIndexSection(lifeIndex: LifeIndex, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = stringResource(R.string.life_index),
                style = MaterialTheme.typography.titleMedium
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                LifeIndexItem(
                    title = stringResource(R.string.cold_risk),
                    desc = lifeIndex.coldRisk.firstOrNull()?.desc ?: "",
                    modifier = Modifier.weight(1f)
                )
                LifeIndexItem(
                    title = stringResource(R.string.dressing),
                    desc = lifeIndex.dressing.firstOrNull()?.desc ?: "",
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                LifeIndexItem(
                    title = stringResource(R.string.ultraviolet),
                    desc = lifeIndex.ultraviolet.firstOrNull()?.desc ?: "",
                    modifier = Modifier.weight(1f)
                )
                LifeIndexItem(
                    title = stringResource(R.string.car_washing),
                    desc = lifeIndex.carWashing.firstOrNull()?.desc ?: "",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun LifeIndexItem(title: String, desc: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(8.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = desc,
            modifier = Modifier.padding(top = 4.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun LifeIndexSectionPreview() {
    LifeIndexSection(
        lifeIndex = LifeIndex(
            coldRisk = listOf(LifeDescription("低")),
            dressing = listOf(LifeDescription("舒适")),
            ultraviolet = listOf(LifeDescription("中等")),
            carWashing = listOf(LifeDescription("适宜"))
        )
    )
}
