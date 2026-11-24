package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.data.IstanbulLineData
import com.furkanusul.railmap.service.MapboxBridge

fun main() {
    MapboxBridge.initMap()
    MapboxBridge.populateStations(IstanbulRailData.allStations)
    MapboxBridge.populateRailLines(IstanbulLineData.ibbRailGeoJson)
}