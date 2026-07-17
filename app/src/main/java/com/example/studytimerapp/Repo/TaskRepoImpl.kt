package com.example.studytimerapp.repo

import com.example.studytimerapp.model.TaskModel
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class TaskRepoImpl(
    private val db: DatabaseReference = FirebaseDatabase.getInstance().reference
) : TaskRepo {

    private fun tasksRef(userId: String) =
        db.child("users").child(userId).child("tasks")

    override fun getTasks(
        userId: String,
        callback: (Boolean, List<TaskModel>, String) -> Unit
    ) {
        tasksRef(userId).get()
            .addOnSuccessListener { snapshot ->
                val tasks = snapshot.children.mapNotNull { it.getValue(TaskModel::class.java) }
                callback(true, tasks, "Loaded")
            }
            .addOnFailureListener { e -> callback(false, emptyList(), e.message ?: "Failed to load tasks") }
    }

    override fun addTask(
        userId: String,
        task: TaskModel,
        callback: (Boolean, String) -> Unit
    ) {
        val ref = tasksRef(userId).push()
        val taskWithId = task.copy(id = ref.key ?: "")

        ref.setValue(taskWithId)
            .addOnSuccessListener { callback(true, "Task added") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to add task") }
    }

    override fun updateTask(
        userId: String,
        task: TaskModel,
        callback: (Boolean, String) -> Unit
    ) {
        tasksRef(userId).child(task.id).setValue(task)
            .addOnSuccessListener { callback(true, "Task updated") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to update task") }
    }

    override fun deleteTask(
        userId: String,
        taskId: String,
        callback: (Boolean, String) -> Unit
    ) {
        tasksRef(userId).child(taskId).removeValue()
            .addOnSuccessListener { callback(true, "Task deleted") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Failed to delete task") }
    }
}