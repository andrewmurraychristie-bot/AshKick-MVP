package com.example.ashkicker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import com.example.ashkicker.logic.*
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import android.preference.PreferenceManager

class MainActivity : AppCompatActivity() {
    private lateinit var engine: NicotineEngine
    private lateinit var graphView: GraphView
    private lateinit var statusText: android.widget.TextView
    private var startTime: LocalDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES).minusHours(2)
    
    private lateinit var map: MapView
    private lateinit var fusedLocationClient: com.google.android.gms.location.FusedLocationProviderClient
    private lateinit var database: com.example.ashkicker.data.AppDatabase
    
    // UI Containers
    private lateinit var dashboardContainer: android.view.View
    private lateinit var logRecyclerView: androidx.recyclerview.widget.RecyclerView
    private lateinit var logAdapter: EventLogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // OSM Configuration
        Configuration.getInstance().load(applicationContext, PreferenceManager.getDefaultSharedPreferences(applicationContext))
        
        setContentView(R.layout.activity_main)

        // Initialize Views
        graphView = findViewById(R.id.graphView)
        statusText = findViewById(R.id.statusText)
        dashboardContainer = findViewById(R.id.dashboardContainer)
        logRecyclerView = findViewById(R.id.logRecyclerView)
        
        // Setup RecyclerView
        logAdapter = EventLogAdapter()
        logRecyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        logRecyclerView.adapter = logAdapter

        // Setup Bottom Navigation
        val bottomNav = findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    dashboardContainer.visibility = android.view.View.VISIBLE
                    logRecyclerView.visibility = android.view.View.GONE
                    true
                }
                R.id.nav_logs -> {
                    dashboardContainer.visibility = android.view.View.GONE
                    logRecyclerView.visibility = android.view.View.VISIBLE
                    // Refresh logs when switching to tab
                    loadEvents() 
                    true
                }
                else -> false
            }
        }

        // Initialize Location Client
        fusedLocationClient = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(this)

        // Initialize Database
        database = com.example.ashkicker.data.AppDatabase.getDatabase(this)

        // Initialize Engine
        val myConfig = UserConfig(weightKg = 85.0, initialKe = 0.35)
        engine = NicotineEngine(myConfig)

        // Initialize Map
        map = findViewById(R.id.mapView)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)
        map.controller.setZoom(15.0)
        // Default center (will be updated by location)
        map.controller.setCenter(GeoPoint(0.0, 0.0))

        checkLocationPermission()
        setupButtons()
        loadEvents()
        scheduleBackgroundWork()
    }

    private fun scheduleBackgroundWork() {
        val workRequest = androidx.work.PeriodicWorkRequestBuilder<com.example.ashkicker.worker.SimulationWorker>(
            15, java.util.concurrent.TimeUnit.MINUTES
        ).build()

        androidx.work.WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "AshkickerSimulation",
            androidx.work.ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }

    override fun onResume() {
        super.onResume()
        map.onResume()
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
    }

    private var locationOverlay: org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay? = null

    private fun loadEvents() {
        lifecycleScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            val events = database.eventDao().getAllEvents()
            withContext(kotlinx.coroutines.Dispatchers.Main) {
                // Update Log Adapter
                logAdapter.submitList(events.reversed()) // Show newest first

                if (events.isNotEmpty()) {
                    // Reset engine and re-populate
                    engine = NicotineEngine(UserConfig(weightKg = 85.0, initialKe = 0.35))
                    // Update start time to first event time if older
                    val firstEventTime = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(events.first().timestamp), java.time.ZoneId.systemDefault())
                    if (firstEventTime.isBefore(startTime)) {
                        startTime = firstEventTime.truncatedTo(ChronoUnit.MINUTES)
                    }

                    map.overlays.clear() // Clear existing overlays
                    
                    // Re-add Location Overlay if it exists
                    if (locationOverlay != null && !map.overlays.contains(locationOverlay)) {
                        map.overlays.add(locationOverlay)
                    }
                    
                    // Heatmap Logic
                    val grid = mutableMapOf<Pair<Int, Int>, Int>()
                    val precision = 100000.0 // Roughly 1m precision (Room-level)
                    
                    for (entity in events) {
                        // Engine Logic
                        val timestamp = LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(entity.timestamp), java.time.ZoneId.systemDefault())
                        if (entity.type != "CRAVING") {
                             val event: NicotineEvent = when (entity.type) {
                                "SMOKE" -> CombustionEvent(entity.label, timestamp)
                                "NRT" -> BuccalEvent(entity.label, timestamp)
                                else -> CombustionEvent(entity.label, timestamp)
                            }
                            engine.addEvent(event)
                        }

                        // Heatmap Aggregation
                        if (entity.latitude != null && entity.longitude != null) {
                            val latKey = (entity.latitude * precision).toInt()
                            val lonKey = (entity.longitude * precision).toInt()
                            val key = Pair(latKey, lonKey)
                            grid[key] = grid.getOrDefault(key, 0) + 1
                        }
                    }

                    // Draw Heatmap
                    val geofenceList = mutableListOf<com.google.android.gms.location.Geofence>()
                    
                    for ((key, count) in grid) {
                        val lat = key.first / precision
                        val lon = key.second / precision
                        val point = GeoPoint(lat, lon)
                        
                        val circle = org.osmdroid.views.overlay.Polygon()
                        circle.points = org.osmdroid.views.overlay.Polygon.pointsAsCircle(point, 3.0) // 3m radius for room-level detail
                        
                        val color = when {
                            count >= 5 -> {
                                // Add to Geofence List (High Risk)
                                geofenceList.add(com.google.android.gms.location.Geofence.Builder()
                                    .setRequestId("hotspot_${key.first}_${key.second}")
                                    .setCircularRegion(lat, lon, 50f) // 50m radius for geofence
                                    .setExpirationDuration(com.google.android.gms.location.Geofence.NEVER_EXPIRE)
                                    .setTransitionTypes(com.google.android.gms.location.Geofence.GEOFENCE_TRANSITION_ENTER)
                                    .build())
                                android.graphics.Color.parseColor("#99FF0000") // Red (High)
                            }
                            count >= 3 -> android.graphics.Color.parseColor("#99FF9800") // Orange (Med)
                            count >= 2 -> android.graphics.Color.parseColor("#99FFEB3B") // Yellow (Low)
                            else -> android.graphics.Color.parseColor("#994CAF50")       // Green (Single)
                        }
                        
                        circle.fillPaint.color = color
                        circle.outlinePaint.color = android.graphics.Color.TRANSPARENT
                        map.overlays.add(circle)
                    }
                    
                    map.invalidate() // Refresh map
                    updateGeofences(geofenceList)
                } else {
                     // Initial Data if empty
                    engine.addEvent(CombustionEvent("smoke_init", startTime))
                }
                updateUI()
            }
        }
    }

    private fun updateGeofences(geofences: List<com.google.android.gms.location.Geofence>) {
        if (geofences.isEmpty()) return
        
        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            return
        }

        val geofencingClient = com.google.android.gms.location.LocationServices.getGeofencingClient(this)
        val geofencingRequest = com.google.android.gms.location.GeofencingRequest.Builder()
            .setInitialTrigger(com.google.android.gms.location.GeofencingRequest.INITIAL_TRIGGER_ENTER)
            .addGeofences(geofences)
            .build()

        val intent = android.content.Intent(this, com.example.ashkicker.geofence.GeofenceBroadcastReceiver::class.java)
        val pendingIntent = android.app.PendingIntent.getBroadcast(this, 0, intent, android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_MUTABLE)

        geofencingClient.addGeofences(geofencingRequest, pendingIntent)
            .addOnSuccessListener { 
                // Geofences added
            }
            .addOnFailureListener {
                // Failed to add geofences
            }
    }

    private fun checkLocationPermission() {
        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) != android.content.pm.PackageManager.PERMISSION_GRANTED) {
            androidx.core.app.ActivityCompat.requestPermissions(this, arrayOf(android.Manifest.permission.ACCESS_FINE_LOCATION), 1)
        } else {
            enableMyLocation()
        }
    }

    private fun enableMyLocation() {
        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            locationOverlay = org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay(org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider(this), map)
            
            // Set Custom Icon (Blue Dot)
            val icon = android.graphics.BitmapFactory.decodeResource(resources, R.drawable.blue_dot)
            // We need to convert drawable to bitmap manually if decodeResource doesn't work for XML drawables
            // But let's try a simpler approach first: create bitmap from drawable
            val drawable = androidx.core.content.ContextCompat.getDrawable(this, R.drawable.blue_dot)
            val bitmap = android.graphics.Bitmap.createBitmap(drawable!!.intrinsicWidth, drawable.intrinsicHeight, android.graphics.Bitmap.Config.ARGB_8888)
            val canvas = android.graphics.Canvas(bitmap)
            drawable.setBounds(0, 0, canvas.width, canvas.height)
            drawable.draw(canvas)
            
            locationOverlay!!.setPersonIcon(bitmap)
            locationOverlay!!.setDirectionIcon(bitmap) // Use same dot for direction for now, or could rotate arrow
            
            locationOverlay!!.enableMyLocation()
            locationOverlay!!.enableFollowLocation()
            map.overlays.add(locationOverlay!!)
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1 && grantResults.isNotEmpty() && grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            enableMyLocation()
        }
    }

    private fun setupButtons() {
        findViewById<android.view.View>(R.id.btnSmoke).setOnClickListener {
            logEvent("SMOKE")
        }

        findViewById<android.view.View>(R.id.btnNrt).setOnClickListener {
            logEvent("NRT")
        }
    }

    private fun logEvent(type: String) {
        val now = LocalDateTime.now()
        val timestamp = now.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
        
        // Get Location
        if (androidx.core.app.ActivityCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                saveAndAddEvent(type, now, timestamp, location?.latitude, location?.longitude)
            }
        } else {
            saveAndAddEvent(type, now, timestamp, null, null)
        }
    }

    private fun saveAndAddEvent(type: String, now: LocalDateTime, timestamp: Long, lat: Double?, lng: Double?) {
        val label = "${type}_${System.currentTimeMillis()}"
        
        // Save to DB and Reload
        val entity = com.example.ashkicker.data.EventEntity(
            type = type,
            timestamp = timestamp,
            doseMg = if (type == "SMOKE") 1.0 else if (type == "NRT") 4.0 else 0.0,
            ka = if (type == "SMOKE") 12.0 else if (type == "NRT") 1.5 else 0.0,
            lagMin = if (type == "SMOKE") 0 else if (type == "NRT") 5 else 0,
            label = label,
            latitude = lat,
            longitude = lng
        )

        lifecycleScope.launch(kotlinx.coroutines.Dispatchers.IO) {
            database.eventDao().insert(entity)
            // Reload everything to update Heatmap and Graph
            withContext(kotlinx.coroutines.Dispatchers.Main) {
                loadEvents()
            }
        }
    }

    private fun updateUI() {
        val now = LocalDateTime.now()
        val graphEnd = now.plusHours(4)
        
        val dataPoints = mutableListOf<SystemDecision>()
        var simTime = startTime
        while (simTime.isBefore(graphEnd)) {
            dataPoints.add(engine.evaluateState(simTime))
            simTime = simTime.plusMinutes(1)
        }

        graphView.setData(dataPoints, startTime)

        val currentState = engine.evaluateState(now)
        statusText.text = "Status: ${currentState.action.name} (Cp: %.2f)".format(currentState.currentCp)
        
        statusText.setTextColor(when(currentState.action) {
            Action.SUGGEST_DOSE -> android.graphics.Color.GREEN
            Action.SUPPRESS_DOSE -> android.graphics.Color.RED
            else -> android.graphics.Color.WHITE
        })
    }
}
