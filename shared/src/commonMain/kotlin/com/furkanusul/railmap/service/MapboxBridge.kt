package com.furkanusul.railmap.service

import com.furkanusul.railmap.domain.model.Station

expect object MapboxBridge {
    fun initMap(token: String? = null)
    fun centerOn(latitude: Double, longitude: Double, zoom: Double = 14.0)
    fun populateStations(stations: List<Station>)
    fun populateRailLines(geoJsonString: String)
}
