# Chill-Cast (Android Weather App)

Chill-Cast is a simple Android weather app built with Kotlin. It fetches current weather data from OpenWeatherMap and displays temperature, humidity, wind speed, and condition visuals for a selected city.

## Features

- Search weather by city name
- View current temperature in °C
- See humidity and wind speed
- Weather condition icon mapping based on API response
- Basic loading and error states

## Tech Stack

- Kotlin
- Android SDK (minSdk 26, targetSdk 35)
- AndroidX + Material Components
- OpenWeatherMap Current Weather API

## Project Structure

```text
Chill-Cast/
├── app/
│   ├── src/main/java/com/example/weatherforcast/MainActivity.kt
│   ├── src/main/res/layout/activity_main.xml
│   └── src/main/AndroidManifest.xml
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/Piyush3558/Chill-Cast.git
   cd Chill-Cast
   ```

2. Open the project in Android Studio.

3. Configure your OpenWeatherMap API key in:

   `app/src/main/java/com/example/weatherforcast/MainActivity.kt`

   Update the `api` value in `MainActivity`.

4. Run the app on an emulator or Android device.

## Permissions

The app uses:

- `INTERNET`
- `ACCESS_WIFI_STATE`

## Notes

- The app starts with `Jaipur` as the default city.
- If an API/network error occurs, a “Something Went Wrong” message is shown.

## Contributing

Contributions are welcome. Fork the repository, create a feature branch, and open a pull request.
