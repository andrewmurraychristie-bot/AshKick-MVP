package com.example.ashkicker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ashkicker.data.EventEntity
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class EventLogAdapter : RecyclerView.Adapter<EventLogAdapter.EventViewHolder>() {

    private var events: List<EventEntity> = emptyList()
    private val timeFormatter = DateTimeFormatter.ofPattern("MMM dd, HH:mm")

    fun submitList(newEvents: List<EventEntity>) {
        events = newEvents
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event_log, parent, false)
        return EventViewHolder(view)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(events[position])
    }

    override fun getItemCount(): Int = events.size

    inner class EventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textType: TextView = itemView.findViewById(R.id.textType)
        private val textTime: TextView = itemView.findViewById(R.id.textTime)
        private val textDetails: TextView = itemView.findViewById(R.id.textDetails)
        private val textLocation: TextView = itemView.findViewById(R.id.textLocation)

        fun bind(event: EventEntity) {
            textType.text = event.type
            
            val dateTime = LocalDateTime.ofInstant(
                java.time.Instant.ofEpochMilli(event.timestamp), 
                ZoneId.systemDefault()
            )
            textTime.text = dateTime.format(timeFormatter)

            textDetails.text = "Label: ${event.label}\nDose: ${event.doseMg}mg | Lag: ${event.lagMin}m"
            
            if (event.latitude != null && event.longitude != null) {
                textLocation.text = "Loc: %.4f, %.4f".format(event.latitude, event.longitude)
                textLocation.visibility = View.VISIBLE
            } else {
                textLocation.visibility = View.GONE
            }

            // Color coding
            val color = when(event.type) {
                "SMOKE" -> android.graphics.Color.parseColor("#CF6679") // Red
                "NRT" -> android.graphics.Color.parseColor("#03DAC6") // Teal
                else -> android.graphics.Color.WHITE
            }
            textType.setTextColor(color)
        }
    }
}
