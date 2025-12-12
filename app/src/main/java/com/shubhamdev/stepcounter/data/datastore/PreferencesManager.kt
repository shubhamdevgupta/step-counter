package com.shubhamdev.stepcounter.data.datastore


import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

private val Context.dataStore by preferencesDataStore("step_preferences")

class PreferencesManager(private val context: Context) {

    companion object {
        val DAILY_GOAL = intPreferencesKey("daily_goal")
        val HEIGHT = doublePreferencesKey("height")
        val WEIGHT = doublePreferencesKey("weight")

        val UNIT_KM = booleanPreferencesKey("unit_km")
        val VIBRATION = booleanPreferencesKey("vibration")
        val NOTIFICATIONS = booleanPreferencesKey("notifications")
        val STEP_BASELINE = intPreferencesKey("step_baseline")

    }

    val userPreferencesFlow: Flow<UserPreferences> =
        context.dataStore.data.map { prefs ->
            UserPreferences(
                dailyGoal = prefs[DAILY_GOAL] ?: 6000,
                height = prefs[HEIGHT] ?: 170.0,
                weight = prefs[WEIGHT] ?: 60.0,
                unitKm = prefs[UNIT_KM] ?: true,
                vibration = prefs[VIBRATION] ?: true,
                notifications = prefs[NOTIFICATIONS] ?: true
            )
        }

    // 🔥 ADD THIS
    val dailyGoalFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[DAILY_GOAL] ?: 6000
    }

    suspend fun updateDailyGoal(goal: Int) {
        context.dataStore.edit { prefs -> prefs[DAILY_GOAL] = goal }
    }

    suspend fun updateHeight(height: Double) {
        context.dataStore.edit { prefs -> prefs[HEIGHT] = height }
    }

    suspend fun updateWeight(weight: Double) {
        context.dataStore.edit { prefs -> prefs[WEIGHT] = weight }
    }
    suspend fun setUnitKm(isKm: Boolean) {
        context.dataStore.edit { it[UNIT_KM] = isKm }
    }

    suspend fun setVibration(enabled: Boolean) {
        context.dataStore.edit { it[VIBRATION] = enabled }
    }

    suspend fun setNotifications(enabled: Boolean) {
        context.dataStore.edit { it[NOTIFICATIONS] = enabled }
    }

    private val ONBOARDING_KEY = booleanPreferencesKey("onboarding_done")

    val onboardingCompletedFlow: StateFlow<Boolean> =
        context.dataStore.data.map { it[ONBOARDING_KEY] ?: false }
            .stateIn(
                CoroutineScope(Dispatchers.IO),
                SharingStarted.Eagerly,
                false
            )

    suspend fun setOnboardingCompleted() {
        context.dataStore.edit {
            it[ONBOARDING_KEY] = true
        }
    }
    suspend fun saveBaseline(baseline: Int) {
        context.dataStore.edit { prefs -> prefs[STEP_BASELINE] = baseline }
    }

    // Return baseline or null if not present
    suspend fun getBaseline(): Int? {
        val snapshot = context.dataStore.data.first()
        return snapshot[STEP_BASELINE]
    }

    // Optional: flow if you want reactive baseline updates later
    val baselineFlow = context.dataStore.data.map { it[STEP_BASELINE] }

}
