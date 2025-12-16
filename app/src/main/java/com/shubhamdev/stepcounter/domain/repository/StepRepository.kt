package com.shubhamdev.stepcounter.domain.repository

import com.shubhamdev.stepcounter.presentation.history.DailySteps
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.YearMonth

interface StepRepository {
    suspend fun updateStepsForToday(steps: Int)
    fun getTodayStepsFlow(): Flow<Int>
    fun getDailyGoal(): Flow<Int>
    suspend fun getTodayStepsOnce(): Int

    suspend fun getStepsForRange(start: LocalDate, end: LocalDate): List<DailySteps>
    suspend fun getStepsForMonth(month: YearMonth): List<DailySteps>
    // NEW - baseline helpers for sensor step counting
    suspend fun saveStepBaseline(baseline: Int)
    suspend fun getStepBaseline(): Int?
}
