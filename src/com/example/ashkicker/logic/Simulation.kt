package com.example.ashkicker.logic

import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import kotlin.math.exp
import kotlin.math.max

// ============================================================================================
// 1. CONFIGURATION & TYPES
// ============================================================================================

data class UserConfig(
    val weightKg: Double,
    val initialKe: Double
)

/**
 * Base class for any nicotine event.
 */
sealed class NicotineEvent(
    val id: String,
    val timestamp: LocalDateTime,
    val doseMg: Double,
    val ka: Double, // Absorption rate
    val lagMin: Long, // Lag time in minutes
    val label: String // Display label for graphs
)

/**
 * Cigarette: Fast absorption (ka=12.0), no lag.
 */
class CombustionEvent(
    id: String,
    timestamp: LocalDateTime
) : NicotineEvent(
    id = id,
    timestamp = timestamp,
    doseMg = 1.0, // Standardized assumption. NOTE: High variance in reality.
    ka = 12.0,
    lagMin = 0,
    label = "Cigarette"
)

/**
 * NRT (Lozenge/Gum): Slower absorption (ka=1.5), 5 min lag.
 */
class BuccalEvent(
    id: String,
    timestamp: LocalDateTime
) : NicotineEvent(
    id = id,
    timestamp = timestamp,
    doseMg = 4.0, // 4mg Lozenge
    ka = 1.5,
    lagMin = 5,
    label = "NRT (Lozenge)"
)

data class CravingEvent(
    val id: String,
    val timestamp: LocalDateTime
)

enum class Action {
    NONE,
    SUGGEST_DOSE,   // Scheduled dose (e.g., post-cigarette trough)
    PROMPT_DOSE,    // Withdrawal floor hit
    SUPPRESS_DOSE   // Safety ceiling hit
}

data class SystemDecision(
    val timestamp: LocalDateTime,
    val action: Action,
    val reason: String,
    val currentCp: Double
)

// ============================================================================================
// 2. MATH LOGIC (BATEMAN FUNCTION)
// ============================================================================================

class PharmacokineticMath(private val userConfig: UserConfig) {
    
    companion object {
        // Volume of Distribution coefficient
        private const val VD_L_PER_KG = 3.0 
    } 
    
    // Dynamic Vd based on user weight
    private val volumeDistributionLiters = VD_L_PER_KG * userConfig.weightKg

    /**
     * Calculates Plasma Concentration (Cp) in ng/mL.
     */
    fun batemanFunction(
        timeSinceDoseHours: Double,
        doseMg: Double,
        ka: Double,
        ke: Double
    ): Double {
        if (timeSinceDoseHours <= 0) return 0.0

        // Convert Dose to ng and Vd to mL
        val doseNg = doseMg * 1_000_000.0
        val vdMl = volumeDistributionLiters * 1000.0

        val prefactor = (doseNg * ka) / (vdMl * (ka - ke))
        val decay = exp(-ke * timeSinceDoseHours)
        val absorption = exp(-ka * timeSinceDoseHours)

        return max(0.0, prefactor * (decay - absorption))
    }
}

// ============================================================================================
// 3. ENGINE
// ============================================================================================

class NicotineEngine(private val config: UserConfig) {

    private val events = mutableListOf<NicotineEvent>()
    private val math = PharmacokineticMath(config)
    
    // Current Elimination Rate (starts at config, tuned by cravings)
    var currentKe: Double = config.initialKe
        private set

    companion object {
        // Thresholds (ng/mL)
        const val SAFETY_CEILING = 25.0
        const val WITHDRAWAL_FLOOR = 10.0
        const val HIGH_CP_THRESHOLD = 15.0
    }

    fun addEvent(event: NicotineEvent) {
        // IMPLICIT TUNING:
        // If user smokes/doses when we think their Cp is high, it means our Ke is too low.
        // We tune it upwards to match their actual behavior (tolerance/metabolism).
        val currentCp = calculateTotalCp(event.timestamp)
        if (currentCp > HIGH_CP_THRESHOLD) {
            currentKe += 0.01
            if (currentKe > 0.6) currentKe = 0.6
            println(">>> TUNER: High Cp ($currentCp) at dose time. Adjusted Ke to $currentKe")
        }

        events.add(event)
        events.sortBy { it.timestamp }
    }

