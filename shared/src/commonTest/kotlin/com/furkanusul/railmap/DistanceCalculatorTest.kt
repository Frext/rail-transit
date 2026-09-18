package com.furkanusul.railmap

import com.furkanusul.railmap.data.IstanbulRailData
import com.furkanusul.railmap.domain.engine.DistanceCalculator
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DistanceCalculatorTest {

    @Test
    fun testTaksimNearestStation() {
        // Coordinates near Taksim Square (41.0369, 28.9858)
        val nearest = DistanceCalculator.findNearestStations(
            41.0369, 28.9858,
            IstanbulRailData.allStations,
            limit = 3
        )
        
        assertTrue(nearest.isNotEmpty())
        assertEquals("Taksim", nearest.first().station.name)
        assertTrue(nearest.first().distanceMeters < 100.0)
    }

    @Test
    fun testHaversineDistanceCalculation() {
        // Distance between Taksim and Yenikapı (~3.8 km)
        val dist = DistanceCalculator.calculateDistanceMeters(
            41.0369, 28.9858, // Taksim
            41.0053, 28.9506  // Yenikapı
        )
        
        assertTrue(dist in 3500.0..4500.0, "Expected distance around 3.8 km, got $dist meters")
    }
}
