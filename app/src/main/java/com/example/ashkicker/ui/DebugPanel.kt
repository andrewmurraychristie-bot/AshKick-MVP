package com.example.ashkicker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DebugPanel(
    onInjectSmoke: () -> Unit,
    onInjectNrt: () -> Unit,
    onTimeDilationChange: (Float) -> Unit,
    onSeedData: () -> Unit,
    modifier: Modifier = Modifier
) {
    var timeDilation by remember { mutableFloatStateOf(1f) }

    Card(modifier = modifier.fillMaxWidth().padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Debug Controls", style = MaterialTheme.typography.titleMedium)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row {
                Button(onClick = onInjectSmoke, modifier = Modifier.weight(1f)) {
                    Text("Smoke (1mg)")
                }
                Button(onClick = onInjectNrt, modifier = Modifier.weight(1f)) {
                    Text("NRT (4mg)")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("Time Dilation: ${"%.1f".format(timeDilation)}x")
            Slider(
                value = timeDilation,
                onValueChange = { 
                    timeDilation = it
                    onTimeDilationChange(it)
                },
                valueRange = 1f..100f
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(onClick = onSeedData, modifier = Modifier.fillMaxWidth()) {
                Text("Seed 2 Months Data")
            }
        }
    }
}
