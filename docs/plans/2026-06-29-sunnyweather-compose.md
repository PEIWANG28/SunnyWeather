# SunnyWeather Compose Implementation Plan

> **For Claude:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task.

**Goal:** Rebuild the Chapter 15 SunnyWeather demo with a modern Android stack (Jetpack Compose, Material3, StateFlow, Retrofit, DataStore), retaining the original feature set: place search, realtime/daily weather display, life index, place persistence, pull-to-refresh, and a navigation drawer.

**Architecture:** Single-Activity Compose app with MVVM. `MainActivity` hosts a `NavHost`. A shared `PlaceViewModel` handles place search and saved-place state; `WeatherViewModel` handles weather refresh. Network calls go through Retrofit + coroutines; local persistence uses DataStore preferences. UI state is exposed as `StateFlow` and collected in Compose.

**Tech Stack:**
- Kotlin 1.9 / 2.0, Gradle 8.x, Android Gradle Plugin 8.x
- `compileSdk = 35`, `minSdk = 24`, `targetSdk = 35`
- Jetpack Compose BOM (2024.02+), Material3
- Navigation Compose
- ViewModel + StateFlow
- Retrofit 2.9 + Gson converter + OkHttp logging
- Kotlinx Coroutines Android
- DataStore Preferences
- Coil (optional, for weather icon placeholders if drawables are missing)

---

## Task 1: Project scaffold + dependencies

**Files:**
- Create: `settings.gradle.kts`
- Create: `build.gradle.kts` (project root)
- Create: `app/build.gradle.kts`
- Create: `gradle.properties`
- Create: `gradle/wrapper/gradle-wrapper.properties`
- Create: `app/src/main/AndroidManifest.xml`
- Create: `app/src/main/res/values/colors.xml`
- Create: `app/src/main/res/values/themes.xml`
- Create: `app/src/main/res/values/strings.xml`
- Create: `app/proguard-rules.pro`

**Step 1: Create root project files**

Use Kotlin DSL. Gradle wrapper 8.6. AGP 8.2.2. Add `org.jetbrains.kotlin.android` plugin.

**Step 2: Configure app module**

Apply plugins: `com.android.application`, `org.jetbrains.kotlin.android`.
Enable Compose, set SDK versions, add dependencies:
```kotlin
implementation(platform("androidx.compose:compose-bom:2024.02.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-graphics")
implementation("androidx.compose.ui:ui-tooling-preview")
implementation("androidx.compose.material3:material3")
implementation("androidx.activity:activity-compose:1.8.2")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")
implementation("androidx.navigation:navigation-compose:2.7.7")
implementation("androidx.datastore:datastore-preferences:1.0.0")
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-gson:2.9.0")
implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
implementation("io.coil-kt:coil-compose:2.5.0")
```

**Step 3: Configure manifest**

Add `INTERNET` permission. Theme extends `Theme.Material3.DayNight.NoActionBar`.

**Step 4: Verify sync**

Run `./gradlew app:dependencies --configuration implementation | head` (or Android Studio sync).
Expected: resolves without errors.

---

## Task 2: Application class + theme

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/SunnyWeatherApplication.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/theme/Color.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/theme/Theme.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/theme/Type.kt`

**Step 1: Application class**

```kotlin
class SunnyWeatherApplication : Application() {
    companion object {
        const val TOKEN = "YOUR_TOKEN_HERE"
    }
}
```
Register in manifest.

**Step 2: Material3 theme**

Generate a simple light/dark Material3 theme with a blue primary color matching the weather app.

---

## Task 3: Network layer

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/logic/model/PlaceResponse.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/model/RealtimeResponse.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/model/DailyResponse.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/model/Weather.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/model/Sky.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/network/PlaceService.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/network/WeatherService.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/network/ServiceCreator.kt`
- Create: `app/src/main/java/com/sunnyweather/android/logic/network/SunnyWeatherNetwork.kt`

**Step 1: Define data models**

Map JSON fields from Caiyun API using `@SerializedName`. `PlaceResponse`, `RealtimeResponse`, `DailyResponse`, and a combined `Weather` data class.

**Step 2: Retrofit services**

`PlaceService`:
```kotlin
@GET("v2/place?token=${SunnyWeatherApplication.TOKEN}&lang=zh_CN")
suspend fun searchPlaces(@Query("query") query: String): PlaceResponse
```

`WeatherService`:
```kotlin
@GET("v2.5/${SunnyWeatherApplication.TOKEN}/{lng},{lat}/realtime.json")
suspend fun getRealtimeWeather(...): RealtimeResponse

@GET("v2.5/${SunnyWeatherApplication.TOKEN}/{lng},{lat}/daily.json")
suspend fun getDailyWeather(...): DailyResponse
```

**Step 3: Network wrapper**

`ServiceCreator` builds Retrofit with Gson and logging interceptor. `SunnyWeatherNetwork` exposes `searchPlaces`, `getRealtimeWeather`, `getDailyWeather` as suspend functions.

**Step 4: Repository**

