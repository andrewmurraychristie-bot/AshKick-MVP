package com.example.ashkicker.core

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.geofence.GeofenceBroadcastReceiver
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingRequest
import com.google.android.gms.location.LocationServices
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HotspotManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: AppDatabase
) {
    private val geofencingClient = LocationServices.getGeofencingClient(context)
    private val clusterer = DBSCANClusterer(epsilonMeters = 50.0, minPoints = 3)

    suspend fun refreshHotspots() {
        if (androidx.core.content.ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            android.util.Log.w("HotspotManager", "Missing location permission, skipping hotspot refresh")
            return
        }

        val events = database.eventLogDao().getAllEvents().first()
        val clusters = clusterer.cluster(events)
        
        if (clusters.isEmpty()) return

        val geofenceList = clusters.mapIndexed { index, cluster ->
            Geofence.Builder()
                .setRequestId("HOTSPOT_$index")
                .setCircularRegion(cluster.centerLat, cluster.centerLon, 100f) // 100m radius
                .setExpirationDuration(Geofence.NEVER_EXPIRE)
                .setTransitionTypes(Geofence.GEOFENCE_TRANSITION_ENTER)
                .build()
        }

        val geofencingRequest = GeofencingRequest.Builder()
            .setInitialTrigger(GeofencingRequest.INITIAL_TRIGGER_ENTER)
            .addGeofences(geofenceList)
            .build()

        val intent = Intent(context, GeofenceBroadcastReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        try {
            geofencingClient.addGeofences(geofencingRequest, pendingIntent)
                .addOnSuccessListener { 
                    android.util.Log.d("HotspotManager", "Registered ${geofenceList.size} hotspots") 
                }
                .addOnFailureListener { e -> 
                    android.util.Log.e("HotspotManager", "Failed to register hotspots", e) 
                }
        } catch (e: SecurityException) {
            android.util.Log.e("HotspotManager", "SecurityException adding geofences", e)
        }
    }

    suspend fun getClusters(): List<com.example.ashkicker.core.Cluster> {
        val events = database.eventLogDao().getAllEvents().first()
        return clusterer.cluster(events)
    }
}
