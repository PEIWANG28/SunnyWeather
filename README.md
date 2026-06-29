# SunnyWeather

《第一行代码（第 3 版）》第 15 章「实战项目：酷欧天气」的 Jetpack Compose 重制版。

## 功能

- 地点搜索（彩云天气地点搜索 API）
- 实时天气与空气质量展示
- 未来几天预报
- 生活指数（感冒、穿衣、紫外线、洗车）
- 地点本地持久化（DataStore）
- 下拉刷新
- 侧滑抽屉切换城市

## 技术栈

- Kotlin 2.0
- Jetpack Compose + Material3
- MVVM + ViewModel + StateFlow
- Navigation Compose
- Retrofit + Gson + OkHttp
- DataStore Preferences
- Coil

## 运行前配置

1. 前往 [彩云天气开发者控制台](https://dashboard.caiyunapp.com/) 注册并申请 API Token。
2. 打开 `app/src/main/java/com/sunnyweather/android/SunnyWeatherApplication.kt`，将 `YOUR_TOKEN_HERE` 替换为你的 Token。

```kotlin
companion object {
    const val TOKEN = "你的Token"
}
```

3. 使用 Android Studio 打开项目，同步 Gradle，然后运行 `app`。

## 构建

```bash
./gradlew :app:assembleDebug
```

## 注意事项

- 首次同步需要下载 Gradle 与依赖，请保持网络畅通。
- 彩云天气 API 对免费账号有请求次数限制。
