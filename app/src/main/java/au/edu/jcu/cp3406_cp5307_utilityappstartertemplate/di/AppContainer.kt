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
    
    private val apiKey = au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.BuildConfig.WEATHER_API_KEY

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
