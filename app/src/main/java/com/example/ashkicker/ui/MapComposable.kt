package com.example.ashkicker.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.views.MapView

import com.example.ashkicker.core.Cluster
import com.example.ashkicker.data.EventLog
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.overlay.Marker

@Composable
fun MapComposable(
    mapView: MapView,
    events: List<EventLog>,
    clusters: List<Cluster> = emptyList(),
    modifier: Modifier = Modifier
) {
    AndroidView(
        factory = { mapView },
        modifier = modifier.fillMaxSize(),
        update = { map ->
            // Remove existing event markers/polygons (but keep LocationOverlay)
            map.overlays.removeAll { it is Marker || it is org.osmdroid.views.overlay.Polygon }
            
            // 1. Draw Hotspot Clusters (Bottom Layer)
            clusters.forEach { cluster ->
                val center = GeoPoint(cluster.centerLat, cluster.centerLon)
                val circle = org.osmdroid.views.overlay.Polygon()
                circle.points = org.osmdroid.views.overlay.Polygon.pointsAsCircle(center, 100.0) // 100m radius
                
                circle.fillPaint.color = android.graphics.Color.argb(50, 0, 0, 255) // Blue, low alpha
                circle.outlinePaint.color = android.graphics.Color.BLUE
                circle.outlinePaint.strokeWidth = 2f
                circle.title = "Hotspot: ${cluster.points.size} events"
                
                map.overlays.add(circle)
            }
            
            // Heatmap Configuration
            val gridPrecision = 100000.0 // ~1 meter
            val grid = mutableMapOf<Pair<Long, Long>, Int>()

            // 2. Aggregate events into grid cells
            events.forEach { event ->
                if (event.latitude != null && event.longitude != null) {
                    val gridLat = (event.latitude * gridPrecision).toLong()
                    val gridLon = (event.longitude * gridPrecision).toLong()
                    val key = gridLat to gridLon
                    grid[key] = (grid[key] ?: 0) + 1
                }
            }

            // 3. Draw Polygons for each grid cell
            grid.forEach { (key, count) ->
                val (gridLat, gridLon) = key
                val centerLat = gridLat / gridPrecision
                val centerLon = gridLon / gridPrecision
                val center = GeoPoint(centerLat, centerLon)

                val circle = org.osmdroid.views.overlay.Polygon()
                circle.points = org.osmdroid.views.overlay.Polygon.pointsAsCircle(center, 3.0) // 3m radius
                
                // Color logic: Darker/More Opaque for higher density
                val alpha = (50 + (count * 20)).coerceAtMost(200)
                val color = android.graphics.Color.argb(alpha, 255, 0, 0) // Red base
                
                circle.fillPaint.color = color
                circle.outlinePaint.color = android.graphics.Color.TRANSPARENT
                circle.title = "Events: $count"
                
                map.overlays.add(circle)
            }
            
            map.invalidate()
        }
    )
}
