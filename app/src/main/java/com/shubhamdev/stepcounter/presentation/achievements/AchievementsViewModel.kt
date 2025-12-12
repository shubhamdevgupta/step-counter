package com.shubhamdev.stepcounter.presentation.achievements

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shubhamdev.stepcounter.domain.repository.AchievementsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AchievementsViewModel @Inject constructor(
    private val repo: AchievementsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AchievementsState())
    val state = _state.asStateFlow()

    init {
        loadAchievements()
    }

    private fun loadAchievements() {
        viewModelScope.launch {
            repo.getAchievements().collect { data ->
                _state.value = _state.value.copy(
                    badges = data.badges,
                    unlockedCount = data.badges.count { it.unlocked },
                    lockedCount = data.badges.count { !it.unlocked },
                    latestUnlocked = data.badges.lastOrNull { it.unlocked },
                    totalDistance = data.totalDistance
                )
            }
        }
    }
}
