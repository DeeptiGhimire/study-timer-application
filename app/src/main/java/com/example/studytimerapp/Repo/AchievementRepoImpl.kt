package com.example.studytimerapp.repo

import com.example.studytimerapp.model.Achievement
import com.google.firebase.database.FirebaseDatabase

class AchievementRepoImpl : AchievementRepo {

    private val db = FirebaseDatabase.getInstance().reference

    private fun achievementsRef(userId: String) =
        db.child("users").child(userId).child("achievements")

    override fun getAchievements(
        userId: String,
        callback: (Boolean, List<Achievement>, String) -> Unit
    ) {
        achievementsRef(userId).get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.children.mapNotNull { it.getValue(Achievement::class.java) }
                callback(true, list, "Loaded")
            }
            .addOnFailureListener { e -> callback(false, emptyList(), e.message ?: "Failed to load achievements") }
    }

    override fun unlockAchievement(
        userId: String,
        achievementId: String,
        callback: (Boolean, String) -> Unit
    ) {
        achievementsRef(userId).child(achievementId).child("unlocked").setValue(true)
            .addOnSuccessListener { callback(true, "Achievement unlocked") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to unlock achievement") }
    }
}