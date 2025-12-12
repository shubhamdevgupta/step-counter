package com.shubhamdev.stepcounter.presentation.daily

data class DailySummaryState(
    val steps: Int = 0,
    val goal: Int = 10000,
    val calories: Int = 0,
    val distanceKm: Double = 0.0,
    val activeMinutes: Int = 0,

    val activityTimeline: List<Int> = emptyList(), // per-hour steps

    val dailyBadges: List<DailyBadge> = emptyList()
)

data class DailyBadge(
    val title: String,
    val description: String,
    val icon: Int,
    val achieved: Boolean
)
