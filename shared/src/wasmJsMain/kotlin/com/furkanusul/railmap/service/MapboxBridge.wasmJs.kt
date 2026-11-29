package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station
import kotlin.js.ExperimentalWasmJsInterop

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsInitMap(token: String?): Unit =
    js("{ if (window.initMapboxMap) { window.initMapboxMap(token || null, 'map', 11.5); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsAddStationsLayer(geoJsonStr: String): Unit =
    js("{ if (window.addStationsLayerToMap) { window.addStationsLayerToMap(geoJsonStr); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsAddRailLinesLayer(geoJsonStr: String): Unit =
    js("{ if (window.addRailLinesLayerToMap) { window.addRailLinesLayerToMap(geoJsonStr); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsSetClockTimestampHandler(
    handler: (String, Int, Int) -> Unit
): Unit = js(
    """
    {
        window.onIstanbulTimeChanged = (weekday, hour, minute) =>
            handler(weekday, hour, minute);

        // Retrigger if the first clock update was invoked before kotlin callback was registered.     
        if (window.updateIstanbulClock) {
            window.updateIstanbulClock();
        }
    }
    """
)
@OptIn(ExperimentalWasmJsInterop::class)
private fun jsUpdateRailLinesStatus(statusesJson: String): Unit =
    js("{ if (window.updateRailLinesStatus) { window.updateRailLinesStatus(statusesJson); } }")

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsSetFindRouteHandler(
    handler: (String, String) -> Unit
): Unit = js(
    """
    {
        window.onFindRouteRequested = (fromStationId, toStationId) =>
            handler(fromStationId, toStationId);
    }
    """
)

@OptIn(ExperimentalWasmJsInterop::class)
private fun jsDisplayRouteResult(routeJson: String): Unit =
    js("{ if (window.displayRouteResult) { window.displayRouteResult(routeJson); } }")

actual object MapboxBridge {
    actual fun initMap(token: String?) {
        jsInitMap(token)
    }

    actual fun populateStations(stations: List<Station>) {
        try {
            if (stations.isEmpty()) return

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

            jsAddStationsLayer(geoJsonString)

        } catch (e: Exception) {
            println("Mapbox populateStations failed: ${e.message}")
        }
    }

    actual fun populateRailLines(geoJsonString: String) {
        jsAddRailLinesLayer(geoJsonString)
    }

    actual fun setClockTimestampHandler(handler: (String, Int, Int) -> Unit) {
        jsSetClockTimestampHandler(handler)
    }

    actual fun updateRailLinesStatus(statusesJson: String) {
        jsUpdateRailLinesStatus(statusesJson)
    }

    actual fun setFindRouteHandler(handler: (String, String) -> Unit) {
        jsSetFindRouteHandler(handler)
    }

    actual fun displayRouteResult(routeJson: String) {
        jsDisplayRouteResult(routeJson)
    }
}
