package com.example.ashkicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.preference.PreferenceManager
import com.example.ashkicker.ui.HomeScreen
import dagger.hilt.android.AndroidEntryPoint
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.views.MapView

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private lateinit var map: MapView
    private lateinit var locationOverlay: org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay

    private val requestPermissionLauncher =
        registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            if (permissions[android.Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[android.Manifest.permission.ACCESS_COARSE_LOCATION] == true
            ) {
                setupLocationOverlay()
                
                // Trigger Hotspot Refresh in Service
                val intent = android.content.Intent(this, com.example.ashkicker.service.PacerService::class.java).apply {
                    action = com.example.ashkicker.service.PacerService.ACTION_REFRESH_HOTSPOTS
                }
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    startForegroundService(intent)
                } else {
                    startService(intent)
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        android.util.Log.d("BioPacerDebug", "MainActivity.onCreate STARTED")
        println("BioPacerDebug: MainActivity.onCreate STARTED")

        // OSM Configuration
        Configuration.getInstance().load(applicationContext, PreferenceManager.getDefaultSharedPreferences(applicationContext))
        Configuration.getInstance().userAgentValue = "BioPacer/1.0 (com.example.ashkicker)"

        // Initialize MapView
        map = MapView(this)
        map.setTileSource(TileSourceFactory.MAPNIK)
        map.setMultiTouchControls(true)
        map.controller.setZoom(18.0)
        
        // Default start point (London) - will be overridden by location
        val startPoint = org.osmdroid.util.GeoPoint(51.5074, -0.1278)
        map.controller.setCenter(startPoint)

        setContent {
            HomeScreen(mapView = map)
        }

        requestPermissions()
        
        // Explicitly check if already granted to setup overlay immediately
        if (androidx.core.content.ContextCompat.checkSelfPermission(this, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            setupLocationOverlay()
        }
        
        // Start Background Service
        val serviceIntent = android.content.Intent(this, com.example.ashkicker.service.PacerService::class.java)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }
    }

    private fun requestPermissions() {
        val permissions = mutableListOf(
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.ACCESS_COARSE_LOCATION
        )
        
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            permissions.add(android.Manifest.permission.POST_NOTIFICATIONS)
        }
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.Q) {
            permissions.add(android.Manifest.permission.ACTIVITY_RECOGNITION)
        }
        
        requestPermissionLauncher.launch(permissions.toTypedArray())
    }

    private fun setupLocationOverlay() {
        val provider = org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider(this)
        
        locationOverlay = org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay(provider, map)
        locationOverlay.enableMyLocation()
        locationOverlay.enableFollowLocation()
        locationOverlay.isDrawAccuracyEnabled = true
        
        // Set custom blue dot

        val icon = androidx.core.content.ContextCompat.getDrawable(this, R.drawable.blue_dot)
        if (icon != null) {
            val bitmap = drawableToBitmap(icon)
            locationOverlay.setPersonIcon(bitmap)
        }
        
        map.overlays.add(locationOverlay)
        map.invalidate()
    }

    private fun drawableToBitmap(drawable: android.graphics.drawable.Drawable): android.graphics.Bitmap {
        if (drawable is android.graphics.drawable.BitmapDrawable) {
            return drawable.bitmap
        }
        val bitmap = android.graphics.Bitmap.createBitmap(
            drawable.intrinsicWidth,
            drawable.intrinsicHeight,
            android.graphics.Bitmap.Config.ARGB_8888
        )
        val canvas = android.graphics.Canvas(bitmap)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return bitmap
    }



    override fun onResume() {
        super.onResume()
        map.onResume()
        if (::locationOverlay.isInitialized) {
            locationOverlay.enableMyLocation()
        }
    }

    override fun onPause() {
        super.onPause()
        map.onPause()
        if (::locationOverlay.isInitialized) {
            locationOverlay.disableMyLocation()
        }
    }
}
