package com.example.studytimerapp.repo

import kotlinx.coroutines.flow.StateFlow

interface SettingsRepo {
    val hapticsEnabled: StateFlow<Boolean>
    val soundsEnabled: StateFlow<Boolean>
    val focusDuration: StateFlow<Int>
    val shortBreakDuration: StateFlow<Int>
    val longBreakDuration: StateFlow<Int>
    val dailyGoalMinutes: StateFlow<Int>

    fun setHapticsEnabled(enabled: Boolean)
    fun setSoundsEnabled(enabled: Boolean)
    fun setFocusDuration(minutes: Int)
    fun setShortBreakDuration(minutes: Int)
    fun setLongBreakDuration(minutes: Int)
    fun setDailyGoal(minutes: Int)
}
