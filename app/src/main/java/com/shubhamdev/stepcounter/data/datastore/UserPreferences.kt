package com.shubhamdev.stepcounter.data.datastore


data class UserPreferences(
    val dailyGoal: Int = 6000,
    val height: Double = 170.0,
    val weight: Double = 60.0,
    val unitKm: Boolean = true,
    val vibration: Boolean = true,
    val notifications: Boolean = true
)

