package com.example.ashkicker.core

import com.example.ashkicker.data.EventLog
import kotlin.math.*

data class Cluster(
    val centerLat: Double,
    val centerLon: Double,
    val points: List<EventLog>
)

class DBSCANClusterer(
    private val epsilonMeters: Double = 50.0, // Radius
    private val minPoints: Int = 3 // Minimum points to form a cluster
) {

    fun cluster(events: List<EventLog>): List<Cluster> {
        val validEvents = events.filter { it.latitude != null && it.longitude != null }
        val visited = mutableSetOf<EventLog>()
        val clusters = mutableListOf<Cluster>()

        for (event in validEvents) {
            if (visited.contains(event)) continue

            visited.add(event)
            val neighbors = getNeighbors(event, validEvents)

            if (neighbors.size >= minPoints) {
                val clusterPoints = mutableListOf<EventLog>()
                expandCluster(event, neighbors, validEvents, visited, clusterPoints)
                
                // Calculate center
                val avgLat = clusterPoints.map { it.latitude!! }.average()
                val avgLon = clusterPoints.map { it.longitude!! }.average()
                clusters.add(Cluster(avgLat, avgLon, clusterPoints))
            }
        }
        return clusters
    }

    private fun expandCluster(
        point: EventLog,
        neighbors: List<EventLog>,
        allPoints: List<EventLog>,
        visited: MutableSet<EventLog>,
        clusterPoints: MutableList<EventLog>
    ) {
        clusterPoints.add(point)
        
        val queue = ArrayDeque(neighbors)
        while (queue.isNotEmpty()) {
            val neighbor = queue.removeFirst()
            
            if (!visited.contains(neighbor)) {
                visited.add(neighbor)
                val neighborNeighbors = getNeighbors(neighbor, allPoints)
                if (neighborNeighbors.size >= minPoints) {
                    queue.addAll(neighborNeighbors)
                }
            }
            
            // Note: In standard DBSCAN, we add to cluster if it's not part of any cluster yet.
            // Here we simplify by adding if not visited or just ensuring uniqueness in the list.
            if (!clusterPoints.contains(neighbor)) {
                clusterPoints.add(neighbor)
            }
        }
    }

    private fun getNeighbors(point: EventLog, allPoints: List<EventLog>): List<EventLog> {
        return allPoints.filter { candidate ->
            distanceMeters(point, candidate) <= epsilonMeters
        }
    }

    private fun distanceMeters(p1: EventLog, p2: EventLog): Double {
        val lat1 = p1.latitude ?: return Double.MAX_VALUE
        val lon1 = p1.longitude ?: return Double.MAX_VALUE
        val lat2 = p2.latitude ?: return Double.MAX_VALUE
        val lon2 = p2.longitude ?: return Double.MAX_VALUE

        val R = 6371e3 // Earth radius in meters
        val phi1 = lat1 * PI / 180
        val phi2 = lat2 * PI / 180
        val deltaPhi = (lat2 - lat1) * PI / 180
        val deltaLambda = (lon2 - lon1) * PI / 180

        val a = sin(deltaPhi / 2) * sin(deltaPhi / 2) +
                cos(phi1) * cos(phi2) *
                sin(deltaLambda / 2) * sin(deltaLambda / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))

        return R * c
    }
}
