package com.example.ashkicker.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FuelGauge(
    currentCp: Double,
    maxCp: Double = 40.0,
    modifier: Modifier = Modifier
) {
    Box(contentAlignment = Alignment.Center, modifier = modifier.size(200.dp)) {
        val primaryColor = MaterialTheme.colorScheme.primary
        
        Canvas(modifier = Modifier.matchParentSize()) {
            val sweepAngle = 240f
            val startAngle = 150f
            
            // Background Arc
            drawArc(
                color = Color.Gray.copy(alpha = 0.3f),
                startAngle = startAngle,
                sweepAngle = sweepAngle,
                useCenter = false,
                style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round)
            )
            
            // Progress Arc
            val progress = (currentCp / maxCp).coerceIn(0.0, 1.0).toFloat()
            drawArc(
                color = if (progress > 0.8f) Color.Red else primaryColor,
                startAngle = startAngle,
                sweepAngle = sweepAngle * progress,
                useCenter = false,
                style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        
        Text(
            text = "%.1f ng/mL".format(currentCp),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Preview
@Composable
fun FuelGaugePreview() {
    MaterialTheme {
        FuelGauge(currentCp = 25.0)
    }
}
