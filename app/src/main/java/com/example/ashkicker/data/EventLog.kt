package com.example.ashkicker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class EventType { SMOKE, NRT, AUTO_PROMPT }
enum class ParadoxReason { TECHNIQUE, HABIT, RUSH, NONE }

@Entity(tableName = "event_log")
data class EventLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestamp: Long,
    val secondsFromWeekStart: Long, // 0–604800
    val type: EventType,
    val bioavailabilityScalar: Double = 1.0, // Mutable
    val paradoxReason: ParadoxReason = ParadoxReason.NONE,
    val predictedCpAtEvent: Double,
    val residualError: Double = 0.0,
    
    // Location
    val latitude: Double? = null,
    val longitude: Double? = null,
    
    // Context Vectors
    val wifiSsidHash: String? = null,
    val stepCountLast10m: Int = 0,
    val batteryLevel: Int = 0,
    
    // Legacy support (optional, or we migrate)
    val label: String = "" 
)
