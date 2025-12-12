package com.shubhamdev.stepcounter.presentation.achievements


import com.shubhamdev.stepcounter.domain.model.Badge

data class AchievementsState(
    val badges: List<Badge> = emptyList(),
    val unlockedCount: Int = 0,
    val lockedCount: Int = 0,
    val latestUnlocked: Badge? = null,
    val totalDistance: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null
)
