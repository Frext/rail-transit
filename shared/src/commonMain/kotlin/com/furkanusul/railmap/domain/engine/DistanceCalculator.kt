package com.furkanusul.railmap.domain.engine

import com.furkanusul.railmap.domain.model.Station
import kotlin.math.*

data class StationWithDistance(
    val station: Station,
    val distanceMeters: Double,
    val walkingMinutes: Int
)

object DistanceCalculator {

    private const val EARTH_RADIUS_KM = 6371.0

    /**
     * Calculates Haversine distance between two coordinates in meters.
     */
    fun calculateDistanceMeters(
        lat1: Double, lon1: Double,
        lat2: Double, lon2: Double
    ): Double {
        val dLat = (lat2 - lat1).toRadians()
        val dLon = (lon2 - lon1).toRadians()

        val a = sin(dLat / 2).pow(2) +
                cos(lat1.toRadians()) * cos(lat2.toRadians()) * sin(dLon / 2).pow(2)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return EARTH_RADIUS_KM * c * 1000.0
    }

    /**
     * Finds nearest stations sorted by distance from current user coordinates.
     */
    fun findNearestStations(
        userLat: Double,
        userLon: Double,
        allStations: List<Station>,
        limit: Int = 10
    ): List<StationWithDistance> {
        return allStations.map { station ->
            val dist = calculateDistanceMeters(userLat, userLon, station.latitude, station.longitude)
            // Average walking speed ~ 4.8 km/h = 80 meters/min
            val walkingTime = ceil(dist / 80.0).toInt().coerceAtLeast(1)
            StationWithDistance(station, dist, walkingTime)
        }.sortedBy { it.distanceMeters }.take(limit)
    }

    private fun Double.toRadians(): Double = this * PI / 180.0
}
