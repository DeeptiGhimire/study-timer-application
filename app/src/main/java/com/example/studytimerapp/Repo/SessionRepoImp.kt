package com.example.studytimerapp.repo

import com.example.studytimerapp.model.SessionModel
import com.google.firebase.firestore.FirebaseFirestore

class SessionRepoImp : SessionRepo {
    private val db = FirebaseFirestore.getInstance()

    override fun saveSession(userId: String, session: SessionModel, callback: (Boolean, String) -> Unit) {
        db.collection("users").document(userId).collection("sessions")
            .document(session.sessionId)
            .set(session)
            .addOnSuccessListener { callback(true, "Session saved") }
            .addOnFailureListener { callback(false, it.message ?: "Error saving session") }
    }

    override fun getSessions(userId: String, callback: (List<SessionModel>?, Boolean, String) -> Unit) {
        db.collection("users").document(userId).collection("sessions")
            .orderBy("timestamp", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { querySnapshot ->
                val sessions = querySnapshot.documents.mapNotNull { it.toObject(SessionModel::class.java) }
                callback(sessions, true, "Success")
            }
            .addOnFailureListener { callback(null, false, it.message ?: "Error fetching sessions") }
    }
}
