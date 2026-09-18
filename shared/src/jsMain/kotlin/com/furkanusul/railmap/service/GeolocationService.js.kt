package com.furkanusul.railmap.service

import kotlinx.browser.window

actual object GeolocationService {
    actual fun getCurrentLocation(onSuccess: (UserLocation) -> Unit, onError: (String) -> Unit) {
        try {
            val navigator = window.navigator
            val geolocation = navigator.asDynamic().geolocation
            if (geolocation != null) {
                geolocation.getCurrentPosition(
                    { pos: dynamic ->
                        val lat = pos.coords.latitude as Double
                        val lon = pos.coords.longitude as Double
                        onSuccess(UserLocation(lat, lon))
                    },
                    { err: dynamic ->
                        onError(err.message?.toString() ?: "Konum alınamadı")
                    }
                )
            } else {
                onError("Tarayıcı konum servisini desteklemiyor")
            }
        } catch (e: Exception) {
            onError("Konum hatası: ${e.message}")
        }
    }
}
