package com.example.studytimerapp.repo

import com.example.studytimerapp.model.TimerModel

interface TimerRepo {
    fun addSession(
        userId: String,
        session: TimerModel,
        callback: (Boolean, String) -> Unit
    )

    fun getSessions(
        userId: String,
        callback: (Boolean, List<TimerModel>, String) -> Unit
    )

    fun deleteSession(
        userId: String,
        sessionId: String,
        callback: (Boolean, String) -> Unit
    )
}
