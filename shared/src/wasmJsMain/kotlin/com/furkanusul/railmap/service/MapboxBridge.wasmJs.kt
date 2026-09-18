package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station
import kotlin.js.ExperimentalWasmJsInterop

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsInitMap(token: String?): Unit =
    js("{ if (window.initMapboxMap) { window.initMapboxMap(token || null, 'map', 41.0082, 28.9784, 11.5); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsCenterOn(lat: Double, lon: Double, zoom: Double): Unit =
    js("{ if (window.centerMapOn) { window.centerMapOn(lat, lon, zoom); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsAddStationMarker(name: String, lat: Double, lon: Double, lines: String, colorHex: String): Unit =
    js("{ if (window.addStationMarkerToMap) { window.addStationMarkerToMap(name, lat, lon, lines, colorHex); } }")

actual object MapboxBridge {
    actual fun initMap(token: String?) {
        jsInitMap(token)
    }

    actual fun centerOn(latitude: Double, longitude: Double, zoom: Double) {
        jsCenterOn(latitude, longitude, zoom)
    }

    actual fun populateStations(stations: List<Station>) {
        stations.forEach { station ->
            val linesStr = station.lines.joinToString(", ")
            jsAddStationMarker(station.name, station.latitude, station.longitude, linesStr, "#009640")
        }
    }
}
