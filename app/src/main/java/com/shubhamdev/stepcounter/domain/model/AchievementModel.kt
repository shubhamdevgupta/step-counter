package com.shubhamdev.stepcounter.domain.model

data class Badge(
    val id: Int,
    val title: String,
    val description: String,
    val unlocked: Boolean = false,
    /**
     * progress: 0.0 .. 1.0
     * used for showing partial progress on locked badges (e.g. 0.6 = 60%)
     */
    val progress: Float = 0f
)

data class AchievementsData(
    val badges: List<Badge> = emptyList(),
    val totalDistance: Double = 0.0
)