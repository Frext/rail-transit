package com.furkanusul.railmap.model

import kotlinx.serialization.Serializable

@Serializable
enum class TransportType() {
    METRO,
    TRAM,
    FUNICULAR,
    CABLE_CAR,
    SUBURBAN,
    METROBUS
}
