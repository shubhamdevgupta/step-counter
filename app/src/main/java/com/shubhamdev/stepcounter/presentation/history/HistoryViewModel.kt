package com.shubhamdev.stepcounter.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.YearMonth
import javax.inject.Inject


data class DailySteps(val date: LocalDate, val steps: Int)

data class HistoryUiState(
    val weeklySteps: List<DailySteps> = emptyList(),
    val monthlySteps: List<DailySteps> = emptyList(),
    val weeklyTotal: Int = 0,
    val weeklyAverage: Int = 0,
    val calories: Int = 0,
    val distance: Double = 0.0,
    val bestDay: DailySteps? = null,
    val currentWeekStart: LocalDate = LocalDate.now().minusDays(6),
    val currentMonth: YearMonth = YearMonth.now(),
)

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repo: StepRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    init {
        loadWeek(_uiState.value.currentWeekStart)
        loadMonth(_uiState.value.currentMonth)
    }

    fun loadWeek(start: LocalDate) {
        viewModelScope.launch {
            val list = repo.getStepsForRange(start, start.plusDays(6))
            val total = list.sumOf { it.steps }
            val avg = if (list.isNotEmpty()) total / list.size else 0
            _uiState.update {
                it.copy(
                    weeklySteps = list,
                    weeklyTotal = total,
                    weeklyAverage = avg,
                    calories = (total * 0.04).toInt(),
                    distance = (total * 0.0008),
                    currentWeekStart = start
                )
            }
        }
    }

    fun nextWeek() {
        val nextStart = _uiState.value.currentWeekStart.plusDays(7)
        loadWeek(nextStart)
    }

    fun prevWeek() {
        val prevStart = _uiState.value.currentWeekStart.minusDays(7)
        loadWeek(prevStart)
    }

    fun loadMonth(month: YearMonth) {
        viewModelScope.launch {
            val list = repo.getStepsForMonth(month)
            val best = list.maxByOrNull { it.steps }
            _uiState.update {
                it.copy(monthlySteps = list, bestDay = best, currentMonth = month)
            }
        }
    }

    fun nextMonth() {
        val next = _uiState.value.currentMonth.plusMonths(1)
        loadMonth(next)
    }

    fun prevMonth() {
        val prev = _uiState.value.currentMonth.minusMonths(1)
        loadMonth(prev)
    }
}
