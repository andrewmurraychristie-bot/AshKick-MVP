package com.example.ashkicker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val type: String, // "SMOKE", "NRT", "CRAVING"
    val timestamp: Long, // Epoch Millis
    val doseMg: Double,
    val ka: Double,
    val lagMin: Long,
    val label: String,
    val latitude: Double? = null,
    val longitude: Double? = null
)
