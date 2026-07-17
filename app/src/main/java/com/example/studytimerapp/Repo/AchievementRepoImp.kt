package com.example.studytimerapp.repo

import android.content.Context
import com.example.studytimerapp.database.AppDatabase
import com.example.studytimerapp.model.Achievement
import com.example.studytimerapp.model.AchievementEntity
import com.example.studytimerapp.model.AchievementType
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AchievementRepoImp(context: Context) : AchievementRepo {
    private val db = FirebaseFirestore.getInstance()
    private val achievementDao = AppDatabase.getInstance(context).achievementDao()

    override fun getAchievements(userId: String): Flow<List<Achievement>> {
        return achievementDao.getAchievements(userId).map { entities ->
            entities.map { entity ->
                Achievement(
                    id = entity.id,
                    title = entity.title,
                    description = entity.description,
                    icon = entity.icon,
                    requirementType = AchievementType.valueOf(entity.requirementType),
                    requirementValue = entity.requirementValue,
                    isUnlocked = entity.isUnlocked,
                    unlockDate = entity.unlockDate
                )
            }
        }
    }

    override suspend fun unlockAchievement(userId: String, achievementId: String) {
        val now = System.currentTimeMillis()
        achievementDao.unlockAchievement(userId, achievementId, now)
        
        // Sync to Firebase
        db.collection("users").document(userId).collection("achievements")
            .document(achievementId)
            .update("isUnlocked", true, "unlockDate", now)
    }

    override suspend fun syncAchievements(userId: String) {
        // Fetch from Firebase and update local Room
        db.collection("users").document(userId).collection("achievements")
            .get()
            .addOnSuccessListener { snapshot ->
                val entities = snapshot.documents.mapNotNull { doc ->
                    val typeStr = doc.getString("requirementType") ?: return@mapNotNull null
                    AchievementEntity(
                        id = doc.id,
                        userId = userId,
                        title = doc.getString("title") ?: "",
                        description = doc.getString("description") ?: "",
                        icon = doc.getString("icon") ?: "🏆",
                        requirementType = typeStr,
                        requirementValue = doc.getLong("requirementValue")?.toInt() ?: 0,
                        isUnlocked = doc.getBoolean("isUnlocked") ?: false,
                        unlockDate = doc.getLong("unlockDate") ?: 0L
                    )
                }
                // We'd use a coroutine scope to save this
            }
    }
}
