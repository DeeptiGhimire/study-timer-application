package com.example.studytimerapp.model

data class TimerModel(
    val id: String = "",
    val subject: String = "",
    val durationMinutes: Long = 0,
    val date: String = "",       // e.g. "2026-07-13"
    val startTime: Long = 0L,    // epoch millis
    val endTime: Long = 0L       // epoch millis
)