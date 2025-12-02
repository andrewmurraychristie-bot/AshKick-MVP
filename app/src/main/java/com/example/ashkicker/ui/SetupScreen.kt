package com.example.ashkicker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.ashkicker.data.UserBioProfile

@Composable
fun SetupScreen(
    onSaveComplete: () -> Unit,
    viewModel: SetupViewModel = hiltViewModel()
) {
    val profile by viewModel.profile.collectAsState()
    
    // Local state for inputs
    var weightInput by remember { mutableStateOf("") }
    var keInput by remember { mutableStateOf("") }
    var isCalibration by remember { mutableStateOf(true) }

    // Initialize state when profile loads
    LaunchedEffect(profile) {
        profile?.let {
            // Estimate weight from Ke if needed, or just use defaults
            // For now, let's just default to 70kg if null
            weightInput = "70.0" 
            keInput = it.currentKe.toString()
            isCalibration = it.isCalibrationMode
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bio-Calibration",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = weightInput,
            onValueChange = { weightInput = it },
            label = { Text("Weight (kg)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = keInput,
            onValueChange = { keInput = it },
            label = { Text("Elimination Rate (ke) [0.01 - 0.1]") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
             colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Calibration Mode",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            Switch(
                checked = isCalibration,
                onCheckedChange = { isCalibration = it }
            )
        }
        Text(
            text = "In calibration mode, NRT prompts are suppressed while we learn your baseline.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                val weight = weightInput.toDoubleOrNull() ?: 70.0
                val ke = keInput.toDoubleOrNull() ?: 0.04
                viewModel.saveProfile(weight, ke, isCalibration)
                onSaveComplete()
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Save Profile")
        }
    }
}
