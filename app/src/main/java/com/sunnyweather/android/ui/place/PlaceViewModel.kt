package com.sunnyweather.android.ui.place

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sunnyweather.android.logic.Repository
import com.sunnyweather.android.logic.dao.PlaceDao
import com.sunnyweather.android.logic.model.Place
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class PlaceViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _places = MutableStateFlow<Result<List<Place>>?>(null)
    val places: StateFlow<Result<List<Place>>?> = _places.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        _searchQuery
            .debounce(300)
            .filter { it.isNotBlank() }
            .onEach { query ->
                searchPlacesInternal(query)
            }
            .launchIn(viewModelScope)
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        if (query.isBlank()) {
            _places.value = null
        }
    }

    fun searchPlaces(query: String) {
        if (query.isBlank()) {
            _places.value = null
            return
        }
        _searchQuery.value = query
        viewModelScope.launch {
            searchPlacesInternal(query)
        }
    }

    private suspend fun searchPlacesInternal(query: String) {
        _isLoading.value = true
        _places.value = Repository.searchPlaces(query)
        _isLoading.value = false
    }

    fun savePlace(context: Context, place: Place) {
        viewModelScope.launch {
            PlaceDao.savePlace(context, place)
        }
    }

    suspend fun getSavedPlace(context: Context): Place? {
        return PlaceDao.getSavedPlace(context)
    }

    fun isPlaceSaved(context: Context): StateFlow<Boolean> {
        val saved = MutableStateFlow(false)
        viewModelScope.launch {
            PlaceDao.isPlaceSaved(context).collect { saved.value = it }
        }
        return saved
    }
}
