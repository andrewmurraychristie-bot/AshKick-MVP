package com.example.ashkicker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserBioProfileDao {
    @Query("SELECT * FROM user_bio_profile WHERE id = 1")
    fun getProfile(): Flow<UserBioProfile?>

    @Query("SELECT * FROM user_bio_profile WHERE id = 1")
    suspend fun getProfileSnapshot(): UserBioProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: UserBioProfile)
}
