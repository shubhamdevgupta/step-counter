package com.shubhamdev.stepcounter.core.di

import com.shubhamdev.stepcounter.data.repository.AchievementsRepositoryImpl
import com.shubhamdev.stepcounter.data.repository.StepRepositoryImpl
import com.shubhamdev.stepcounter.domain.repository.AchievementsRepository
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindStepRepository(
        impl: StepRepositoryImpl
    ): StepRepository
    @Binds
    @Singleton
    abstract fun bindAchievementRepository(
        impl: AchievementsRepositoryImpl
    ): AchievementsRepository
}
