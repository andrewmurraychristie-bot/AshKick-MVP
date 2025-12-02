package com.example.ashkicker

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class BioPacerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        android.util.Log.d("BioPacerDebug", "BioPacerApp.onCreate STARTED")
        println("BioPacerDebug: BioPacerApp.onCreate STARTED")
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val name = "BioPacer Alerts"
            val descriptionText = "Hotspot and Protocol Alerts"
            val importance = android.app.NotificationManager.IMPORTANCE_HIGH
            val channel = android.app.NotificationChannel("ashkicker_alerts", name, importance).apply {
                description = descriptionText
            }
            val notificationManager: android.app.NotificationManager =
                getSystemService(android.content.Context.NOTIFICATION_SERVICE) as android.app.NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