    // Deprecated: Tuning is now implicit based on usage.
    fun addCraving(craving: CravingEvent) {
        // No-op for now, or could log strictly for analytics without affecting physics
    }

    fun calculateTotalCp(atTime: LocalDateTime): Double {
        var totalCp = 0.0
        for (event in events) {
            val minutesSinceEvent = ChronoUnit.MINUTES.between(event.timestamp, atTime)
            val timeSinceDoseHours = (minutesSinceEvent - event.lagMin) / 60.0

            if (timeSinceDoseHours > 0) {
                totalCp += math.batemanFunction(
                    timeSinceDoseHours,
                    event.doseMg,
                    event.ka,
                    currentKe 
                )
            }
        }
        return totalCp
    }

    fun evaluateState(atTime: LocalDateTime): SystemDecision {
        val currentCp = calculateTotalCp(atTime)

        // 1. Safety Ceiling
        if (currentCp > SAFETY_CEILING) {
            return SystemDecision(atTime, Action.SUPPRESS_DOSE, "Safety Ceiling ($currentCp > $SAFETY_CEILING)", currentCp)
        }

        // 2. Trough Capture (Protocol B)
        // Checks for combustion events roughly 60 mins ago
        val recentCombustion = events.filterIsInstance<CombustionEvent>().find {
            val minutesSince = ChronoUnit.MINUTES.between(it.timestamp, atTime)
            minutesSince in 58..62 // Widened window slightly
        }

        if (recentCombustion != null) {
            return SystemDecision(atTime, Action.SUGGEST_DOSE, "Protocol B: Trough Capture", currentCp)
        }

        // 3. Withdrawal Floor
        if (currentCp < WITHDRAWAL_FLOOR) {
            return SystemDecision(atTime, Action.PROMPT_DOSE, "Withdrawal Floor ($currentCp < $WITHDRAWAL_FLOOR)", currentCp)
        }

        return SystemDecision(atTime, Action.NONE, "Stable", currentCp)
    }
}

// ============================================================================================
// 4. RUNNABLE MAIN
// ============================================================================================

fun main() {
    println("=== AshKicker Bio-Simulation ===")
    
    // INIT: User Weight is critical for Vd calculation
    // 85kg example
    val myConfig = UserConfig(weightKg = 85.0, initialKe = 0.35) 
    val engine = NicotineEngine(myConfig)
    
    val startTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES)

    // SCENARIO:
    // 08:00 - Smoke
    // 08:45 - Craving (triggers tuner)
    // 09:00 - Protocol B Suggestion
    // 09:05 - Dose NRT
    
    println("Init: Weight ${myConfig.weightKg}kg | Base Ke ${myConfig.initialKe}")

    // 1. Smoke at T=0
    engine.addEvent(CombustionEvent("smoke_1", startTime))
    println("08:00: Combustion Event recorded.")

    // 2. Craving at T+45
    engine.addCraving(CravingEvent("crav_1", startTime.plusMinutes(45)))
    println("08:45: Craving reported.")

    // Simulation Loop (4 hours)
    println("\nTime  | Cp (ng/mL) | Action")
    println("------+------------+-----------------------")
    
    for (i in 0..16) { // 15 min steps
        val currentTime = startTime.plusMinutes(i * 15L)
        
        // Manual NRT intervention at 09:05 (T+65)
        if (i == 4) { // Roughly near the 1 hour mark
             // Let's say user actually took it at 09:05
             engine.addEvent(BuccalEvent("nrt_1", startTime.plusMinutes(65)))
             // println(">>> User took NRT at 09:05")
        }

        val decision = engine.evaluateState(currentTime)
        
        val timeLabel = currentTime.toLocalTime().toString()
        val cpStr = "%.2f".format(decision.currentCp)
        val actionStr = if (decision.action != Action.NONE) "[${decision.action}] ${decision.reason}" else ""
        
        println("$timeLabel | $cpStr      | $actionStr")
    }
}
