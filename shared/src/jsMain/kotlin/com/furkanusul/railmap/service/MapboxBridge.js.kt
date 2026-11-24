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
            if (w.addStationsLayerToMap != null) {
                // Compress the entire station dataset directly into a standard GeoJSON string payload
                val featuresJson = stations.joinToString(",") { station ->
                    val primaryLine = station.lines.getOrNull(0) ?: ""
                    val transferLinesStr = station.lines.drop(1).joinToString(", ")

                    """
                    {
                      "type": "Feature",
                      "geometry": {
                        "type": "Point",
                        "coordinates": [${station.longitude}, ${station.latitude}]
                      },
                      "properties": {
                        "name": "${station.name}",
                        "primaryLine": "$primaryLine",
                        "transferLines": "$transferLinesStr",
                        "isTransferHub": ${station.isTransferHub},
                        "isUnderMaintenance": ${station.isUnderMaintenance}
                      }
                    }
                    """.trimIndent()
                }
                val geoJsonString = """{"type": "FeatureCollection", "features": [$featuresJson]}"""

                // Blast the optimized data asset directly down into your JavaScript layer
                w.addStationsLayerToMap(geoJsonString)
            }
        } catch (e: Exception) {
            println("Mapbox populateStations failed: ${e.message}")
        }
    }

    actual fun populateRailLines(geoJsonString: String) {
        try {
            val w = window.asDynamic()
            if (w.addRailLinesLayerToMap != null) {
                w.addRailLinesLayerToMap(geoJsonString)
            }
        } catch (e: Exception) {
            println("Mapbox populateRailLines failed: ${e.message}")
        }
    }
}
