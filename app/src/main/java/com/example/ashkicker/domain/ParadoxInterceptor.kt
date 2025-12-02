package com.example.ashkicker.domain

import com.example.ashkicker.data.EventLog
import com.example.ashkicker.data.EventType
import com.example.ashkicker.data.ParadoxReason
import com.example.ashkicker.data.UserBioProfile
import javax.inject.Inject

class ParadoxInterceptor @Inject constructor() {

    /**
     * Checks if an event is a Paradox.
     * IF Event.SMOKE logged AND Current_Cp > C_tox: Flag as Paradox.
     */
    fun checkParadox(
        event: EventLog,
        currentCp: Double,
        profile: UserBioProfile
    ): ParadoxReason {
        if (event.type == EventType.SMOKE && currentCp > profile.cToxCeiling) {
            // Heuristic to guess reason (could be refined with sensors)
            return ParadoxReason.HABIT // Default assumption
        }
        return ParadoxReason.NONE
    }
}
