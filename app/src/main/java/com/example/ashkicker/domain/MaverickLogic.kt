package com.example.ashkicker.domain

import com.example.ashkicker.data.SpatioTemporalCluster
import javax.inject.Inject

class MaverickLogic @Inject constructor() {

    /**
     * Maverick Logic:
     * IF Cluster.maverick_score > 0.8: Suppress NRT_PROMPT. Show HARM_REDUCTION_WARNING.
     */
    fun shouldSuppressPrompt(cluster: SpatioTemporalCluster?): Boolean {
        if (cluster == null) return false
        return cluster.maverickScore > 0.8
    }
}
