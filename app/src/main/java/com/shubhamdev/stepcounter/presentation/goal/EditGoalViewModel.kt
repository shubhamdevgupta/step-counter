package com.shubhamdev.stepcounter.presentation.goal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EditGoalState(
    val goal: Int = 10000,
    val weight: Int = 70,
    val stepLength: Int = 76
)

@HiltViewModel
class EditGoalViewModel @Inject constructor(
    private val prefs: PreferencesManager
) : ViewModel() {

    private val _state = MutableStateFlow(EditGoalState())
    val state: StateFlow<EditGoalState> = _state

    init {
        viewModelScope.launch {
            prefs.userPreferencesFlow.collect { user ->
                _state.value = EditGoalState(
                    goal = user.dailyGoal,
                    weight = user.weight.toInt(),
                    stepLength = (user.height / 2).toInt()
                )
            }
        }
    }

    fun saveGoal(goal: Int, weight: Int, stepLength: Int) {
        viewModelScope.launch {
            prefs.updateDailyGoal(goal)
            prefs.updateWeight(weight.toDouble())
            prefs.updateHeight(stepLength * 2.0)
        }
    }
}
