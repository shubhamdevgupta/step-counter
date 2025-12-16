package com.shubhamdev.stepcounter.data.repository

import com.shubhamdev.stepcounter.R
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

            // ---- SAFETY ----
            if (stepsList.isEmpty()) {
                return@map AchievementsData(
                    badges = emptyBadges(),
                    totalDistance = 0.0
                )
            }

            val totalSteps = stepsList.sumOf { it.steps }
            val maxStepsInDay = stepsList.maxOfOrNull { it.steps } ?: 0
            val totalDistanceKm = stepsList.sumOf { it.distance }

            // TODO: Replace with real streak logic later
            val streakDays = calculateFakeStreak(stepsList.size)

            AchievementsData(
                badges = buildBadges(
                    totalSteps = totalSteps,
                    maxStepsInDay = maxStepsInDay,
                    streak = streakDays,
                    distanceKm = totalDistanceKm
                ),
                totalDistance = totalDistanceKm
            )
        }
    }

    // ---------------- PRIVATE HELPERS ----------------

    private fun buildBadges(
        totalSteps: Int,
        maxStepsInDay: Int,
        streak: Int,
        distanceKm: Double
    ): List<Badge> {
        return listOf(

            Badge(
                id = "first_5k",
                title = "First 5,000",
                description = "Earned when you reach 5,000 steps",
                unlocked = totalSteps >= 5_000,
                progress = (totalSteps / 5_000f).coerceIn(0f, 1f),
                iconRes = R.drawable.footstep
            ),

            Badge(
                id = "10k_day",
                title = "10K Day",
                description = "10,000 steps in a single day",
                unlocked = maxStepsInDay >= 10_000,
                progress = (maxStepsInDay / 10_000f).coerceIn(0f, 1f),
                iconRes = R.drawable.fire
            ),

            Badge(
                id = "7_day_streak",
                title = "7-Day Streak",
                description = "Walk for 7 days in a row",
                unlocked = streak >= 7,
                progress = (streak / 7f).coerceIn(0f, 1f),
                iconRes = R.drawable.calendar
            ),

            Badge(
                id = "early_bird",
                title = "Early Bird",
                description = "Walk before 7 AM",
                unlocked = false, // hook with time logic later
                progress = 0.3f,
                iconRes = R.drawable.rising_sun
            ),

            Badge(
                id = "marathoner",
                title = "Marathoner",
                description = "Walk 42 KM total",
                unlocked = distanceKm >= 42.0,
                progress = (distanceKm.toFloat() / 42f).coerceIn(0f, 1f),
                iconRes = R.drawable.mountain
            ),

            Badge(
                id = "long_walk",
                title = "Long Walk",
                description = "Walk for 60 minutes",
                unlocked = false,
                progress = 0.75f,
                iconRes = R.drawable.stopwatch
            )
        )
    }

    private fun emptyBadges(): List<Badge> {
        return listOf(
            Badge(
                id = "start",
                title = "Let’s Start!",
                description = "Take your first steps today",
                unlocked = false,
                progress = 0f,
                iconRes = R.drawable.ic_walk
            )
        )
    }

    // Temporary streak logic (replace later)
    private fun calculateFakeStreak(days: Int): Int {
        return days.coerceAtMost(7)
    }
}
