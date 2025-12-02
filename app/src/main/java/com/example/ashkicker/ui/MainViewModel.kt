package com.example.ashkicker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.data.EventLog
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import com.example.ashkicker.core.PharmacokineticEngine
import com.example.ashkicker.domain.ProtocolEnforcer
import androidx.preference.PreferenceManager

@HiltViewModel
class MainViewModel @Inject constructor(
    private val database: AppDatabase,
    @dagger.hilt.android.qualifiers.ApplicationContext private val context: android.content.Context
) : ViewModel() {

    @Inject lateinit var engine: PharmacokineticEngine
    @Inject lateinit var protocol: com.example.ashkicker.domain.ProtocolEnforcer
    @Inject lateinit var dataSeeder: com.example.ashkicker.core.DataSeeder

    private val fusedLocationClient = com.google.android.gms.location.LocationServices.getFusedLocationProviderClient(context)

    val events: StateFlow<List<EventLog>> = database.eventLogDao().getAllEvents()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _currentCp = kotlinx.coroutines.flow.MutableStateFlow(0.0)
    val currentCp: StateFlow<Double> = _currentCp.asStateFlow()

    // Time Dilation State
    private var timeDilationFactor = 1.0
    private var virtualTimeOffset = 0L
    private var lastTickTime = System.currentTimeMillis()
    
    private val sharedPrefs = androidx.preference.PreferenceManager.getDefaultSharedPreferences(context)

    init {
        // Restore state
        timeDilationFactor = sharedPrefs.getFloat("debug_time_dilation", 1.0f).toDouble()
        virtualTimeOffset = sharedPrefs.getLong("debug_virtual_offset", 0L)
        startCpTicker()
    }

    fun setTimeDilation(factor: Float) {
        timeDilationFactor = factor.toDouble()
        sharedPrefs.edit().putFloat("debug_time_dilation", factor).apply()
    }

    private fun startCpTicker() {
        viewModelScope.launch {
            while (true) {
                val now = System.currentTimeMillis()
                val deltaReal = now - lastTickTime
                if (deltaReal > 0) {
                    val deltaVirtual = (deltaReal * timeDilationFactor).toLong()
                    virtualTimeOffset += (deltaVirtual - deltaReal)
                    // Save offset periodically (or could do it less often)
                    sharedPrefs.edit().putLong("debug_virtual_offset", virtualTimeOffset).apply()
                }
                lastTickTime = now

                calculateCurrentCp()
                kotlinx.coroutines.delay(100) // Update more frequently for smooth dilation
            }
        }
    }

    private suspend fun calculateCurrentCp() {
        val eventList = events.value
        if (eventList.isEmpty()) {
            _currentCp.value = 0.0
            return
        }

        val now = System.currentTimeMillis() + virtualTimeOffset
        
        val totalCp = engine.calculateTotalCp(
            events = eventList,
            currentTimeMillis = now
        )
        
        _currentCp.value = totalCp
    }

    fun logSmoke() {
        logEvent(com.example.ashkicker.data.EventType.SMOKE)
    }

    fun logNrt() {
        logEvent(com.example.ashkicker.data.EventType.NRT)
    }

    private fun logEvent(type: com.example.ashkicker.data.EventType) {
        viewModelScope.launch {
            val location = try {
                fusedLocationClient.lastLocation.await()
            } catch (e: SecurityException) {
                null
            }

            // Time Dilation Logic
            val prefs = PreferenceManager.getDefaultSharedPreferences(context)
            val virtualOffset = prefs.getLong("debug_virtual_offset", 0L)
            val virtualTimestamp = System.currentTimeMillis() + virtualOffset

            var event = EventLog(
                timestamp = virtualTimestamp,
                type = type,
                bioavailabilityScalar = 1.0, // Default, will be modified by protocol
                latitude = location?.latitude,
                longitude = location?.longitude,
                secondsFromWeekStart = 0, // Placeholder
                predictedCpAtEvent = 0.0 // Placeholder
            )

            // Protocol Enforcement
            val history = database.eventLogDao().getAllEventsSnapshot()
            // UserBioProfile(id, currentKe, mecFloor, cToxCeiling, baselineDailyCapMg, isCalibrationMode)
            val profile = com.example.ashkicker.data.UserBioProfile(
                currentKe = 0.04, 
                mecFloor = 10.0, // Placeholder
                cToxCeiling = 40.0, 
                baselineDailyCapMg = 20.0, 
                isCalibrationMode = false
            )
            
            // 1. Apply Rules to Current Event (e.g. Coffee Penalty)
            event = protocol.enforceRules(event, history, profile, null) // Cluster is null for now

            // 2. Check for Stacking (Retroactive Penalty)
            val stackedEvents = protocol.checkStacking(event, history)
            if (stackedEvents.isNotEmpty()) {
                database.eventLogDao().updateAll(stackedEvents)
                android.util.Log.d("BioPacer", "Applied Stacking Penalty to ${stackedEvents.size} events")
            }

            database.eventLogDao().insert(event)
        }
    }

    fun seedData() {
        viewModelScope.launch {
            try {
                if (androidx.core.content.ContextCompat.checkSelfPermission(context, android.Manifest.permission.ACCESS_FINE_LOCATION) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    val location = fusedLocationClient.lastLocation.await()
                    if (location != null) {
                        dataSeeder.seedEvents(location.latitude, location.longitude)
                        // Force refresh logic if needed, but Flow should handle it
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
