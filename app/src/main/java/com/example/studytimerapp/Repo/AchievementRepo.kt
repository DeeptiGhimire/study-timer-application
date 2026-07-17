package com.example.studytimerapp.repo

import com.example.studytimerapp.model.Achievement

interface AchievementRepo {
    fun getAchievements(
        userId: String,
        callback: (Boolean, List<Achievement>, String) -> Unit
    )

    fun unlockAchievement(
        userId: String,
        achievementId: String,
        callback: (Boolean, String) -> Unit
    )
}