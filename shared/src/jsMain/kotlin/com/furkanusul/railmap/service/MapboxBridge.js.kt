package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station
import kotlinx.browser.window

actual object MapboxBridge {
    actual fun initMap(token: String?) {
        try {
            val w = window.asDynamic()
            if (w.initMapboxMap != null) {
                w.initMapboxMap(token, "map", 41.0082, 28.9784, 11.5)
            }
        } catch (e: Exception) {
            println("Mapbox init failed: ${e.message}")
        }
    }

    actual fun centerOn(latitude: Double, longitude: Double, zoom: Double) {
        try {
            val w = window.asDynamic()
            if (w.centerMapOn != null) {
                w.centerMapOn(latitude, longitude, zoom)
            }
        } catch (e: Exception) {
            println("Mapbox center failed: ${e.message}")
        }
    }

    actual fun populateStations(stations: List<Station>) {
        try {
            val w = window.asDynamic()
            if (w.addStationMarkerToMap != null) {
                stations.forEach { station ->
                    val linesStr = station.lines.joinToString(", ")
                    w.addStationMarkerToMap(station.name, station.latitude, station.longitude, linesStr, "#009640")
                }
            }
        } catch (e: Exception) {
            println("Mapbox populateStations failed: ${e.message}")
        }
    }
}
