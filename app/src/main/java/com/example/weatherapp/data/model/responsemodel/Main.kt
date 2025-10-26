package com.example.weatherapp.data.model.responsemodel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Main(
    @SerialName("temp")
    val temp: Double? = null,
    @SerialName("feels_like")
    val feels_like: Double? = null,
    @SerialName("temp_min")
    val temp_min: Double? = null,
    @SerialName("temp_max")
    val temp_max: Double? = null,
    @SerialName("pressure")
    val pressure: Int? = null,
    @SerialName("humidity")
    val humidity: Int? = null,
    @SerialName("sea_level")
    val sea_level: Int? = null,
    @SerialName("grnd_level")
    val grnd_level: Int? = null
)


