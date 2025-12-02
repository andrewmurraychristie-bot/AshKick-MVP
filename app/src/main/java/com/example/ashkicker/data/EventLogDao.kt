package com.example.ashkicker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EventLogDao {
    @Insert
    suspend fun insert(event: EventLog)

    @androidx.room.Update
    suspend fun update(event: EventLog)

    @androidx.room.Update
    suspend fun updateAll(events: List<EventLog>)

    @Query("SELECT * FROM event_log ORDER BY timestamp DESC")
    fun getAllEvents(): Flow<List<EventLog>>

    @Query("SELECT * FROM event_log ORDER BY timestamp DESC")
    suspend fun getAllEventsSnapshot(): List<EventLog>
}
