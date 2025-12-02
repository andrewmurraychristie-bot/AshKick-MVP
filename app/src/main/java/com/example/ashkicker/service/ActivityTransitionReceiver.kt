package com.example.ashkicker.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.location.ActivityTransitionResult
import com.google.android.gms.location.DetectedActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class ActivityTransitionReceiver : BroadcastReceiver() {

    // We can inject a repository or use a shared flow/bus to notify the service
    // For simplicity, let's send a broadcast back to the service or use a singleton bus
    // But since we are in Hilt, let's try to notify the service directly if bound, 
    // or just broadcast an intent that PacerService listens to.
    
    companion object {
        const val ACTION_ACTIVITY_TRANSITION = "com.example.ashkicker.ACTION_ACTIVITY_TRANSITION"
        const val EXTRA_ACTIVITY_TYPE = "EXTRA_ACTIVITY_TYPE"
        const val EXTRA_TRANSITION_TYPE = "EXTRA_TRANSITION_TYPE"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (ActivityTransitionResult.hasResult(intent)) {
            val result = ActivityTransitionResult.extractResult(intent) ?: return
            for (event in result.transitionEvents) {
                // Broadcast to PacerService
                val updateIntent = Intent(context, PacerService::class.java).apply {
                    action = ACTION_ACTIVITY_TRANSITION
                    putExtra(EXTRA_ACTIVITY_TYPE, event.activityType)
                    putExtra(EXTRA_TRANSITION_TYPE, event.transitionType)
                }
                context.startService(updateIntent)
            }
        }
    }
}
