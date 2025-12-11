package com.shubhamdev.stepcounter.core.di

import android.content.Context
import androidx.room.Room
import com.shubhamdev.stepcounter.data.local.db.StepsDatabase
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideStepsDatabase(
        @ApplicationContext context: Context
    ): StepsDatabase {
        return Room.databaseBuilder(
            context,
            StepsDatabase::class.java,
            "steps_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideStepsDao(db: StepsDatabase) = db.stepsDao()

    @Provides
    @Singleton
    fun providePreferences(
        @ApplicationContext context: Context
    ): PreferencesManager = PreferencesManager(context)
}