Create `app/src/main/java/com/sunnyweather/android/logic/Repository.kt`:
```kotlin
object Repository {
    suspend fun searchPlaces(query: String): Result<List<Place>>
    suspend fun refreshWeather(lng: String, lat: String): Result<Weather>
}
```
Handle status checks and wrap in `Result`.

---

## Task 4: Local persistence with DataStore

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/logic/dao/PlaceDao.kt`

**Step 1: DataStore implementation**

Use `preferencesDataStore(name = "sunny_weather")` extension on `Context`.
Expose:
```kotlin
suspend fun savePlace(place: Place)
suspend fun getSavedPlace(): Place?
fun isPlaceSaved(): Flow<Boolean>
```

Serialize/deserialize `Place` with Gson.

---

## Task 5: ViewModels

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/ui/place/PlaceViewModel.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/weather/WeatherViewModel.kt`

**Step 1: PlaceViewModel**

Expose `searchQuery` (StateFlow), `places` (StateFlow<Result<List<Place>>?>), and a `searchPlaces(query: String)` function using `viewModelScope.launch`.
Expose `savePlace`, `getSavedPlace`, `isPlaceSaved` delegating to `Repository`.

**Step 2: WeatherViewModel**

Hold `locationLng`, `locationLat`, `placeName` mutable strings.
Expose `weatherUiState` (StateFlow<Result<Weather>?>).
`refreshWeather()` triggers network request.

---

## Task 6: Place search UI

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/ui/place/PlaceSearchScreen.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/place/PlaceListItem.kt`

**Step 1: PlaceSearchScreen**

Top `TextField` for search query. Debounce 300ms. Show `CircularProgressIndicator` while loading. List of places using `LazyColumn`. Empty state with background image placeholder.

**Step 2: PlaceListItem**

Material Card with place name and address.

**Step 3: Navigation**
On tap: save place and navigate to `weather/{lng}/{lat}/{placeName}`.
On startup: if a saved place exists, auto-navigate to weather screen.

---

## Task 7: Weather display UI

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/ui/weather/WeatherScreen.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/weather/NowWeatherSection.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/weather/ForecastSection.kt`
- Create: `app/src/main/java/com/sunnyweather/android/ui/weather/LifeIndexSection.kt`

**Step 1: WeatherScreen**

Scaffold with top bar (place name + nav drawer button). Body wrapped in `PullToRefreshBox` (Material3 1.3+) or `SwipeRefresh` from Accompanist. Content is scrollable.

**Step 2: Sections**

- `NowWeatherSection`: big temperature, sky description, AQI, colored background based on skycon.
- `ForecastSection`: card with daily forecast rows (date, icon, sky text, min/max temp).
- `LifeIndexSection`: 2x2 grid for cold risk, dressing, ultraviolet, car washing.

Use `Sky.kt` mapping from skycon code to label/icon/background color.

---

## Task 8: Navigation + drawer

**Files:**
- Create: `app/src/main/java/com/sunnyweather/android/ui/navigation/SunnyWeatherNavHost.kt`
- Create: `app/src/main/java/com/sunnyweather/android/MainActivity.kt`

**Step 1: Routes**

```kotlin
sealed class Screen(val route: String) {
    object PlaceSearch : Screen("place_search")
    object Weather : Screen("weather/{lng}/{lat}/{placeName}")
}
```

**Step 2: MainActivity**

Set content to `SunnyWeatherTheme { SunnyWeatherNavHost() }`.

**Step 3: Drawer integration**

In `WeatherScreen`, use `ModalNavigationDrawer` with `PlaceSearchScreen` as drawer content so users can switch cities without leaving the weather screen.

---

## Task 9: App icon + polish

**Files:**
- Create: `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- Create: `app/src/main/res/drawable/ic_launcher_foreground.xml`
- Modify: `app/src/main/res/values/colors.xml`

**Step 1: Adaptive icon**

Create a simple vector-based adaptive icon (sun/cloud) with a blue background.

**Step 2: Final manifest check**

Ensure icon, theme, application class, and internet permission are registered.

---

## Task 10: Build verification + README

**Files:**
- Create: `README.md`

**Step 1: Build**

Run `./gradlew :app:assembleDebug`.
Expected: BUILD SUCCESSFUL.

**Step 2: README**

Document how to obtain a Caiyun token, where to paste it, and how to run the app.

---

## Modernization notes

| Original (book) | Modern replacement |
|-----------------|--------------------|
| XML layouts + Fragment | Jetpack Compose |
| LiveData + Transformations.switchMap | StateFlow + collectAsStateWithLifecycle |
| SharedPreferences | DataStore Preferences |
| `lifecycle-extensions` | `lifecycle-viewmodel-compose` / `lifecycle-runtime-compose` |
| `SwipeRefreshLayout` | Material3 `PullToRefreshBox` or Accompanist SwipeRefresh |
| `DrawerLayout` | Material3 `ModalNavigationDrawer` |
| Static weather drawables | Compose `Icon` + vector/color mapping |
