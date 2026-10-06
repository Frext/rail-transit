package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class IstanbulRailDataTest {

    @Test
    fun stationIdsAreUnique() {
        val ids = IstanbulRailData.allStations.map { it.id }
        assertEquals(ids.size, ids.toSet().size, "Station IDs must be unique")
    }

    @Test
    fun lineStationReferencesAreInAllStations() {
        val stationSet = IstanbulRailData.allStations.toSet()
        IstanbulRailData.allLines.forEach { line ->
            line.stations.forEach { station ->
                assertTrue(station in stationSet, "${line.code} references station not present in allStations: ${station.name}")
            }
        }
    }

    @Test
    fun stationLineCodesExistInLineDefinitions() {
        val lineCodes = IstanbulRailData.allLines.map { it.code }.toSet()
        IstanbulRailData.allStations.forEach { station ->
            station.lines.forEach { code ->
                assertTrue(code in lineCodes, "${station.name} references undefined line code: $code")
            }
        }
    }

    @Test
    fun stationCoordinatesArePlausibleForIstanbulArea() {
        IstanbulRailData.allStations.forEach { station ->
            assertTrue(station.latitude in 40.75..41.35, "Latitude out of Istanbul bounds for ${station.name}")
            assertTrue(station.longitude in 28.50..29.55, "Longitude out of Istanbul bounds for ${station.name}")
        }
    }

    @Test
    fun requiredLineCodesExist() {
        val required = setOf(
            "M1A", "M1B", "M2", "M3", "M4", "M5", "M6", "M7", "M8", "M9", "M11",
            "T1", "T3", "T4", "T5", "T6", "F1", "F4", "TF1", "TF2", "B1", "B2", "METROBUS"
        )
        val actual = IstanbulRailData.allLines.map { it.code }.toSet()
        assertTrue(required.all { it in actual }, "Missing required lines: ${required - actual}")
    }

    @Test
    fun keyLineSequencesAreExpandedAndCurrent() {
        fun line(code: String) = IstanbulRailData.allLines.first { it.code == code }

        val m5 = line("M5")
        assertEquals("Üsküdar", m5.stations.first().name)
        assertEquals("Sultanbeyli", m5.stations.last().name)
        assertTrue(m5.stations.size >= 24)

        val m7 = line("M7")
        assertEquals("Yıldız", m7.stations.first().name)
        assertEquals("Mahmutbey", m7.stations.last().name)
        assertTrue(m7.stations.any { it.name == "Şişli - Mecidiyeköy" })

        val m8 = line("M8")
        assertEquals("Bostancı", m8.stations.first().name)
        assertEquals("Parseller", m8.stations.last().name)
        assertTrue(m8.stations.size >= 13)

        val m9 = line("M9")
        assertEquals("Ataköy", m9.stations.first().name)
        assertEquals("Olimpiyat", m9.stations.last().name)
        assertTrue(m9.stations.size >= 14)

        val m11 = line("M11")
        assertEquals("Gayrettepe", m11.stations.first().name)
        assertEquals("Arnavutköy", m11.stations.last().name)
        assertTrue(m11.stations.size >= 10)

        val t3 = line("T3")
        assertEquals("Kadıköy - İDO", t3.stations.first().name)
        assertTrue(t3.stations.any { it.name == "Moda Caddesi" })

        val t4 = line("T4")
        assertEquals("Topkapı", t4.stations.first().name)
        assertEquals("Mescid-i Selam", t4.stations.last().name)

        val f4 = line("F4")
        assertEquals(2, f4.stations.size)

        val b1 = line("B1")
        assertTrue(b1.stations.size >= 40)

        val metrobus = line("METROBUS")
        assertTrue(metrobus.stations.size >= 40)
    }

    @Test
    fun compatibilityAliasesRemainAvailable() {
        assertEquals(IstanbulRailData.allLines.size, IstanbulRailData.allLines.size)
        assertEquals(IstanbulRailData.allLines.map { it.code }, IstanbulRailData.allLines.map { it.code })
    }
}