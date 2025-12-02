package com.example.ashkicker.core

import javax.inject.Inject
import kotlin.math.exp
import kotlin.math.max

/**
 * The Physics Engine of BioPacer.
 * Implements the Bateman Function for Pharmacokinetics.
 */
class PharmacokineticEngine @Inject constructor() {

    companion object {
        // Constants
        const val KA_COMBUSTION = 12.0
        const val LAG_COMBUSTION = 0L
        
        const val KA_ORAL_NRT = 1.5
        const val LAG_ORAL_NRT = 5L
        
        const val VD_SCALAR = 3.0 // Vd = Weight * 3.0
    }

    /**
     * Calculates Plasma Concentration (Cp) at a specific time t.
     * 
     * Formula:
     * Cp(t) = (Deff * ka) / (Vd * (ka - ke)) * (exp(-ke * t) - exp(-ka * t))
     * 
     * @param timeSinceDoseHours Time elapsed since dose (minus lag) in hours.
     * @param doseMg Raw dose in mg.
     * @param bioavailabilityScalar Scalar for Deff (Effective Dose = Dose * Scalar).
     * @param ka Absorption rate constant.
     * @param ke Elimination rate constant.
     * @param userWeightKg User weight for Volume of Distribution.
     */
    fun batemanFunction(
        timeSinceDoseHours: Double,
        doseMg: Double,
        bioavailabilityScalar: Double,
        ka: Double,
        ke: Double,
        userWeightKg: Double
    ): Double {
        if (timeSinceDoseHours <= 0) return 0.0

        // 1. Calculate Effective Dose (Deff)
        val dEffMg = doseMg * bioavailabilityScalar
        
        // 2. Convert to ng (1 mg = 1,000,000 ng)
        val dEffNg = dEffMg * 1_000_000.0
        
        // 3. Calculate Volume of Distribution (Vd) in mL (1 L = 1000 mL)
        val vdMl = (userWeightKg * VD_SCALAR) * 1000.0

        // 4. Bateman Equation
        // Prevent division by zero if ka == ke (unlikely but possible mathematically)
        if (ka == ke) {
            // Special case: t * exp(-k * t) ... but let's assume they differ for now.
            return 0.0 
        }

        val prefactor = (dEffNg * ka) / (vdMl * (ka - ke))
        val decay = exp(-ke * timeSinceDoseHours)
        val absorption = exp(-ka * timeSinceDoseHours)

        return max(0.0, prefactor * (decay - absorption))
    }

    /**
     * Calculates the total Cp from a list of events at a given time.
     */
    fun calculateTotalCp(
        events: List<com.example.ashkicker.data.EventLog>,
        currentTimeMillis: Long,
        userWeightKg: Double = 75.0,
        ke: Double = 0.09
    ): Double {
        var totalCp = 0.0
        events.forEach { event ->
            val timeSinceEventHours = (currentTimeMillis - event.timestamp) / 3600000.0
            if (timeSinceEventHours > 0) {
                val (dose, ka, lag) = when (event.type) {
                    com.example.ashkicker.data.EventType.SMOKE -> Triple(1.0, KA_COMBUSTION, LAG_COMBUSTION)
                    com.example.ashkicker.data.EventType.NRT -> Triple(4.0, KA_ORAL_NRT, LAG_ORAL_NRT)
                    else -> Triple(0.0, 0.0, 0L)
                }

                val effectiveTime = timeSinceEventHours - (lag / 60.0)
                
                if (effectiveTime > 0 && dose > 0) {
                    val cp = batemanFunction(
                        timeSinceDoseHours = effectiveTime,
                        doseMg = dose,
                        bioavailabilityScalar = event.bioavailabilityScalar,
                        ka = ka,
                        ke = ke,
                        userWeightKg = userWeightKg
                    )
                    totalCp += cp
                }
            }
        }
        return totalCp
    }
}
