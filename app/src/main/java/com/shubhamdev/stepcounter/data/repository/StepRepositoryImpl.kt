package com.shubhamdev.stepcounter.data.repository


import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import com.shubhamdev.stepcounter.data.local.dao.StepsDao
import com.shubhamdev.stepcounter.data.local.entity.StepEntity
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import com.shubhamdev.stepcounter.presentation.history.DailySteps
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StepRepositoryImpl @Inject constructor(
    private val stepsDao: StepsDao,
    private val prefs: PreferencesManager
) : StepRepository {

    override suspend fun updateStepsForToday(steps: Int) {
        val date = getTodayDate()
        val existing = stepsDao.getStepsByDate(date)

        val updated = existing?.copy(
            steps = steps,
            calories = calculateCalories(steps),
            distance = calculateDistance(steps)
        ) ?: StepEntity(
            date = date,
            steps = steps,
            calories = calculateCalories(steps),
            distance = calculateDistance(steps)
        )

        stepsDao.insertSteps(updated)
    }

    override fun getTodayStepsFlow(): Flow<Int> {
        return stepsDao.getAllSteps().map { list ->
            val today = getTodayDate()
            list.firstOrNull { it.date == today }?.steps ?: 0
        }
    }


    override fun getDailyGoal(): Flow<Int> {
        return prefs.dailyGoalFlow      // <- this fixes your crash
    }
    override suspend fun getTodayStepsOnce(): Int {
        val today = getTodayDate()
        return stepsDao.getStepsByDate(today)?.steps ?: 0
    }
    override suspend fun getStepsForRange(start: LocalDate, end: LocalDate): List<DailySteps> {
        return stepsDao.getStepsBetween(start.toString(), end.toString())
            .map {
                DailySteps(date = LocalDate.parse(it.date), steps = it.steps)
            }
    }

    override suspend fun getStepsForMonth(month: YearMonth): List<DailySteps> {
        val start = month.atDay(1)
        val end = month.atEndOfMonth()
        return getStepsForRange(start, end)
    }

    override suspend fun saveStepBaseline(baseline: Int) {
        prefs.saveBaseline(baseline)
    }

    override suspend fun getStepBaseline(): Int? {
        return prefs.getBaseline()
    }

    private fun calculateDistance(steps: Int): Double {
        val stepLengthMeters = 0.78 // fallback; later use prefs.userPreferencesFlow
        return steps * stepLengthMeters / 1000.0
    }

    private fun calculateCalories(steps: Int): Double {
        return steps * 0.04
    }

    private fun getTodayDate(): String = LocalDate.now().toString()
}

