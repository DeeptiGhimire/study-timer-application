package com.example.studytimerapp.repo

import com.example.studytimerapp.viewmodel.StudyTask
import com.google.firebase.firestore.FirebaseFirestore

class TaskRepoImp : TaskRepo {
    private val db = FirebaseFirestore.getInstance()

    override fun addTask(userId: String, task: StudyTask, callback: (Boolean, String) -> Unit) {
        db.collection("users").document(userId).collection("tasks")
            .document(task.id.toString())
            .set(task)
            .addOnSuccessListener { callback(true, "Task saved") }
            .addOnFailureListener { callback(false, it.message ?: "Error saving task") }
    }

    override fun getTasks(userId: String, callback: (List<StudyTask>?, Boolean, String) -> Unit) {
        db.collection("users").document(userId).collection("tasks")
            .get()
            .addOnSuccessListener { querySnapshot ->
                val tasks = querySnapshot.documents.mapNotNull { it.toObject(StudyTask::class.java) }
                callback(tasks, true, "Success")
            }
            .addOnFailureListener { callback(null, false, it.message ?: "Error fetching tasks") }
    }

    override fun deleteTask(userId: String, taskId: Int, callback: (Boolean, String) -> Unit) {
        db.collection("users").document(userId).collection("tasks")
            .document(taskId.toString())
            .delete()
            .addOnSuccessListener { callback(true, "Task deleted") }
            .addOnFailureListener { callback(false, it.message ?: "Error deleting task") }
    }
}
