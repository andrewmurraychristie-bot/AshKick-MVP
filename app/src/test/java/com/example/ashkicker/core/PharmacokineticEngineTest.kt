package com.example.ashkicker.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PharmacokineticEngineTest {

    private val engine = PharmacokineticEngine()

    // Constants for testing
    private val DOSE_MG = 1.0
    private val SCALAR = 1.0
    private val KA = 12.0 // Fast absorption
    private val KE = 0.35 // ~2h half-life
    private val WEIGHT = 75.0

    @Test
    fun `bateman function returns 0 at time 0`() {
        val cp = engine.batemanFunction(
            timeSinceDoseHours = 0.0,
            doseMg = DOSE_MG,
            bioavailabilityScalar = SCALAR,
            ka = KA,
            ke = KE,
            userWeightKg = WEIGHT
        )
        assertEquals(0.0, cp, 0.001)
    }

    @Test
    fun `bateman function returns 0 for 0 dose`() {
        val cp = engine.batemanFunction(
            timeSinceDoseHours = 1.0,
            doseMg = 0.0,
            bioavailabilityScalar = SCALAR,
            ka = KA,
            ke = KE,
            userWeightKg = WEIGHT
        )
        assertEquals(0.0, cp, 0.001)
    }

    @Test
    fun `bateman function rises then falls`() {
        // Peak for Ka=12, Ke=0.35 is very early (minutes)
        // Let's check t=0.1 (6 mins), t=0.5 (30 mins), t=2.0 (2 hours)
        
        val cp01 = engine.batemanFunction(0.1, DOSE_MG, SCALAR, KA, KE, WEIGHT)
        val cp05 = engine.batemanFunction(0.5, DOSE_MG, SCALAR, KA, KE, WEIGHT)
        val cp20 = engine.batemanFunction(2.0, DOSE_MG, SCALAR, KA, KE, WEIGHT)

        // Should rise initially
        assertTrue("Cp at 0.1h ($cp01) should be > 0", cp01 > 0)
        
        // Peak is likely before 0.5h for smoking, but let's just verify it's decaying by 2h
        assertTrue("Cp at 2.0h ($cp20) should be < Cp at 0.5h ($cp05)", cp20 < cp05)
    }

    @Test
    fun `bateman function handles NRT slower absorption`() {
        val kaNrt = 1.5 // Slower
        val cpFast = engine.batemanFunction(0.1, DOSE_MG, SCALAR, KA, KE, WEIGHT)
        val cpSlow = engine.batemanFunction(0.1, DOSE_MG, SCALAR, kaNrt, KE, WEIGHT)

        // Fast absorption (Smoking) should have higher Cp early on than Slow (NRT)
        assertTrue("Smoking ($cpFast) should be > NRT ($cpSlow) at 6 mins", cpFast > cpSlow)
    }
}
