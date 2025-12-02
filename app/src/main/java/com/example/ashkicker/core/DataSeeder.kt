package com.example.ashkicker.core

import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.data.EventLog
import com.example.ashkicker.data.EventType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Random
import javax.inject.Inject
import kotlin.math.cos

class DataSeeder @Inject constructor(
    private val database: AppDatabase
) {
    suspend fun seedEvents(centerLat: Double, centerLon: Double) = withContext(Dispatchers.IO) {
        val random = Random()
        val events = mutableListOf<EventLog>()
        val now = System.currentTimeMillis()
        val twoMonthsAgo = now - (60L * 24 * 60 * 60 * 1000)
        
        // 5km in degrees (approx)
        // 1 deg lat = 111km -> 5km = 0.045
        // 1 deg lon = 111km * cos(lat)
        val latRange = 0.045
        val lonRange = 0.045 / cos(Math.toRadians(centerLat))

        var currentTime = twoMonthsAgo
        while (currentTime < now) {
            // Daily events: 10-20 smokes, 0-5 NRTs
            val smokes = 10 + random.nextInt(11)
            val nrts = random.nextInt(6)
            
            // Distribute throughout the day (8am - 11pm)
            // Simple approach: Random times within the day
            val dayStart = currentTime
            
            for (i in 0 until smokes) {
                val offset = random.nextInt(15 * 60 * 60 * 1000) // 15 hours window
                val timestamp = dayStart + (8 * 60 * 60 * 1000) + offset // Start at 8am
                
                // Random location within 5km
                val latOffset = (random.nextDouble() * 2 - 1) * latRange
                val lonOffset = (random.nextDouble() * 2 - 1) * lonRange
                
                events.add(EventLog(
                    timestamp = timestamp,
                    type = EventType.SMOKE,
                    bioavailabilityScalar = 1.0,
                    latitude = centerLat + latOffset,
                    longitude = centerLon + lonOffset,
                    secondsFromWeekStart = 0,
                    predictedCpAtEvent = 0.0
                ))
            }
            
            for (i in 0 until nrts) {
                val offset = random.nextInt(15 * 60 * 60 * 1000)
                val timestamp = dayStart + (8 * 60 * 60 * 1000) + offset
                
                val latOffset = (random.nextDouble() * 2 - 1) * latRange
                val lonOffset = (random.nextDouble() * 2 - 1) * lonRange
                
                events.add(EventLog(
                    timestamp = timestamp,
                    type = EventType.NRT,
                    bioavailabilityScalar = 1.0,
                    latitude = centerLat + latOffset,
                    longitude = centerLon + lonOffset,
                    secondsFromWeekStart = 0,
                    predictedCpAtEvent = 0.0
                ))
            }

            currentTime += 24 * 60 * 60 * 1000 // Next day
        }
        
        // Batch insert (we might need to add insertAll to DAO for performance, but loop is fine for 1000 items)
        // Actually, let's use the updateAll or add a new insertAll method.
        // For now, simple loop in transaction or just loop.
        events.forEach { database.eventLogDao().insert(it) }
    }
}
