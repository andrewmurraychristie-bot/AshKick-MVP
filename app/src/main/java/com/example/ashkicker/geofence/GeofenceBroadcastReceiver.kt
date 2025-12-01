package com.example.ashkicker.geofence

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.ashkicker.R
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofencingEvent

class GeofenceBroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val geofencingEvent = GeofencingEvent.fromIntent(intent)
        if (geofencingEvent == null || geofencingEvent.hasError()) {
            Log.e("GeofenceReceiver", "Error receiving geofence event")
            return
        }

        if (geofencingEvent.geofenceTransition == Geofence.GEOFENCE_TRANSITION_ENTER) {
            sendNotification(context)
        }
    }

    private fun sendNotification(context: Context) {
        val notification = NotificationCompat.Builder(context, "ashkicker_alerts")
            .setSmallIcon(R.drawable.blue_dot)
            .setContentTitle("High Risk Area")
            .setContentText("You are entering a known smoking hotspot. Stay strong!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        if (androidx.core.app.ActivityCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
             NotificationManagerCompat.from(context).notify(1001, notification)
        }
    }
}
