package com.example.ashkicker.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.ashkicker.R
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.logic.*
import java.time.LocalDateTime
import java.time.ZoneId

class SimulationWorker(appContext: Context, workerParams: WorkerParameters) :
    CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        val database = AppDatabase.getDatabase(applicationContext)
        val events = database.eventDao().getAllEvents()

        if (events.isEmpty()) return Result.success()

        // Initialize Engine
        val config = UserConfig(weightKg = 85.0, initialKe = 0.35)
        val engine = NicotineEngine(config)

        // Replay Events
        for (entity in events.reversed()) { // Events are stored newest first in DB query for UI, need oldest first for engine? 
            // Wait, getAllEvents() order depends on DAO. Let's check DAO.
            // Assuming default order or we sort. Let's sort to be safe.
        }
        
        val sortedEvents = events.sortedBy { it.timestamp }
        
        for (entity in sortedEvents) {
             val timestamp = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(entity.timestamp), ZoneId.systemDefault())
             if (entity.type != "CRAVING") {
                 val event: NicotineEvent = when (entity.type) {
                    "SMOKE" -> CombustionEvent(entity.label, timestamp)
                    "NRT" -> BuccalEvent(entity.label, timestamp)
                    else -> CombustionEvent(entity.label, timestamp)
                }
                engine.addEvent(event)
            }
        }

        // Evaluate State
        val now = LocalDateTime.now()
        val decision = engine.evaluateState(now)

        // Notifications
        val notificationManager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        createNotificationChannel(notificationManager)

        if (decision.action == Action.SUGGEST_DOSE) {
            sendNotification(notificationManager, 1, "Nicotine Level Low", "You are entering withdrawal. Time to dose.")
        } else if (decision.action == Action.SUPPRESS_DOSE) {
            // Optional: Only notify if they are REALLY high, or just keep silent?
            // Let's notify if they are dangerously high
            if (decision.currentCp > NicotineEngine.SAFETY_CEILING) {
                sendNotification(notificationManager, 2, "Nicotine Level Critical", "Safety ceiling exceeded. Stop dosing!")
            }
        }

        return Result.success()
    }

    private fun createNotificationChannel(manager: NotificationManager) {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "ashkicker_alerts",
                "Ashkicker Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )
            manager.createNotificationChannel(channel)
        }
    }

    private fun sendNotification(manager: NotificationManager, id: Int, title: String, message: String) {
        val notification = NotificationCompat.Builder(applicationContext, "ashkicker_alerts")
            .setSmallIcon(R.drawable.blue_dot) // Use our dot for now
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        manager.notify(id, notification)
    }
}
