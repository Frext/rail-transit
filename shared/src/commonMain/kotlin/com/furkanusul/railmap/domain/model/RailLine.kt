package com.furkanusul.railmap.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RailLine(
    val code: String,
    val name: String,
    val type: TransportType,
    val colorHex: String,
    val stations: List<Station>,
    val hasNightService: Boolean = false,
    val is24HourEveryday: Boolean = false,
    val description: String = ""
)
