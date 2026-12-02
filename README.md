<div align="center">

# 🌤️ Chill-Cast

### Current weather for Android

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/Piyush3558/Chill-Cast?style=social)](https://github.com/Piyush3558/Chill-Cast/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/Piyush3558/Chill-Cast?style=social)](https://github.com/Piyush3558/Chill-Cast/network/members)
[![Made with Love](https://img.shields.io/badge/Made%20with-%E2%9D%A4-red)](https://github.com/Piyush3558)

<br/>

> 🌍 *Real-time weather, anywhere in the world — beautifully simple.*

<br/>

</div>

---

## 📖 Overview

**Chill-Cast** is a Kotlin Android app for checking current weather by city. It calls the OpenWeatherMap Current Weather API and shows the results in a native Android screen.

## ✨ Features

- Search for current weather by city name.
- See temperature in Celsius, humidity, wind speed, and weather conditions.
- Use the app on an Android device or emulator running Android 8.0 (API 26) or later.

## 🛠️ Tech Stack

| Layer | Technology |
| --- | --- |
| App | Kotlin and Android Views |
| Build | Android Gradle Plugin and the Gradle wrapper |
| Weather data | OpenWeatherMap Current Weather API |

## 🚀 Getting Started

1. Clone the repository and open the project folder in Android Studio.

   ```bash
   git clone https://github.com/Piyush3558/Chill-Cast.git
   cd Chill-Cast
   ```

2. Install Android SDK Platform 35 in SDK Manager if Android Studio prompts for it, then sync Gradle.
3. For live weather requests in your local build, set the `api` value in [`MainActivity.kt`](app/src/main/java/com/example/weatherforcast/MainActivity.kt) to your own [OpenWeatherMap API key](https://openweathermap.org/api). Keep that local edit out of commits.
4. Select the `app` run configuration and run it on an emulator or device with internet access.

To build a debug APK from the project root, run `./gradlew :app:assembleDebug` on Linux or macOS, or `gradlew.bat :app:assembleDebug` on Windows. The APK is written to `app/build/outputs/apk/debug/`.

## 📂 Folder Structure

```text
Chill-Cast/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/weatherforcast/MainActivity.kt
│       └── res/
├── gradle/
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! 💪

1. 🍴 **Fork** the repository
2. 🌿 **Create** a new branch (`git checkout -b feature/amazing-feature`)
3. 💾 **Commit** your changes (`git commit -m 'Add amazing feature'`)
4. 🚀 **Push** to the branch (`git push origin feature/amazing-feature`)
5. 🔃 **Open** a Pull Request

---

## 🔮 Future Enhancements

- [ ] 📅 Weekly & hourly forecast
- [ ] 📍 Auto-detect user location (Geolocation API)
- [ ] 🌗 Dark / Light mode toggle
- [ ] 🌡️ °C / °F unit toggle
- [ ] 🕐 Recent search history (Local Storage)
- [ ] ⚛️ Migrate to React / Vue

---

## 📝 License

This project is licensed under the **MIT License** — see the [LICENSE](LICENSE) file for details.

---

<div align="center">

### 🌤️ Stay weather-ready with Chill-Cast!

Made with ❤️ by [Piyush](https://github.com/Piyush3558)

⭐ **If you found this helpful, please star the repo!** ⭐

</div>
