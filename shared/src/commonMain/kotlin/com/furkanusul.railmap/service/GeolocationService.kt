package com.furkanusul.railmap.service

data class UserLocation(
    val latitude: Double,
    val longitude: Double
)

expect object GeolocationService {
    fun getCurrentLocation(onSuccess: (UserLocation) -> Unit, onError: (String) -> Unit)
}
