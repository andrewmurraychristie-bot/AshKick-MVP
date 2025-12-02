package com.example.ashkicker.di

import android.content.Context
import com.example.ashkicker.data.AppDatabase
import com.example.ashkicker.data.EventDao
import com.example.ashkicker.data.EventLogDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    fun provideEventDao(database: AppDatabase): EventDao {
        return database.eventDao()
    }

    @Provides
    fun provideEventLogDao(database: AppDatabase): EventLogDao {
        return database.eventLogDao()
    }
}
