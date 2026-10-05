package com.furkanusul.railmap.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class TransportType(
    val displayName: String,
    val iconName: String
) {
    METRO("Metro", "subway"),
    TRAM("Tramvay", "tram"),
    FUNICULAR("Füniküler", "directions_railway"),
    CABLE_CAR("Teleferik", "cable"),
    SUBURBAN("Bölgesel Tren", "train"),
    METROBUS("Metrobüs", "directions_bus")
}
