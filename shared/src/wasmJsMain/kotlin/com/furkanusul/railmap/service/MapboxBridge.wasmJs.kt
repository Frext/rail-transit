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

            var lineColor = "#000000";
            if (!station.isTransferHub){
                when (station.lines[0]) {
                    "M1" -> lineColor = "#E63946"
                    "M2" -> lineColor = "#457B9D"
                    "M3" -> lineColor = "#2A9D8F"
                    "M4" -> lineColor = "#F4A261"
                    "M5" -> lineColor = "#8338EC"
                    "M6" -> lineColor = "#3A86FF"
                    "M7" -> lineColor = "#FF006E"
                    "M8" -> lineColor = "#FB5607"
                    "M9" -> lineColor = "#06D6A0"
                    "M11" -> lineColor = "#118AB2"
                    "T1" -> lineColor = "#073B4C"
                    "T2" -> lineColor = "#EF476F"
                    "T3" -> lineColor = "#FFD166"
                    "T4" -> lineColor = "#588157"
                    "T5" -> lineColor = "#3D5A80"
                    "T6" -> lineColor = "#9B5DE5"
                    "F1" -> lineColor = "#F15BB5"
                    "F2" -> lineColor = "#00BBF9"
                    "F3" -> lineColor = "#00F5D4"
                    "F4" -> lineColor = "#DDA15E"
                    "TF1" -> lineColor = "#BC6C25"
                    "TF2" -> lineColor = "#606C38"
                    "B1" -> lineColor = "#283618"
                    "B2" -> lineColor = "#7209B7"
                    "METROBUS" -> lineColor = "#C1121F"
                }
            }

            jsAddStationMarker(station.name, station.latitude, station.longitude, linesStr, lineColor)
        }
    }
}
