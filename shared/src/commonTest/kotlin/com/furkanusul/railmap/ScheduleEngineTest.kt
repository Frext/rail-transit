package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.domain.engine.IstanbulTime
import com.furkanusul.railmap.domain.engine.ScheduleEngine
import com.furkanusul.railmap.domain.model.ServiceState
import kotlinx.datetime.DayOfWeek
import kotlin.test.Test
import kotlin.test.assertEquals

class ScheduleEngineTest {

    @Test
    fun testMetrobusIs24HoursEveryday() {
        val metrobus = IstanbulRailData.allLines.first { it.code == "METROBUS" }
        
        val daytime = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.TUESDAY, 14, 30))
        assertEquals(ServiceState.ACTIVE, daytime.state)
        assertEquals(2, daytime.frequencyMinutes)
        
        val night = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.TUESDAY, 3, 15))
        assertEquals(ServiceState.ACTIVE, night.state)
        assertEquals(12, night.frequencyMinutes)

        val midnight = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.SATURDAY, 0, 0))
        assertEquals(ServiceState.ACTIVE, midnight.state)
        assertEquals(12, midnight.frequencyMinutes)

        val earlyMorning = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.SUNDAY, 5, 59))
        assertEquals(ServiceState.ACTIVE, earlyMorning.state)
        assertEquals(12, earlyMorning.frequencyMinutes)
    }

    @Test
    fun nightMetroRunsDuringFridayAndSaturdayNightsWithinWeekendWindow() {
        val m2 = IstanbulRailData.allLines.first { it.code == "M2" }

        val beforeWindow = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.FRIDAY, 5, 59))
        assertEquals(ServiceState.INACTIVE, beforeWindow.state)

        val windowStart = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.FRIDAY, 6, 0))
        assertEquals(ServiceState.ACTIVE, windowStart.state)

        val fridayNight = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.FRIDAY, 22, 0))
        assertEquals(ServiceState.ACTIVE, fridayNight.state)
        assertEquals(20, fridayNight.frequencyMinutes)

        val saturdayEarlyMorning = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.SATURDAY, 5, 59))
        assertEquals(ServiceState.ACTIVE, saturdayEarlyMorning.state)

        val saturdayDaytime = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.SATURDAY, 6, 0))
        assertEquals(ServiceState.ACTIVE, saturdayDaytime.state)

        val saturdayNight = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.SATURDAY, 22, 0))
        assertEquals(ServiceState.ACTIVE, saturdayNight.state)

        val windowEnd = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.SUNDAY, 0, 0))
        assertEquals(ServiceState.INACTIVE, windowEnd.state)
    }

    @Test
    fun linesWithoutNightServiceStayClosedOvernight() {
        val t1 = IstanbulRailData.allLines.first { it.code == "T1" }
        val status = ScheduleEngine.evaluateStatus(t1, IstanbulTime(DayOfWeek.SATURDAY, 3, 0))
        assertEquals(ServiceState.INACTIVE, status.state)
    }

    @Test
    fun testTeleferikHours() {
        val tf1 = IstanbulRailData.allLines.first { it.code == "TF1" }
        
        val openStatus = ScheduleEngine.evaluateStatus(tf1, IstanbulTime(DayOfWeek.MONDAY, 12, 0))
        assertEquals(ServiceState.ACTIVE, openStatus.state)
        
        val closedStatus = ScheduleEngine.evaluateStatus(tf1, IstanbulTime(DayOfWeek.MONDAY, 23, 30))
        assertEquals(ServiceState.INACTIVE, closedStatus.state)
    }
}
