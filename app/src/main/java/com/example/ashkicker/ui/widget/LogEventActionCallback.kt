package com.example.ashkicker.ui.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.data.EventLog
import com.example.ashkicker.data.EventType
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LogEventActionCallback : ActionCallback {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface LogEventEntryPoint {
        fun getDatabase(): AppDatabase
    }

    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        val typeStr = parameters[ActionParameters.Key<String>("event_type")] ?: return
        val type = if (typeStr == "SMOKE") EventType.SMOKE else EventType.NRT

        val entryPoint = EntryPointAccessors.fromApplication(
            context.applicationContext,
            LogEventEntryPoint::class.java
        )
        val database = entryPoint.getDatabase()

        // We need to handle Time Dilation if we want it to match the app's behavior
        // But the widget runs in a separate process/context potentially.
        // For now, let's just use real time or try to read the prefs.
        val sharedPrefs = androidx.preference.PreferenceManager.getDefaultSharedPreferences(context)
        val virtualOffset = sharedPrefs.getLong("debug_virtual_offset", 0L)
        val timestamp = System.currentTimeMillis() + virtualOffset

        val event = EventLog(
            timestamp = timestamp,
            secondsFromWeekStart = 0,
            type = type,
            predictedCpAtEvent = 0.0,
            latitude = null, // Widget doesn't have easy location access without more permission work
            longitude = null
        )

        // Insert on IO thread
        CoroutineScope(Dispatchers.IO).launch {
            database.eventLogDao().insert(event)
        }.join()
    }
}
