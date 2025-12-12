package com.shubhamdev.stepcounter.data.repository

import com.shubhamdev.stepcounter.data.local.dao.StepsDao
import com.shubhamdev.stepcounter.domain.model.AchievementsData
import com.shubhamdev.stepcounter.domain.model.Badge
import com.shubhamdev.stepcounter.domain.repository.AchievementsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AchievementsRepositoryImpl @Inject constructor(
    private val stepsDao: StepsDao
) : AchievementsRepository {

    override fun getAchievements(): Flow<AchievementsData> {
        return stepsDao.getAllSteps().map { stepsList ->

            val totalDistance = stepsList.sumOf { it.distance }

            val badges = listOf(
                Badge(
                    id = 1,
                    title = "First 5,000",
                    description = "Earned when you reach 5k steps",
                    unlocked = stepsList.any { it.steps >= 5000 },
                    progress = (stepsList.maxOfOrNull { it.steps } ?: 0) / 5000f
                ),
                Badge(
                    id = 2,
                    title = "7-Day Streak",
                    description = "Walk for 7 days in a row",
                    unlocked = false, // dynamic streak logic later
                    progress = 0.6f
                )
            )

            AchievementsData(
                badges = badges,
                totalDistance = totalDistance
            )
        }
    }
}
