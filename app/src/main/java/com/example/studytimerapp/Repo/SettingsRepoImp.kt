package com.example.studytimerapp.repo

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class SettingsRepoImp(context: Context) : SettingsRepo {
    private val prefs: SharedPreferences = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    private val _hapticsEnabled = MutableStateFlow(prefs.getBoolean("haptics_enabled", true))
    override val hapticsEnabled: StateFlow<Boolean> = _hapticsEnabled

    private val _soundsEnabled = MutableStateFlow(prefs.getBoolean("sounds_enabled", true))
    override val soundsEnabled: StateFlow<Boolean> = _soundsEnabled

    private val _focusDuration = MutableStateFlow(prefs.getInt("focus_duration", 25))
    override val focusDuration: StateFlow<Int> = _focusDuration

    private val _shortBreakDuration = MutableStateFlow(prefs.getInt("short_break_duration", 5))
    override val shortBreakDuration: StateFlow<Int> = _shortBreakDuration

    private val _longBreakDuration = MutableStateFlow(prefs.getInt("long_break_duration", 15))
    override val longBreakDuration: StateFlow<Int> = _longBreakDuration

    private val _dailyGoalMinutes = MutableStateFlow(prefs.getInt("daily_goal", 120))
    override val dailyGoalMinutes: StateFlow<Int> = _dailyGoalMinutes

    override fun setHapticsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("haptics_enabled", enabled).apply()
        _hapticsEnabled.value = enabled
    }

    override fun setSoundsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("sounds_enabled", enabled).apply()
        _soundsEnabled.value = enabled
    }

    override fun setFocusDuration(minutes: Int) {
        prefs.edit().putInt("focus_duration", minutes).apply()
        _focusDuration.value = minutes
    }

    override fun setShortBreakDuration(minutes: Int) {
        prefs.edit().putInt("short_break_duration", minutes).apply()
        _shortBreakDuration.value = minutes
    }

    override fun setLongBreakDuration(minutes: Int) {
        prefs.edit().putInt("long_break_duration", minutes).apply()
        _longBreakDuration.value = minutes
    }

    override fun setDailyGoal(minutes: Int) {
        prefs.edit().putInt("daily_goal", minutes).apply()
        _dailyGoalMinutes.value = minutes
    }
}
