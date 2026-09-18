package com.furkanusul.railmap

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.service.MapboxBridge

@Composable
fun App() {
    LaunchedEffect(Unit) {
        MapboxBridge.initMap()
        MapboxBridge.populateStations(IstanbulRailData.allStations)
    }
}