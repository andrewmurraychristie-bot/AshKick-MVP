package com.example.ashkicker.core

fun main() {
    val engine = PharmacokineticEngine()
    val weight = 85.0
    val ke = 0.35
    
    println("=== BioPacer Physics Verification ===")
    
    // Test 1: Cigarette (1mg, ka=12, scalar=1.0)
    println("\nTest 1: Cigarette (1mg)")
    for (t in 0..4) { // 0, 15, 30, 45, 60 mins
        val hours = t * 0.25
        val cp = engine.batemanFunction(
            timeSinceDoseHours = hours,
            doseMg = 1.0,
            bioavailabilityScalar = 1.0,
            ka = PharmacokineticEngine.KA_COMBUSTION,
            ke = ke,
            userWeightKg = weight
        )
        println("T+${t*15}m: ${"%.2f".format(cp)} ng/mL")
    }
    
    // Test 2: NRT (4mg, ka=1.5, scalar=1.0, lag=5)
    println("\nTest 2: NRT (4mg, Lag 5m)")
    for (t in 0..4) {
        val minutes = t * 15
        val hours = (minutes - PharmacokineticEngine.LAG_ORAL_NRT) / 60.0
        val cp = engine.batemanFunction(
            timeSinceDoseHours = hours,
            doseMg = 4.0,
            bioavailabilityScalar = 1.0,
            ka = PharmacokineticEngine.KA_ORAL_NRT,
            ke = ke,
            userWeightKg = weight
        )
        println("T+${minutes}m: ${"%.2f".format(cp)} ng/mL")
    }
    
    // Test 3: Coffee Penalty (Scalar 0.7)
    println("\nTest 3: NRT with Coffee Penalty (Scalar 0.7)")
    val hours = 1.0 // 1 hour
    val cpNormal = engine.batemanFunction(hours, 4.0, 1.0, PharmacokineticEngine.KA_ORAL_NRT, ke, weight)
    val cpCoffee = engine.batemanFunction(hours, 4.0, 0.7, PharmacokineticEngine.KA_ORAL_NRT, ke, weight)
    println("Normal (1h): ${"%.2f".format(cpNormal)}")
    println("Coffee (1h): ${"%.2f".format(cpCoffee)}")
    println("Ratio: ${"%.2f".format(cpCoffee/cpNormal)}")
}
