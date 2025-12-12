package com.shubhamdev.stepcounter.presentation.daily


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class DailySummaryViewModel @Inject constructor(
    private val repo: StepRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DailySummaryState())
    val state: StateFlow<DailySummaryState> = _state

    init {
        loadToday()
    }

    private fun loadToday() {
        viewModelScope.launch {

            repo.getTodayStepsFlow().collect { steps ->

                // Mock timeline data until sensors implemented
                val timeline = listOf(200, 500, 700, 300, 600, 900, 400, 200)

                val calories = (steps * 0.04).roundToInt()
                val distance = steps * 0.0008
                val minutes = (steps * 0.008).roundToInt()

                val badges = listOf(
                    DailyBadge("Goal Crusher", "Hit daily goal",
                        icon = com.shubhamdev.stepcounter.R.drawable.fire,
                        achieved = steps >= _state.value.goal
                    ),
                    DailyBadge("Early Bird", "Active before 8am",
                        icon = com.shubhamdev.stepcounter.R.drawable.sun,
                        achieved = true // sample
                    )
                )

                _state.value = _state.value.copy(
                    steps = steps,
                    calories = calories,
                    distanceKm = distance,
                    activeMinutes = minutes,
                    activityTimeline = timeline,
                    dailyBadges = badges
                )
            }
        }
    }
}
