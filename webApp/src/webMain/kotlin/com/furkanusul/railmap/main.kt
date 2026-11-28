package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.data.IstanbulLineData
import com.furkanusul.railmap.domain.engine.IstanbulTime
import com.furkanusul.railmap.domain.engine.ScheduleEngine
import com.furkanusul.railmap.service.MapboxBridge
import kotlinx.datetime.DayOfWeek

fun main() {
    MapboxBridge.setClockTimestampHandler(::updateStatuses)

    MapboxBridge.initMap()
    MapboxBridge.populateStations(IstanbulRailData.allStations)
    MapboxBridge.populateRailLines(IstanbulLineData.ibbRailGeoJson)
}

private fun updateStatuses(weekday: String, hour: Int, minute: Int) {
    val scheduleTime = IstanbulTime(
        dayOfWeek = DayOfWeek.valueOf(weekday.uppercase()),
        hour = hour,
        minute = minute
    )

    val statusesJson = IstanbulRailData.allLines.joinToString(
        prefix = "{",
        postfix = "}"
    ) { line ->
        val state = ScheduleEngine.evaluateStatus(line, scheduleTime).state
        "\"${line.code}\":\"${state.name}\""
    }

    MapboxBridge.updateRailLinesStatus(statusesJson)
}
