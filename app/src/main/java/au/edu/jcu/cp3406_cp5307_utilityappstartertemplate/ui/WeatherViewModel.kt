package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.WeatherApplication
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.WeatherRepository
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.WeatherResponse
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface WeatherUiState {
    data class Success(val weather: WeatherResponse) : WeatherUiState
    data class Error(val message: String = "Failed to load weather data.") : WeatherUiState
    object Loading : WeatherUiState
}

class WeatherViewModel(private val weatherRepository: WeatherRepository) : ViewModel() {
    var weatherUiState: WeatherUiState by mutableStateOf(WeatherUiState.Loading)
        private set

    var city by mutableStateOf("Townsville")
        private set

    var units by mutableStateOf("metric") // metric for Celsius, imperial for Fahrenheit
        private set

    init {
        getWeather()
    }

    fun updateCity(newCity: String) {
        city = newCity
        getWeather()
    }

    fun updateUnits(newUnits: String) {
        units = newUnits
        getWeather()
    }

    fun getWeather() {
        viewModelScope.launch {
            weatherUiState = WeatherUiState.Loading
            weatherUiState = try {
                WeatherUiState.Success(weatherRepository.fetchWeather(city, units))
            } catch (e: IOException) {
                Log.e("WeatherViewModel", "Network error", e)
                WeatherUiState.Error("Network error. Check your connection.")
            } catch (e: HttpException) {
                val message = when(e.code()) {
                    401 -> "Invalid API Key"
                    404 -> "City not found"
                    else -> "Server error: ${e.code()}"
                }
                Log.e("WeatherViewModel", "HTTP error: ${e.code()}", e)
                WeatherUiState.Error(message)
            } catch (e: Exception) {
                Log.e("WeatherViewModel", "Unknown error", e)
                WeatherUiState.Error("An unknown error occurred.")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as WeatherApplication)
                val weatherRepository = application.container.weatherRepository
                WeatherViewModel(weatherRepository = weatherRepository)
            }
        }
    }
}
