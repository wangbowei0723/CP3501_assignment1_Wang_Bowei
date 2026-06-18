package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data

interface WeatherRepository {
    suspend fun fetchWeather(city: String, units: String): WeatherResponse
}

class NetworkWeatherRepository(
    private val weatherApi: WeatherApi,
    private val apiKey: String
) : WeatherRepository {
    override suspend fun fetchWeather(city: String, units: String): WeatherResponse {
        return weatherApi.getWeather(city, apiKey, units)
    }
}
