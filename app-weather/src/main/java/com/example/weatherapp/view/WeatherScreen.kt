package com.example.weatherapp.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import com.example.weatherapp.viewmodel.WeatherViewModel
import com.example.weatherapp.R
import java.text.SimpleDateFormat
import androidx.compose.ui.unit.sp
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults

import java.util.*

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    var city by remember { mutableStateOf("") }
    var queryCity by remember { mutableStateOf("Jakarta") }
    val apiKey = "b922bac76f7b34c175c3f1a84225dda1"

    val weather by viewModel.getWeather().observeAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // Background image
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Main UI content layered on top of background
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(0.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🌦️ Weather App", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
            Spacer(modifier = Modifier.height(12.dp))

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(55.dp)
                    .background(
                        color = Color.White.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(0.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextField(
                    value = city,
                    onValueChange = { city = it },
                    placeholder = { Text("Enter city", color = Color.White.copy(0.8f)) },
                    textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        cursorColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(0.85f)
                        .heightIn(min = 70.dp)
                )



                Button(
                    onClick = {
                        if (city.isNotEmpty()) {
                            queryCity = city
                            viewModel.fetchWeather(queryCity, apiKey)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(0.25f)
                        .fillMaxHeight()
                        .padding(start = 8.dp)
                ) {
                    Text("Go")
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
            weather?.let { data ->
                val date = formatDate(data.dt)
                val updateTime = formatTime(data.dt)
                val sunrise = formatTime(data.sys.sunrise)
                val sunset = formatTime(data.sys.sunset)
                val description = data.weather.firstOrNull()?.description ?: "--"
                val condition = data.weather.firstOrNull()?.main ?: "--"

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text("📍 ${data.name}", style = MaterialTheme.typography.headlineSmall)
                        Text(date)
                        Text("Updated at: $updateTime")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("🌤️ $condition ($description)")
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("🌡️ Temp: ${data.main.temp}°C (Feels like ${data.main.feels_like}°C)")
                        Text("💧 Humidity: ${data.main.humidity}%")
                        Text("🌬️ Wind: ${data.wind.speed} m/s")
                        Text("☁️ Clouds: ${data.clouds.all}%")
                        Text("⛅ Pressure: ${data.main.pressure} hPa")
                        Text("🌅 Sunrise: $sunrise")
                        Text("🌇 Sunset: $sunset")
                    }
                }
            } ?: Text("Enter a city to view weather data.", color = MaterialTheme.colorScheme.onPrimary)
        }
    }
}


fun formatDate(unix: Long): String {
    val date = Date(unix * 1000)
    val sdf = SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault())
    return sdf.format(date)
}

fun formatTime(unix: Long): String {
    val date = Date(unix * 1000)
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(date)
}

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    WeatherScreen()
}
