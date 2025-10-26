package com.example.weatherapp.ui.components

import androidx.compose.runtime.Composable
import com.example.weatherapp.R
import com.example.weatherapp.data.model.FutureModel
import com.example.weatherapp.data.model.HourlyModel

//sample hourly data
val items = listOf(
    HourlyModel("9 pm", 28, "cloudy"),
    HourlyModel("10 pm", 28, "sunny"),
    HourlyModel("11 pm", 28, "wind"),
    HourlyModel("12 pm", 28, "rainy"),
    HourlyModel("1 pm", 28, "storm"),
)

// sample daily data
val dailyItems = listOf(
    FutureModel("Sat", "storm", "Storm", 24, 12),
    FutureModel("Sun", "cloudy", "Cloudy", 25, 16),
    FutureModel("Mon", "wind", "Wind", 27, 15),
    FutureModel("Tue", "cloudy_sunny", "Cloudy Sunny", 29, 16),
    FutureModel("Wed", "sunny", "Sunny", 25, 13),
    FutureModel("Thu", "rainy", "Rainy", 24, 11),
)

@Composable
fun getDrawableResourceId(picPath: String): Int {
    return when(picPath) {
        "cloudy" -> R.drawable.cloudy
        "sunny" -> R.drawable.sunny
        "rainy" -> R.drawable.rainy
        "storm" -> R.drawable.storm
        "wind" -> R.drawable.wind
        "cloudy_sunny" -> R.drawable.cloudy_sunny
        else -> R.drawable.sunny
    }
}