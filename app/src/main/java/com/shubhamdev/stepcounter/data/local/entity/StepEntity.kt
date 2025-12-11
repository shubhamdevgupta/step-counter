package com.shubhamdev.stepcounter.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_steps")
data class StepEntity(
    @PrimaryKey(autoGenerate = false)
    val date: String,            // yyyy-MM-dd
    val steps: Int,
    val calories: Double,
    val distance: Double
)