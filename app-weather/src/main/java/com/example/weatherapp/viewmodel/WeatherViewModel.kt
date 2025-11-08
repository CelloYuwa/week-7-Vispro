package com.example.weatherapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.weatherapp.model.WeatherResponse
import com.example.weatherapp.repository.WeatherRepository
import java.text.SimpleDateFormat
import java.util.*

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _weatherData = MutableLiveData<WeatherResponse?>()
    val weatherData: LiveData<WeatherResponse?> = _weatherData

    fun fetchWeather(city: String, apiKey: String) {
        repository.getWeather(city, apiKey).observeForever { data ->
            _weatherData.value = data
        }
    }

    fun getWeather(): LiveData<WeatherResponse?> = weatherData

    fun formatUnixTime(unix: Long): String {
        val date = Date(unix * 1000)
        val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
        return sdf.format(date)
    }

    fun formatDate(unix: Long): String {
        val date = Date(unix * 1000)
        val sdf = SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault())
        return sdf.format(date)
    }
}
