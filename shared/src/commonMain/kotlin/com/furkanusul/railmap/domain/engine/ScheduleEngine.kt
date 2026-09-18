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

    val NIGHT_METRO_LINES = setOf("M1A", "M1B", "M2", "M4", "M5", "M6", "M7")

    /**
     * Evaluates real-time or simulated service status for a given line.
     */
    fun evaluateStatus(line: RailLine, time: IstanbulTime): LineStatus {
        val totalMinutes = time.hour * 60 + time.minute
        val isFriday = time.dayOfWeek == DayOfWeek.FRIDAY
        val isSaturday = time.dayOfWeek == DayOfWeek.SATURDAY
        val isSunday = time.dayOfWeek == DayOfWeek.SUNDAY

        // 1. Metrobus (24/7)
        if (line.type == TransportType.METROBUS || line.is24HourEveryday) {
            val isNight = time.hour in 1..4
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.METROBUS_24H,
                frequencyMinutes = if (isNight) 12 else 2,
                statusMessage = if (isNight) "Gece Seferi Active (34G - 12 dk)" else "7/24 Kesintisiz Sefer (1-3 dk)",
                operatingHoursDescription = "7 Gün 24 Saat Kesintisiz"
            )
        }

        // 2. Teleferik (08:00 - 22:00)
        if (line.type == TransportType.CABLE_CAR) {
            val isOpen = time.hour in 8..21
            return LineStatus(
                lineCode = line.code,
                state = if (isOpen) ServiceState.ACTIVE else ServiceState.CLOSED,
                frequencyMinutes = if (isOpen) 8 else 0,
                statusMessage = if (isOpen) "Açık (Her 8 dk)" else "Kapalı (08:00 - 22:00)",
                operatingHoursDescription = "08:00 - 22:00"
            )
        }

        // 3. Suburban Line B2 (Halkalı - Bahçeşehir)
        if (line.code == "B2") {
            val isPeakTime = (totalMinutes in (390..480)) || (totalMinutes in (1110..1200)) // 06:30-08:00 & 18:30-20:00
            val isNightClosed = time.hour >= 21 || time.hour < 6
            return LineStatus(
                lineCode = line.code,
                state = if (isNightClosed) ServiceState.CLOSED else if (isPeakTime) ServiceState.ACTIVE else ServiceState.LIMITED_SCHEDULE,
                frequencyMinutes = if (isPeakTime) 30 else 60,
                statusMessage = if (isNightClosed) "Kapalı" else "Belirli Saatlerde Tren Seferleri",
                operatingHoursDescription = "Sabah & Akşam Seferleri"
            )
        }

        // 4. Night Metro Rules (Weekend 00:00 - 06:00 on Fri->Sat and Sat->Sun)
        val isNightHours = time.hour in 0..5
        val isWeekendNight = (isSaturday && isNightHours) || (isSunday && isNightHours) || (isFriday && time.hour >= 24)

        if (isNightHours && isWeekendNight && line.code in NIGHT_METRO_LINES) {
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.NIGHT_METRO,
                frequencyMinutes = 20,
                statusMessage = "Gece Metrosu Aktif (20 dk aralıkla)",
                operatingHoursDescription = "Hafta Sonu 24 Saat Kesintisiz"
            )
        }

        // 5. Standard Daytime Service (06:00 - 00:00)
        val isDaytime = time.hour in 6..23
        if (isDaytime) {
            val isPeakHours = (totalMinutes in 450..570) || (totalMinutes in 1020..1170) // 07:30-09:30 & 17:00-19:30
            val frequency = if (isPeakHours) 3 else 6
            return LineStatus(
                lineCode = line.code,
                state = ServiceState.ACTIVE,
                frequencyMinutes = frequency,
                statusMessage = if (isPeakHours) "Yoğun Saat Seferi ($frequency dk)" else "Normal Sefer ($frequency dk)",
                operatingHoursDescription = "06:00 - 00:00"
            )
        }

        // 6. Closed overnight
        return LineStatus(
            lineCode = line.code,
            state = ServiceState.CLOSED,
            frequencyMinutes = 0,
            statusMessage = "Hat Kapalı (İlk sefer 06:00)",
            operatingHoursDescription = "06:00 - 00:00"
        )
    }
}
