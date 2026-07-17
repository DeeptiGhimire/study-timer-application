package com.example.studytimerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.studytimerapp.model.Achievement
import com.example.studytimerapp.repo.AchievementRepo
import com.example.studytimerapp.repo.AchievementRepoImpl
import com.google.firebase.auth.FirebaseAuth

sealed class AchievementUiState {
    object Idle : AchievementUiState()
    object Loading : AchievementUiState()
    data class Error(val message: String) : AchievementUiState()
}

class AchievementViewModel(
    private val repo: AchievementRepo = AchievementRepoImpl(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : ViewModel() {

    var achievements by mutableStateOf<List<Achievement>>(emptyList())
        private set

    var uiState by mutableStateOf<AchievementUiState>(AchievementUiState.Idle)
        private set

    private val userId: String?
        get() = auth.currentUser?.uid

    fun loadAchievements() {
        val uid = userId ?: return
        uiState = AchievementUiState.Loading
        repo.getAchievements(uid) { success, list, message ->
            uiState = if (success) {
                achievements = list
                AchievementUiState.Idle
            } else {
                AchievementUiState.Error(message)
            }
        }
    }

    fun unlock(achievementId: String) {
        val uid = userId ?: return
        repo.unlockAchievement(uid, achievementId) { success, message ->
            if (success) loadAchievements() else uiState = AchievementUiState.Error(message)
        }
    }
}