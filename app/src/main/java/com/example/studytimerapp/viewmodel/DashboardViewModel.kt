package com.example.studytimerapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.studytimerapp.model.TimerModel
import com.example.studytimerapp.model.UserModel
import com.example.studytimerapp.repo.TimerRepo
import com.example.studytimerapp.repo.TimerRepoImpl
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.text.SimpleDateFormat
import java.util.Date

class DashboardViewModel(
    private val timerRepo: TimerRepo = TimerRepoImpl()
) : ViewModel() {

    private val db = FirebaseDatabase.getInstance().reference

    private val _user = MutableStateFlow<UserModel?>(null)
    val user: StateFlow<UserModel?> = _user

    private val _todayMinutes = MutableStateFlow(0)
    val todayMinutes: StateFlow<Int> = _todayMinutes

    private val _dailyGoal = MutableStateFlow(120)
    val dailyGoal: StateFlow<Int> = _dailyGoal

    fun loadData() {
        val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return

        db.child("users").child(uid).get()
            .addOnSuccessListener { snapshot ->
                _user.value = snapshot.getValue(UserModel::class.java)
            }

        val today = SimpleDateFormat("yyyy-MM-dd").format(Date())

        timerRepo.getSessions(uid) { success, sessions, _ ->
            if (success) {
                _todayMinutes.value = sessions
                    .filter { it.date == today }
                    .sumOf { it.durationMinutes }
                    .toInt()
            }
        }
    }
}