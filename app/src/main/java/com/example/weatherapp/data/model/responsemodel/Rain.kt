package com.example.weatherapp.data.model.responsemodel

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Rain(
    @SerialName(value = "1h")
    val rainy: Double? = null
)

