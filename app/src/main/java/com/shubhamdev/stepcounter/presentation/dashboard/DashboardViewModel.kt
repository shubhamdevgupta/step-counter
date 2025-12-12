package com.shubhamdev.stepcounter.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.domain.repository.StepRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val steps: Int = 0,
    val goal: Int = 6000
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repo: StepRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState
    private val _isTracking = MutableStateFlow(true)
    val isTracking = _isTracking.asStateFlow()

    init {
        observeSteps()
        observeGoal()
    }

    private fun observeSteps() {
        viewModelScope.launch {
            repo.getTodayStepsFlow().collectLatest { todaySteps ->
                _uiState.value = _uiState.value.copy(steps = todaySteps)
            }
        }
    }
    fun toggleTracking() {
        _isTracking.value = !_isTracking.value
    }
    private fun observeGoal() {
        viewModelScope.launch {
            repo.getDailyGoal().collectLatest { savedGoal ->
                _uiState.value = _uiState.value.copy(goal = savedGoal)
            }
        }
    }
}
