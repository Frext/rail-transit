package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.domain.engine.IstanbulTime
import com.furkanusul.railmap.domain.engine.ScheduleEngine
import com.furkanusul.railmap.domain.model.ServiceState
import kotlinx.datetime.DayOfWeek
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ScheduleEngineTest {

    @Test
    fun testMetrobusIs24HoursEveryday() {
        val metrobus = IstanbulRailData.lines.first { it.code == "METROBUS" }
        
        val daytime = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.TUESDAY, 14, 30))
        assertEquals(ServiceState.METROBUS_24H, daytime.state)
        
        val night = ScheduleEngine.evaluateStatus(metrobus, IstanbulTime(DayOfWeek.TUESDAY, 3, 15))
        assertEquals(ServiceState.METROBUS_24H, night.state)
    }

    @Test
    fun testNightMetroOnWeekendNight() {
        val m2 = IstanbulRailData.lines.first { it.code == "M2" }
        
        // Saturday 03:00 AM -> Night Metro active
        val nightStatus = ScheduleEngine.evaluateStatus(m2, IstanbulTime(DayOfWeek.SATURDAY, 3, 0))
        assertEquals(ServiceState.NIGHT_METRO, nightStatus.state)
        assertEquals(20, nightStatus.frequencyMinutes)
    }

    @Test
    fun testTeleferikHours() {
        val tf1 = IstanbulRailData.lines.first { it.code == "TF1" }
        
        val openStatus = ScheduleEngine.evaluateStatus(tf1, IstanbulTime(DayOfWeek.MONDAY, 12, 0))
        assertEquals(ServiceState.ACTIVE, openStatus.state)
        
        val closedStatus = ScheduleEngine.evaluateStatus(tf1, IstanbulTime(DayOfWeek.MONDAY, 23, 30))
        assertEquals(ServiceState.CLOSED, closedStatus.state)
    }
}
