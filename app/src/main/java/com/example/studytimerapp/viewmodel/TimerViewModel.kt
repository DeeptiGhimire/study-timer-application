package com.example.studytimerapp.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.studytimerapp.model.TimerModel
import com.example.studytimerapp.repo.TimerRepo
import com.example.studytimerapp.repo.TimerRepoImpl
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

sealed class TimerUiState {
    object Idle : TimerUiState()
    object Loading : TimerUiState()
    data class Error(val message: String) : TimerUiState()
}

class TimerViewModel(private val repo: TimerRepo = TimerRepoImpl()) : ViewModel() {

    var sessions by mutableStateOf<List<TimerModel>>(emptyList())
        private set

    var uiState by mutableStateOf<TimerUiState>(TimerUiState.Idle)
        private set

    var isRunning by mutableStateOf(false)
        private set

    var elapsedSeconds by mutableLongStateOf(0L)
        private set

    private var startTimeMillis: Long = 0L

    private val userId: String?
        get() = FirebaseAuth.getInstance().currentUser?.uid

    fun startTimer() {
        startTimeMillis = System.currentTimeMillis()
        isRunning = true
        elapsedSeconds = 0L
    }

    fun tick() {
        if (isRunning) {
            elapsedSeconds = (System.currentTimeMillis() - startTimeMillis) / 1000
        }
    }

    fun stopTimer(subject: String) {
        val uid = userId ?: return
        if (!isRunning) return

        val endTimeMillis = System.currentTimeMillis()
        val durationMinutes = (endTimeMillis - startTimeMillis) / 1000 / 60

        isRunning = false

        val session = TimerModel(
            subject = subject,
            durationMinutes = durationMinutes,
            date = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date()),
            startTime = startTimeMillis,
            endTime = endTimeMillis
        )

        uiState = TimerUiState.Loading
        repo.addSession(uid, session) { success, message ->
            uiState = if (success) {
                loadSessions()
                TimerUiState.Idle
            } else {
                TimerUiState.Error(message)
            }
        }
    }

    fun loadSessions() {
        val uid = userId ?: return
        uiState = TimerUiState.Loading
        repo.getSessions(uid) { success, list, message ->
            uiState = if (success) {
                sessions = list.sortedByDescending { it.startTime }
                TimerUiState.Idle
            } else {
                TimerUiState.Error(message)
            }
        }
    }

    fun deleteSession(sessionId: String) {
        val uid = userId ?: return
        repo.deleteSession(uid, sessionId) { success, message ->
            if (success) loadSessions() else uiState = TimerUiState.Error(message)
        }
    }
}