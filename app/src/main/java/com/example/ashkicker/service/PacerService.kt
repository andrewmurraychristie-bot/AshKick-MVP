package com.example.ashkicker.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.ashkicker.R
import com.example.ashkicker.core.PharmacokineticEngine
import com.example.ashkicker.domain.ProtocolEnforcer
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@AndroidEntryPoint
class PacerService : Service() {

    @Inject lateinit var engine: PharmacokineticEngine
    @Inject lateinit var protocol: ProtocolEnforcer
    @Inject lateinit var database: com.example.ashkicker.data.AppDatabase
    @Inject lateinit var hotspotManager: com.example.ashkicker.core.HotspotManager

    private val serviceScope = CoroutineScope(Dispatchers.Default + Job())
    private var isRunning = false

    private lateinit var activityRecognitionClient: com.google.android.gms.location.ActivityRecognitionClient
    private var currentActivityType = com.google.android.gms.location.DetectedActivity.STILL

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForegroundService()
        startPacingLoop()
        setupActivityRecognition()
        
        // Refresh hotspots on start
        serviceScope.launch {
            hotspotManager.refreshHotspots()
        }
    }

    private fun setupActivityRecognition() {
        activityRecognitionClient = com.google.android.gms.location.ActivityRecognition.getClient(this)
        
        val transitions = listOf(
            com.google.android.gms.location.ActivityTransition.Builder()
                .setActivityType(com.google.android.gms.location.DetectedActivity.STILL)
                .setActivityTransition(com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                .build(),
            com.google.android.gms.location.ActivityTransition.Builder()
                .setActivityType(com.google.android.gms.location.DetectedActivity.STILL)
                .setActivityTransition(com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_EXIT)
                .build(),
            com.google.android.gms.location.ActivityTransition.Builder()
                .setActivityType(com.google.android.gms.location.DetectedActivity.WALKING)
                .setActivityTransition(com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                .build(),
            com.google.android.gms.location.ActivityTransition.Builder()
                .setActivityType(com.google.android.gms.location.DetectedActivity.RUNNING)
                .setActivityTransition(com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                .build(),
            com.google.android.gms.location.ActivityTransition.Builder()
                .setActivityType(com.google.android.gms.location.DetectedActivity.IN_VEHICLE)
                .setActivityTransition(com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_ENTER)
                .build()
        )

        val request = com.google.android.gms.location.ActivityTransitionRequest(transitions)
        
        val intent = android.content.Intent(this, ActivityTransitionReceiver::class.java)
        val pendingIntent = android.app.PendingIntent.getBroadcast(
            this, 0, intent, android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE
        )

        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACTIVITY_RECOGNITION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            activityRecognitionClient.requestActivityTransitionUpdates(request, pendingIntent)
                .addOnSuccessListener { android.util.Log.d("BioPacerService", "Activity Recognition Registered") }
                .addOnFailureListener { e -> android.util.Log.e("BioPacerService", "Activity Recognition Failed", e) }
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!isRunning) {
            isRunning = true
        }

        when (intent?.action) {
            ActivityTransitionReceiver.ACTION_ACTIVITY_TRANSITION -> {
                val type = intent.getIntExtra(ActivityTransitionReceiver.EXTRA_ACTIVITY_TYPE, -1)
                val transition = intent.getIntExtra(ActivityTransitionReceiver.EXTRA_TRANSITION_TYPE, -1)
                handleActivityTransition(type, transition)
            }
            ACTION_LOG_EVENT -> {
                val typeStr = intent.getStringExtra(EXTRA_EVENT_TYPE)
                if (typeStr != null) {
                    val type = if (typeStr == "SMOKE") com.example.ashkicker.data.EventType.SMOKE else com.example.ashkicker.data.EventType.NRT
                    logEvent(type)
                }
            }
            ACTION_REFRESH_HOTSPOTS -> {
                serviceScope.launch {
                    hotspotManager.refreshHotspots()
                }
            }
        }
        return START_STICKY
    }

    private fun handleActivityTransition(type: Int, transition: Int) {
        if (transition == com.google.android.gms.location.ActivityTransition.ACTIVITY_TRANSITION_ENTER) {
            currentActivityType = type
            android.util.Log.d("BioPacerService", "Activity Changed: $type")
        }
    }

    private fun logEvent(type: com.example.ashkicker.data.EventType) {
        serviceScope.launch {
            try {
                // 1. Get Location
                var lat: Double? = null
                var lon: Double? = null
                
                if (androidx.core.content.ContextCompat.checkSelfPermission(applicationContext, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    val locationClient = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(applicationContext)
                    val location = locationClient.lastLocation.await()
                    if (location != null) {
                        lat = location.latitude
                        lon = location.longitude
                    }
                }

                // 2. Prepare Event
                val sharedPrefs = androidx.preference.PreferenceManager.getDefaultSharedPreferences(applicationContext)
                val virtualOffset = sharedPrefs.getLong("debug_virtual_offset", 0L)
                val timestamp = System.currentTimeMillis() + virtualOffset
                
                // Calculate PredCP (using current snapshot)
                val snapshot = database.eventLogDao().getAllEventsSnapshot()
                val currentCp = engine.calculateTotalCp(snapshot, timestamp)

                val event = com.example.ashkicker.data.EventLog(
                    timestamp = timestamp,
                    type = type,
                    bioavailabilityScalar = 1.0,
                    latitude = lat,
                    longitude = lon,
                    secondsFromWeekStart = 0, // TODO: Calc
                    predictedCpAtEvent = currentCp
                )

                // 3. Enforce Protocol
                // Need UserBioProfile
                val profile = database.bioProfileDao().getProfileSnapshot() ?: com.example.ashkicker.data.UserBioProfile(1, 0.04, 10.0, 25.0, 20.0, false)
                
                protocol.enforceRules(event, snapshot, profile, null) // TODO: Cluster
                protocol.checkStacking(event, snapshot)
                
                // 4. Save
                database.eventLogDao().updateAll(snapshot) // Update past events (stacking)
                database.eventLogDao().insert(event)
                
                // 5. Update Widget immediately
                updateNotification(engine.calculateTotalCp(snapshot + event, timestamp))

            } catch (e: Exception) {
                android.util.Log.e("BioPacerService", "Failed to log event", e)
            }
        }
    }

    companion object {
        const val ACTION_LOG_EVENT = "com.example.ashkicker.ACTION_LOG_EVENT"
        const val EXTRA_EVENT_TYPE = "com.example.ashkicker.EXTRA_EVENT_TYPE"
        const val ACTION_REFRESH_HOTSPOTS = "com.example.ashkicker.ACTION_REFRESH_HOTSPOTS"
    }

    private fun startForegroundService() {
        val channelId = "BioPacer_Channel"
        val channelName = "BioPacer Monitoring"
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId, channelName, NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        val notification: Notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("BioPacer Active")
            .setContentText("Monitoring metabolic state...")
            .setSmallIcon(R.drawable.ic_launcher) // Placeholder
            .build()

        startForeground(1, notification)
    }

    private var currentEvents: List<com.example.ashkicker.data.EventLog> = emptyList()

    private fun startPacingLoop() {
        // 1. Data Collector
        serviceScope.launch {
            database.eventLogDao().getAllEvents().collect { events ->
                currentEvents = events
                android.util.Log.d("BioPacerService", "Events updated: ${events.size}")
            }
        }

        // 2. Pacing Ticker
        serviceScope.launch {
            val sharedPrefs = androidx.preference.PreferenceManager.getDefaultSharedPreferences(applicationContext)
            isRunning = true
            
            while (isRunning) {
                // 1. Get Debug Offset
                val virtualOffset = sharedPrefs.getLong("debug_virtual_offset", 0L)
                val now = System.currentTimeMillis() + virtualOffset
                
                // 2. Update Engine State using latest events
                val events = currentEvents
                if (events.isNotEmpty()) {
                    val currentCp = engine.calculateTotalCp(events, now)
                    
                    // 3. Update Notification & Widget
                    updateNotification(currentCp)
                    
                    android.util.Log.d("BioPacerService", "Tick: Now=$now, Cp=$currentCp, Activity=$currentActivityType")
                }

                // 4. Dynamic Delay based on Activity
                val loopDelay = when (currentActivityType) {
                    com.google.android.gms.location.DetectedActivity.STILL -> 60000L
                    com.google.android.gms.location.DetectedActivity.IN_VEHICLE -> 30000L
                    else -> 10000L
                }
                
                delay(loopDelay) 
            }
        }
    }

    private fun updateNotification(cp: Double) {
        val notification = NotificationCompat.Builder(this, "BioPacer_Channel")
            .setContentTitle("BioPacer Active")
            .setContentText("Current Level: ${"%.2f".format(cp)} ng/mL")
            .setSmallIcon(R.drawable.ic_launcher) // Placeholder
            .setOnlyAlertOnce(true)
            .build()
            
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(1, notification)
        
        // Update Widget
        serviceScope.launch {
            try {
                val manager = androidx.glance.appwidget.GlanceAppWidgetManager(applicationContext)
                val widget = com.example.ashkicker.ui.widget.BioPacerWidget()
                val glanceIds = manager.getGlanceIds(widget.javaClass)
                
                glanceIds.forEach { glanceId ->
                    androidx.glance.appwidget.state.updateAppWidgetState(applicationContext, glanceId) { prefs ->
                        prefs[com.example.ashkicker.ui.widget.BioPacerWidget.doublePreferencesKey("current_cp")] = cp
                    }
                    widget.update(applicationContext, glanceId)
                }
            } catch (e: Exception) {
                android.util.Log.e("BioPacerService", "Failed to update widget", e)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
    }
}
