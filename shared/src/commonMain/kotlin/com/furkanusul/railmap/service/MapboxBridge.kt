package com.furkanusul.railmap.service

import com.furkanusul.railmap.model.Station

expect object MapboxBridge {
    fun initMap(token: String? = null)
    fun populateStations(stations: List<Station>)
    fun populateRailLines(geoJsonString: String)
    fun setClockTimestampHandler(handler: (String, Int, Int) -> Unit)
    fun updateRailLinesStatus(statusesJson: String)
    fun setFindRouteHandler(handler: (String, String) -> Unit)
    fun displayRouteResult(routeJson: String)
}
