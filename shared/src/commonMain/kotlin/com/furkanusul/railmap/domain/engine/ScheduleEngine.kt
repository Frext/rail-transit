package com.furkanusul.railmap.domain.engine

import com.furkanusul.railmap.domain.model.LineStatus
import com.furkanusul.railmap.domain.model.RailLine
import com.furkanusul.railmap.domain.model.ServiceState
import com.furkanusul.railmap.domain.model.TransportType
import kotlinx.datetime.DayOfWeek

data class IstanbulTime(
    val dayOfWeek: DayOfWeek,
    val hour: Int,
    val minute: Int
)

object ScheduleEngine {

    /**
     * Evaluates service status for a given line.
     */
    fun evaluateStatus(line: RailLine, time: IstanbulTime): LineStatus {
        val totalMinutes = time.hour * 60 + time.minute

        // Metrobus
        if (line.type == TransportType.METROBUS || line.is24HourEveryday) {
            val isNight = time.hour in 0..5
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.ACTIVE,
                statusMessage = if (isNight) "Night Service" else "Day Service",
                operatingHoursDescription = "24/7"
            )
        }

        // Cable car
        if (line.type == TransportType.CABLE_CAR) {
            val isOpen = time.hour in 8..21
            return LineStatus(
                lineCode = line.code,
                state = if (isOpen) ServiceState.ACTIVE else ServiceState.INACTIVE,
                statusMessage = if (isOpen) "Active" else "Inactive",
                operatingHoursDescription = "08:00 - 22:00"
            )
        }

        // Suburban line (Marmaray)
        if (line.code == "B1") {
            val isWeekendNightExtension = (time.dayOfWeek == DayOfWeek.SATURDAY || time.dayOfWeek == DayOfWeek.SUNDAY) &&
                    totalMinutes <= (3 * 60 + 15)

            // Every day between 00:00 - 01:15
            val isRegularNightExtension = totalMinutes <= (1 * 60 + 15)

            // Day service between 06:00 - 23:59
            val isDayService = time.hour >= 6

            val hasLateNightToday = time.dayOfWeek == DayOfWeek.FRIDAY || time.dayOfWeek == DayOfWeek.SATURDAY
            val hoursDesc = if (hasLateNightToday || isWeekendNightExtension) "06:00 - 03:15" else "06:00 - 01:15"

            return when {
                isWeekendNightExtension && totalMinutes > (1 * 60 + 15) -> LineStatus(
                    lineCode = line.code,
                    state = ServiceState.ACTIVE,
                    statusMessage = "Night Service",
                    operatingHoursDescription = hoursDesc
                )
                isDayService || isRegularNightExtension -> LineStatus(
                    lineCode = line.code,
                    state = ServiceState.ACTIVE,
                    statusMessage = "Active",
                    operatingHoursDescription = hoursDesc
                )
                else -> LineStatus(
                    lineCode = line.code,
                    state = ServiceState.INACTIVE,
                    statusMessage = "Inactive",
                    operatingHoursDescription = hoursDesc
                )
            }
        }

        if (line.code == "T2") {
            val isOpen = time.hour in 8..21
            return LineStatus(
                lineCode = line.code,
                state = if (isOpen) ServiceState.ACTIVE else ServiceState.INACTIVE,
                statusMessage = if (isOpen) "Active" else "Inactive",
                operatingHoursDescription = "07:00 - 22:00"
            )
        }

        if (line.code == "T3") {
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.INACTIVE,
                statusMessage = "Under Maintenance",
                operatingHoursDescription = ""
            )
        }

        // Weekend night service runs Friday 06:00 through Sunday 00:00.
        val isNightMetro = line.hasNightService && when (time.dayOfWeek) {
            DayOfWeek.SATURDAY, DayOfWeek.SUNDAY -> time.hour < 6
            else -> false
        }

        if (isNightMetro) {
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.ACTIVE,
                statusMessage = "Night Metro",
                operatingHoursDescription = "00:00 - 06:00"
            )
        }

        // Standard daytime service
        val isDaytime = time.hour in 6..23
        if (isDaytime) {
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.ACTIVE,
                statusMessage = "Active",
                operatingHoursDescription = "06:00 - 00:00"
            )
        }

        // Closed overnight
        return LineStatus(
            lineCode = line.code,
            state = ServiceState.INACTIVE,
            statusMessage = "Inactive",
            operatingHoursDescription = "06:00 - 00:00"
        )
    }
}
