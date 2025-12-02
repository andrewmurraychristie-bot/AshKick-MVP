package com.example.ashkicker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_bio_profile")
data class UserBioProfile(
    @PrimaryKey val id: Int = 1, // Singleton row
    val currentKe: Double, // Dynamic metabolic rate
    val mecFloor: Double, // Fixed Withdrawal threshold
    val cToxCeiling: Double, // Fixed Toxicity limit
    val baselineDailyCapMg: Double, // Fixed Non-Escalation limit
    val isCalibrationMode: Boolean // Default: True
)
