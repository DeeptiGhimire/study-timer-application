package com.example.studytimerapp.repo

import com.example.studytimerapp.model.TimerModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class TimerRepoImpl : TimerRepo {
    private val db = FirebaseFirestore.getInstance()

    override fun addSession(
        userId: String,
        session: TimerModel,
        callback: (Boolean, String) -> Unit
    ) {
        val docRef = db.collection("users").document(userId).collection("sessions").document()
        val sessionWithId = session.copy(id = docRef.id)
        docRef.set(sessionWithId)
            .addOnSuccessListener { callback(true, "Session saved") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to save session") }
    }

    override fun getSessions(
        userId: String,
        callback: (Boolean, List<TimerModel>, String) -> Unit
    ) {
        db.collection("users").document(userId).collection("sessions")
            .orderBy("startTime", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                val sessions = result.toObjects(TimerModel::class.java)
                callback(true, sessions, "Success")
            }
            .addOnFailureListener { e ->
                callback(false, emptyList(), e.message ?: "Failed to fetch sessions")
            }
    }

    override fun deleteSession(
        userId: String,
        sessionId: String,
        callback: (Boolean, String) -> Unit
    ) {
        db.collection("users").document(userId).collection("sessions").document(sessionId)
            .delete()
            .addOnSuccessListener { callback(true, "Session deleted") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to delete session") }
    }
}
