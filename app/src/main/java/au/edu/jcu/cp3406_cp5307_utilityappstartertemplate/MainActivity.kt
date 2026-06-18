package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.data.WeatherResponse
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.WeatherUiState
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.WeatherViewModel
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.ui.theme.CP3406_CP5603UtilityAppStarterTemplateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CP3406_CP5603UtilityAppStarterTemplateTheme {
                UtilityApp()
            }
        }
    }
}

@Composable
fun UtilityApp(weatherViewModel: WeatherViewModel = viewModel(factory = WeatherViewModel.Factory)) {
    var selectedTab by remember { mutableStateOf("Weather") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Weather") },
                    label = { Text("Weather") },
                    selected = selectedTab == "Weather",
                    onClick = { selectedTab = "Weather" }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Settings") },
                    label = { Text("Settings") },
                    selected = selectedTab == "Settings",
                    onClick = { selectedTab = "Settings" }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedTab) {
                "Weather" -> WeatherScreen(
                    weatherUiState = weatherViewModel.weatherUiState,
                    retryAction = weatherViewModel::getWeather
                )
                "Settings" -> SettingsScreen(
                    city = weatherViewModel.city,
                    units = weatherViewModel.units,
                    onCityChange = weatherViewModel::updateCity,
                    onUnitsChange = weatherViewModel::updateUnits
                )
            }
        }
    }
}

@Composable
fun WeatherScreen(
    weatherUiState: WeatherUiState,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (weatherUiState) {
            is WeatherUiState.Loading -> CircularProgressIndicator()
            is WeatherUiState.Success -> WeatherResult(weatherUiState.weather)
            is WeatherUiState.Error -> ErrorScreen(retryAction)
        }
    }
}

@Composable
fun WeatherResult(weather: WeatherResponse) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = weather.cityName,
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "${weather.main.temp}°",
                style = MaterialTheme.typography.displayLarge
            )
            Text(
                text = weather.weather.firstOrNull()?.main ?: "Unknown",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Humidity: ${weather.main.humidity}%",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun ErrorScreen(retryAction: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Failed to load weather data.")
        Text("Please check your API key and connection.")
        Button(onClick = retryAction) {
            Icon(Icons.Default.Refresh, contentDescription = "Retry")
            Text("Retry")
        }
    }
}

@Composable
fun SettingsScreen(
    city: String,
    units: String,
    onCityChange: (String) -> Unit,
    onUnitsChange: (String) -> Unit
) {
    var cityInput by remember { mutableStateOf(city) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("City", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = cityInput,
                onValueChange = { cityInput = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Enter city name") }
            )
            Button(
                onClick = { onCityChange(cityInput) },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Save City")
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Units", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = units == "metric",
                    onClick = { onUnitsChange("metric") }
                )
                Text("Celsius (°C)")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = units == "imperial",
                    onClick = { onUnitsChange("imperial") }
                )
                Text("Fahrenheit (°F)")
            }
        }
    }
}
