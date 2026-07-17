package com.example.studytimerapp.repo

import com.example.studytimerapp.model.SessionModel

interface SessionRepo {
    fun saveSession(userId: String, session: SessionModel, callback: (Boolean, String) -> Unit)
    fun getSessions(userId: String, callback: (List<SessionModel>?, Boolean, String) -> Unit)
}
