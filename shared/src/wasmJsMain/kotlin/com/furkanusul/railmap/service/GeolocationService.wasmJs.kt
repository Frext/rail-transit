package com.furkanusul.railmap.service

actual object GeolocationService {
    actual fun getCurrentLocation(onSuccess: (UserLocation) -> Unit, onError: (String) -> Unit) {
        // Return default Istanbul center (Taksim square) for Wasm build
        onSuccess(UserLocation(41.0369, 28.9858))
    }
}
