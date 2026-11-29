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
                        "stationId": "${station.id}",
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

    actual fun setClockTimestampHandler(handler: (String, Int, Int) -> Unit) {
        try {
            val w = window.asDynamic()

            w.onIstanbulTimeChanged = {
                    weekday: String,
                    hour: Int,
                    minute: Int ->
                handler(weekday, hour, minute)
            }

            // Retrigger if the first clock update was invoked before kotlin callback was registered.
            if (w.updateIstanbulClock != null) {
                w.updateIstanbulClock()
            }
        } catch (e: Exception) {
            println("Mapbox onIstanbulTimeChanged failed: ${e.message}")
        }
    }

    actual fun updateRailLinesStatus(statusesJson: String) {
        try {
            val w = window.asDynamic()
            if (w.updateRailLinesStatus != null) {
                w.updateRailLinesStatus(statusesJson)
            }
        } catch (e: Exception) {
            println("Mapbox updateRailLinesStatus failed: ${e.message}")
        }
    }

    actual fun setFindRouteHandler(handler: (String, String) -> Unit) {
        try {
            val w = window.asDynamic()
            w.onFindRouteRequested = {
                    fromStationId: String,
                    toStationId: String ->
                handler(fromStationId, toStationId)
            }
        } catch (e: Exception) {
            println("Mapbox setFindRouteHandler failed: ${e.message}")
        }
    }

    actual fun displayRouteResult(routeJson: String) {
        try {
            val w = window.asDynamic()
            if (w.displayRouteResult != null) {
                w.displayRouteResult(routeJson)
            }
        } catch (e: Exception) {
            println("Mapbox displayRouteResult failed: ${e.message}")
        }
    }

}
