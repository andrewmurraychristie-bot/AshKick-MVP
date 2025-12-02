package com.example.ashkicker.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ashkicker.data.EventLog
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun LogList(
    events: List<EventLog>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(events) { event ->
            LogItem(event)
        }
    }
}

@Composable
fun LogItem(event: EventLog) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = event.type.name,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = formatTime(event.timestamp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Text(
                text = "Scalar: ${event.bioavailabilityScalar}",
                style = MaterialTheme.typography.bodySmall
            )
            if (event.latitude != null && event.longitude != null) {
                Text(
                    text = "Loc: ${"%.5f".format(event.latitude)}, ${"%.5f".format(event.longitude)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Text(
                    text = "Loc: Unknown",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            // Debug fields
            Text(
                text = "PredCp: ${"%.2f".format(event.predictedCpAtEvent)} | Paradox: ${event.paradoxReason ?: "None"}",
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

private fun formatTime(timestamp: Long): String {
    return Instant.ofEpochMilli(timestamp)
        .atZone(ZoneId.systemDefault())
        .format(DateTimeFormatter.ofPattern("dd/MM HH:mm"))
}
