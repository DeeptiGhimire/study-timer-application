package com.example.studytimerapp.repo

import com.example.studytimerapp.model.TimerModel
import com.google.firebase.database.FirebaseDatabase

class TimerRepoImpl : TimerRepo {

    private val db = FirebaseDatabase.getInstance().reference

    private fun sessionsRef(userId: String) =
        db.child("users").child(userId).child("sessions")

    override fun addSession(
        userId: String,
        session: TimerModel,
        callback: (Boolean, String) -> Unit
    ) {
        val ref = sessionsRef(userId).push()
        val sessionWithId = session.copy(id = ref.key ?: "")

        ref.setValue(sessionWithId)
            .addOnSuccessListener { callback(true, "Session saved") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to save session") }
    }

    override fun getSessions(
        userId: String,
        callback: (Boolean, List<TimerModel>, String) -> Unit
    ) {
        sessionsRef(userId).get()
            .addOnSuccessListener { snapshot ->
                val sessions = snapshot.children.mapNotNull { it.getValue(TimerModel::class.java) }
                callback(true, sessions, "Loaded")
            }
            .addOnFailureListener { e -> callback(false, emptyList(), e.message ?: "Failed to load sessions") }
    }

    override fun deleteSession(
        userId: String,
        sessionId: String,
        callback: (Boolean, String) -> Unit
    ) {
        sessionsRef(userId).child(sessionId).removeValue()
            .addOnSuccessListener { callback(true, "Session deleted") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to delete session") }
    }
}