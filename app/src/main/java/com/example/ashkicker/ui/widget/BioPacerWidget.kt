package com.example.ashkicker.ui.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.height
import androidx.glance.layout.width
import androidx.glance.layout.Row
import androidx.glance.Button
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.action.actionParametersOf
import androidx.glance.action.ActionParameters
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class BioPacerWidget : GlanceAppWidget() {

    override val stateDefinition = androidx.glance.state.PreferencesGlanceStateDefinition

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val prefs = androidx.glance.currentState<androidx.datastore.preferences.core.Preferences>()
            val currentCp = prefs[doublePreferencesKey("current_cp")] ?: 0.0

            BioPacerWidgetContent(currentCp)
        }
    }

    companion object {
        fun doublePreferencesKey(name: String) = androidx.datastore.preferences.core.doublePreferencesKey(name)
    }

    @Composable
    fun BioPacerWidgetContent(cp: Double) {
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "BioPacer",
                style = TextStyle(color = ColorProvider(Color.Gray))
            )
            Text(
                text = "%.2f".format(cp),
                style = TextStyle(
                    color = ColorProvider(Color.Green),
                    fontSize = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp)
                )
            )
            Text(
                text = "ng/mL",
                style = TextStyle(color = ColorProvider(Color.Gray))
            )
            
            androidx.glance.layout.Spacer(modifier = GlanceModifier.height(8.dp))
            
            Row {
                Button(
                    text = "Smoke",
                    onClick = actionRunCallback<LogEventActionCallback>(
                        actionParametersOf(
                            ActionParameters.Key<String>("event_type") to "SMOKE"
                        )
                    )
                )
                androidx.glance.layout.Spacer(modifier = GlanceModifier.width(8.dp))
                Button(
                    text = "NRT",
                    onClick = actionRunCallback<LogEventActionCallback>(
                        actionParametersOf(
                            ActionParameters.Key<String>("event_type") to "NRT"
                        )
                    )
                )
            }
        }
    }
}
