package com.sunnyweather.android.logic.dao

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.sunnyweather.android.logic.model.Place
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.placeDataStore: DataStore<Preferences> by preferencesDataStore(name = "sunny_weather")

object PlaceDao {

    private val gson = Gson()

    private val PLACE_KEY = stringPreferencesKey("place")

    suspend fun savePlace(context: Context, place: Place) {
        context.placeDataStore.edit { preferences ->
            preferences[PLACE_KEY] = gson.toJson(place)
        }
    }

    suspend fun getSavedPlace(context: Context): Place? {
        val json = context.placeDataStore.data.first()[PLACE_KEY]
        return if (json != null) {
            gson.fromJson(json, Place::class.java)
        } else {
            null
        }
    }

    fun isPlaceSaved(context: Context): Flow<Boolean> {
        return context.placeDataStore.data.map { preferences ->
            preferences[PLACE_KEY] != null
        }
    }

    suspend fun clearPlace(context: Context) {
        context.placeDataStore.edit { preferences ->
            preferences.remove(PLACE_KEY)
        }
    }
}
