package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station
import kotlin.js.ExperimentalWasmJsInterop

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsInitMap(token: String?): Unit =
    js("{ if (window.initMapboxMap) { window.initMapboxMap(token || null, 'map', 11.5); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsCenterOn(lat: Double, lon: Double, zoom: Double): Unit =
    js("{ if (window.centerMapOn) { window.centerMapOn(lat, lon, zoom); } }")


@OptIn(ExperimentalWasmJsInterop::class)
private fun jsAddStationsLayer(geoJsonStr: String): Unit =
    js("{ if (window.addStationsLayerToMap) { window.addStationsLayerToMap(geoJsonStr); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsAddRailLinesLayer(geoJsonStr: String): Unit =
    js("{ if (window.addRailLinesLayerToMap) { window.addRailLinesLayerToMap(geoJsonStr); } }")

actual object MapboxBridge {
    actual fun initMap(token: String?) {
        jsInitMap(token)
    }

    actual fun centerOn(latitude: Double, longitude: Double, zoom: Double) {
        jsCenterOn(latitude, longitude, zoom)
    }

    actual fun populateStations(stations: List<Station>) {
        try {
            if (stations.isEmpty()) return

            val featuresJson = stations.joinToString(",") { station ->
                val linesStr = station.lines.joinToString(", ")
                val primaryLine = station.lines.getOrNull(0) ?: ""
                val escapedName = station.name.replace("\"", "\\\"")

                """
                {
                  "type": "Feature",
                  "geometry": {
                    "type": "Point",
                    "coordinates": [${station.longitude}, ${station.latitude}]
                  },
                  "properties": {
                    "name": "$escapedName",
                    "primaryLine": "$primaryLine",
                    "lines": "$linesStr",
                    "isTransferHub": ${station.isTransferHub},
                    "isUnderMaintenance": ${station.isUnderMaintenance}
                  }
                }
                """.trimIndent()
            }

            val geoJsonString = """{"type": "FeatureCollection", "features": [$featuresJson]}"""

            jsAddStationsLayer(geoJsonString)

        } catch (e: Exception) {
            println("Mapbox populateStations failed: ${e.message}")
        }
    }

    actual fun populateRailLines(geoJsonString: String) {
        jsAddRailLinesLayer(geoJsonString)
    }
}
