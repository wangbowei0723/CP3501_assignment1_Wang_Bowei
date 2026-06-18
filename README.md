# Daily Weather Utility App

This is a Daily Weather Utility App built for **CP3406 / CP5307**.  
It provides real-time weather information using the OpenWeatherMap API and follows modern Android development practices.

---

## 🌟 Core Features
- **Weather Display**: View current temperature, weather conditions (e.g., Clear, Rain), and humidity for your chosen city.
- **Settings Management**: 
    - Change the target city to get weather reports for different locations.
    - Switch between Celsius (°C) and Fahrenheit (°F) units.
- **Real-time Updates**: Manual refresh or update upon settings change to keep the information current.

---

## 🛠️ Architecture & Technologies
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material Design 3
- **Design Pattern**: MVVM (Model-View-ViewModel)
- **Data Layer**: Repository pattern for data abstraction
- **Dependency Injection**: Manual DI via `AppContainer` (for clean architecture and testability)
- **Networking**: Retrofit with Gson for API communication
- **Asynchronous Task**: Kotlin Coroutines for non-blocking network calls

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug (or newer)
- OpenWeatherMap API Key

### Setup
1. Clone the repository.
2. Open the project in Android Studio.
3. **API Key Setup**:
    - Open `app/src/main/java/au/edu/jcu/cp3406_cp5307_utilityappstartertemplate/di/DefaultAppContainer.kt`.
    - Replace `"YOUR_API_KEY"` with your actual OpenWeatherMap API key.
4. Build and Run on an emulator or physical device.

---

## 📂 Project Structure
- `data/`: Contains the Weather API definition, Data Models, and Repository implementation.
- `ui/`: Contains the ViewModel and the Compose screens.
- `di/`: Manual Dependency Injection container.
- `WeatherApplication.kt`: Initializes the Dependency Injection container.

---

## 📝 License
This project is for educational use in CP3406/CP5307.
