package com.shubhamdev.stepcounter.domain.repository

import com.shubhamdev.stepcounter.domain.model.AchievementsData
import kotlinx.coroutines.flow.Flow

interface AchievementsRepository {
    fun getAchievements(): Flow<AchievementsData>
}
