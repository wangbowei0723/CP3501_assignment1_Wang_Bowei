package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.di

import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.NetworkWeatherRepository
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.WeatherApi
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.WeatherRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val weatherRepository: WeatherRepository
}

class DefaultAppContainer : AppContainer {
    private val baseUrl = "https://api.openweathermap.org/data/2.5/"
    
    // Suggesting the user to provide their API key here or via local.properties
    // For this example, I'll use a placeholder.
    private val apiKey = "4d2d4e8c9281fa7b8b9545093c65a4f2"

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(baseUrl)
        .build()

    private val retrofitService: WeatherApi by lazy {
        retrofit.create(WeatherApi::class.java)
    }

    override val weatherRepository: WeatherRepository by lazy {
        NetworkWeatherRepository(retrofitService, apiKey)
    }
}
