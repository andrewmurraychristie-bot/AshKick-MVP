package com.example.ashkicker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.data.UserBioProfile
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SetupViewModel @Inject constructor(
    private val database: AppDatabase
) : ViewModel() {

    val profile: StateFlow<UserBioProfile?> = database.bioProfileDao().getProfile()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun saveProfile(weightKg: Double, ke: Double, isCalibration: Boolean) {
        viewModelScope.launch {
            // Calculate derived values (simplified for MVP)
            // Vd (Volume of Distribution) approx 1.0 L/kg for Nicotine? 
            // Actually we just store Ke for now.
            
            val newProfile = UserBioProfile(
                id = 1,
                currentKe = ke,
                mecFloor = 10.0, // Default
                cToxCeiling = 40.0, // Default
                baselineDailyCapMg = 20.0, // Default
                isCalibrationMode = isCalibration
            )
            database.bioProfileDao().insert(newProfile)
        }
    }
}
