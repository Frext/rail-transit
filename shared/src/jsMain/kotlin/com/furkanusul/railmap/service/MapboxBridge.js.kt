package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station
import kotlinx.browser.window

actual object MapboxBridge {
    actual fun initMap(token: String?) {
        try {
            val w = window.asDynamic()
            if (w.initMapboxMap != null) {
                w.initMapboxMap(token, "map", 11)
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

                    w.addStationMarkerToMap(station.name, station.latitude, station.longitude, linesStr, lineColor)
                }
            }
        } catch (e: Exception) {
            println("Mapbox populateStations failed: ${e.message}")
        }
    }
}
