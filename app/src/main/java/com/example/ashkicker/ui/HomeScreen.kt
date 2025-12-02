package com.example.ashkicker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(
    mapView: org.osmdroid.views.MapView,
    viewModel: MainViewModel = viewModel()
) {
    val events by viewModel.events.collectAsState(initial = emptyList())
    val clusters by viewModel.clusters.collectAsState()
    val currentCp by viewModel.currentCp.collectAsState()
    var showLogs by remember { mutableStateOf(false) }
    var showSetup by remember { mutableStateOf(false) }

    Scaffold { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            // Layer 1: Map (Background) - Always present to maintain state
            MapComposable(mapView = mapView, events = events, clusters = clusters)
            
            // Layer 1.5: White background for Logs (if showing)
            if (showLogs) {
                Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background))
            }

            // Layer 2: Setup Screen Overlay
            if (showSetup) {
                Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).zIndex(10f)) {
                    SetupScreen(onSaveComplete = { showSetup = false })
                }
            }
            
            // Layer 3: Main UI (Hidden if Setup is shown)
            if (!showSetup) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Top Bar with Settings
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Invisible spacer to balance the settings icon
                        Spacer(modifier = Modifier.size(48.dp))
                        
                        if (!showLogs) {
                            // Title or Fuel Gauge could go here, but Fuel Gauge is below
                        }
                        
                        IconButton(onClick = { showSetup = true }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Settings",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    if (!showLogs) {
                        FuelGauge(currentCp = currentCp, modifier = Modifier.padding(top = 0.dp))
                        Spacer(modifier = Modifier.weight(1f))
                    } else {
                        Text(
                            text = "Event Log",
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                        LogList(events = events, modifier = Modifier.weight(1f))
                    }
                    
                    // Bottom Controls
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (!showLogs) {
                            DebugPanel(
                                onInjectSmoke = { viewModel.logSmoke() },
                                onInjectNrt = { viewModel.logNrt() },
                                onTimeDilationChange = { viewModel.setTimeDilation(it) },
                                onSeedData = { viewModel.seedData() },
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                        }
                        
                        Button(
                            onClick = { showLogs = !showLogs },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (showLogs) "Show Map" else "View Logs")
                        }
                    }
                }
            }
        }
    }
}
