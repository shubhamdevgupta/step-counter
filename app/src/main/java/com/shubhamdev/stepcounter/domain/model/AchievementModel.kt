package com.shubhamdev.stepcounter.domain.model

data class Badge(
    val id: String,
    val title: String,
    val description: String,
    val unlocked: Boolean,
    val progress: Float,
    val iconRes: Int
)

data class AchievementsData(
    val badges: List<Badge>,
    val totalDistance: Double
)