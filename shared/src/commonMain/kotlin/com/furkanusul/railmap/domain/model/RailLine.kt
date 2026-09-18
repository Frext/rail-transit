package com.furkanusul.railmap.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RailLine(
    val code: String,              // e.g., "M2", "B1", "T6", "TF1", "METROBUS"
    val name: String,              // e.g., "Yenikapı - Hacıosman"
    val type: TransportType,
    val colorHex: String,          // e.g., "#009640"
    val stations: List<Station>,
    val hasNightService: Boolean = false,
    val is24HourEveryday: Boolean = false,
    val description: String = ""
)
