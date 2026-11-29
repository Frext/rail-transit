package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.data.IstanbulLineData
import com.furkanusul.railmap.domain.engine.IstanbulTime
import com.furkanusul.railmap.domain.engine.LeastTransferRouteFinder
import com.furkanusul.railmap.domain.engine.ScheduleEngine
import com.furkanusul.railmap.domain.model.ServiceState
import com.furkanusul.railmap.service.MapboxBridge
import kotlinx.datetime.DayOfWeek
import kotlinx.serialization.json.Json

fun main() {
    MapboxBridge.setClockTimestampHandler(::updateStatuses)

    MapboxBridge.initMap()
    MapboxBridge.populateStations(IstanbulRailData.allStations)
    MapboxBridge.populateRailLines(IstanbulLineData.ibbRailGeoJson)

    MapboxBridge.setFindRouteHandler { from, to ->
        val route = LeastTransferRouteFinder.findRoute(from, to, activeLineCodes)
        MapboxBridge.displayRouteResult(Json.encodeToString(route))
    }
}

private var activeLineCodes = emptySet<String>()

private fun updateStatuses(weekday: String, hour: Int, minute: Int) {
    val scheduleTime = IstanbulTime(
        dayOfWeek = DayOfWeek.valueOf(weekday.uppercase()),
        hour = hour,
        minute = minute
    )

    val lineStatuses = IstanbulRailData.allLines.associate { line ->
        line.code to ScheduleEngine.evaluateStatus(line, scheduleTime)
    }
    activeLineCodes = lineStatuses
        .filterValues { it.state == ServiceState.ACTIVE }
        .keys

    MapboxBridge.updateRailLinesStatus(Json.encodeToString(lineStatuses))
}
