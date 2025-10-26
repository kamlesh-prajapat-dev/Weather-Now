package com.example.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapp.R
import com.example.weatherapp.data.model.responsemodel.WeatherResponse
import com.example.weatherapp.ui.components.FutureItem
import com.example.weatherapp.ui.components.FutureModelViewHolder
import com.example.weatherapp.ui.components.WeatherDetailsItem
import com.example.weatherapp.ui.components.dailyItems
import com.example.weatherapp.ui.components.items
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.core.graphics.toColorInt
import java.text.DecimalFormat

@Composable
fun HomeScreen(
    weatherUiState: WeatherUiState,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
) {
    when (weatherUiState) {
        is WeatherUiState.Loading -> LoadingScreen(modifier = modifier.fillMaxSize().padding(contentPadding))
        is WeatherUiState.Success -> ResultScreen(
            weatherUiState.currentWeather, modifier = modifier.fillMaxWidth().padding(contentPadding)
        )
        is WeatherUiState.Error -> ErrorScreen( modifier = modifier.fillMaxSize().padding(contentPadding))
    }
}

/**
 * The home screen displaying the loading message.
 */
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.loading_img),
        contentDescription = stringResource(R.string.loading)
    )
}

/**
 * The home screen displaying error message with re-attempt button.
 */
@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_connection_error), contentDescription = ""
        )
        Text(text = stringResource(R.string.loading_failed), modifier = Modifier.padding(16.dp))
    }
}

/**
 * ResultScreen displaying number of photos retrieved.
 */
@Composable
fun ResultScreen(currentWeather: WeatherResponse, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color("#59469d".toColorInt()),
                        Color("#643d67".toColorInt()),
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(
                        text = "${currentWeather.weather?.get(0)?.main?.ifEmpty { "Mostly Cloudy" } ?: { "No Data" }}",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 48.dp),
                        textAlign = TextAlign.Center
                    )

                    AsyncImage(
                        model = "https://openweathermap.org/img/wn/${currentWeather.weather?.get(0)?.icon}@2x.png".ifEmpty { R.drawable.cloudy },
                        contentDescription = currentWeather.weather?.get(0)?.description?.ifEmpty { "Cloudy" } ?: "No Data",
                        modifier = Modifier
                            .size(150.dp)
                            .padding(top = 8.dp)
                    )

                    //Display date and time
                    Text(
                        text = "${
                            SimpleDateFormat("EEE MMMM dd | hh:mm a", Locale.getDefault()).format(
                            Date(currentWeather.dt?.times(1000) ?: (1761487567).times(1000))
                        ).ifEmpty { "Mon 17 July | 10:00 AM" }}",
                        color = Color.White,
                        fontSize = 19.sp,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )

                    //Display temperature details
                    Text(
                        text = "${DecimalFormat("#.##").format((currentWeather.main?.temp?.minus(273.15)))}°",
                        fontSize = 63.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "H:${DecimalFormat("#.##").format(currentWeather.main?.temp_max?.minus(273.15))} L:${DecimalFormat("#.##").format(currentWeather.main?.temp_min?.minus(273.15))}",
                        fontSize = 16.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 8.dp),
                        textAlign = TextAlign.Center
                    )

                    // Box containing weather details like rain, wind speed and humidity
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 16.dp)
                            .background(
                                color = colorResource(R.color.purple),
                                shape = RoundedCornerShape(25.dp)
                            )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(110.dp)
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            WeatherDetailsItem(
                                icon = R.drawable.rain, value = currentWeather.rain?.rainy, label = "Rain"
                            )
                            WeatherDetailsItem(
                                icon = R.drawable.wind, value = currentWeather.wind?.speed, label = "Wind Speed"
                            )
                            WeatherDetailsItem(
                                icon = R.drawable.humidity, value = currentWeather.main?.humidity?.toDouble(), label = "Humidity"
                            )
                        }
                    }

                    // Displaying "Today" label
                    Text(
                        text = "Today",
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp, vertical = 8.dp)
                    )
                }

                // Display future hourly forecast using a LazyRow
                item {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {

                        items(items) { item ->
                            FutureModelViewHolder(item)
                        }
                    }
                }

                //Display "Future" label and 7 day button
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,

                        ) {
                        Text(
                            text = "Future",
                            fontSize = 20.sp,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "Next 7 day>",
                            fontSize = 14.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                items(dailyItems) {
                    FutureItem(
                        item = it
                    )
                }
            }
        }
    }
}

