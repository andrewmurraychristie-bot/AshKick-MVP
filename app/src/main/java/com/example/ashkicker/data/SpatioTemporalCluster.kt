package com.example.ashkicker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "spatio_temporal_clusters")
data class SpatioTemporalCluster(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val lat: Double,
    val lon: Double,
    val radiusMeters: Double,
    val timeSecondsStart: Long, // 0-604800
    val timeSecondsEnd: Long, // 0-604800
    val maverickScore: Double, // Ratio of Smokes vs NRT
    val isMorningRoutine: Boolean
)
