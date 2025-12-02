package com.example.ashkicker.domain

import com.example.ashkicker.data.EventLog
import com.example.ashkicker.data.EventType
import com.example.ashkicker.data.UserBioProfile
import com.example.ashkicker.data.SpatioTemporalCluster
import javax.inject.Inject
import java.time.LocalDateTime
import java.time.ZoneOffset

class ProtocolEnforcer @Inject constructor() {

    /**
     * Applies business rules to a new event before it's saved.
     * Returns the modified event (e.g., with scalar applied).
     */
    fun enforceRules(
        newEvent: EventLog,
        history: List<EventLog>,
        profile: UserBioProfile,
        currentCluster: SpatioTemporalCluster?
    ): EventLog {
        var scalar = 1.0
        
        // 1. Calibration Mode
        if (profile.isCalibrationMode) {
            // In calibration, we just observe. No scalar changes?
            // Spec says: "SUPPRESS all NRT prompts". This is handled in the Prompt Logic, not here.
        }

        // 2. The Coffee Penalty
        // IF Location.is_morning_routine == true: Apply 0.7 scalar to Oral NRT events.
        if (newEvent.type == EventType.NRT && currentCluster?.isMorningRoutine == true) {
            scalar *= 0.7
        }

        // 3. Stacking Detection (Retroactive)
        // IF Event.SMOKE logged < 20 mins after Event.NRT: Retroactively set previous NRT scalar = 0.2.
        // This requires modifying the *previous* event, which we can't do in this return.
        // We need to return a "SideEffect" or handle it in the Repository.
        // For now, let's just handle the current event's scalar.
        
        return newEvent.copy(bioavailabilityScalar = scalar)
    }

    /**
     * Checks for Stacking and returns a list of PAST events that need updates.
     */
    fun checkStacking(newEvent: EventLog, history: List<EventLog>): List<EventLog> {
        if (newEvent.type != EventType.SMOKE) return emptyList()

        val twentyMinsAgo = newEvent.timestamp - (20 * 60 * 1000) // 20 mins in ms
        
        // Find NRT events within last 20 mins
        val stackedNrt = history.filter { 
            it.type == EventType.NRT && 
            it.timestamp >= twentyMinsAgo &&
            it.timestamp < newEvent.timestamp
        }

        // Apply 0.2 scalar penalty to them (wasted dose)
        return stackedNrt.map { it.copy(bioavailabilityScalar = 0.2) }
    }

    /**
     * Protocol B: Trough Capture
     * IF Event.SMOKE logged: Schedule NRT_PROMPT at T+60 minutes.
     */
    fun shouldSchedulePrompt(newEvent: EventLog): Boolean {
        return newEvent.type == EventType.SMOKE
    }
}
