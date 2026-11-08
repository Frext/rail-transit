package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.service.MapboxBridge

fun main() {
    MapboxBridge.initMap()
    val temporarilyFilteredStations =
        IstanbulRailData.allStations.filter { station ->
            station.lines.first() in listOf("M1A", "M1B", "M2", "SEYRANTEPE_SHUTTLE_EXTENSION", "M3", "M4", "M5", "M6", "M7", "M8", "M9", "M11", "T1", "T2", "T3", "T4", "T5", "T6")
        }

    MapboxBridge.populateStations(temporarilyFilteredStations)
}