package com.example.studytimerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.studytimerapp.model.Priority
import com.example.studytimerapp.model.TaskModel
import com.example.studytimerapp.repo.TaskRepo
import com.example.studytimerapp.repo.TaskRepoImpl
import com.google.firebase.auth.FirebaseAuth

sealed class TaskUiState {
    object Idle : TaskUiState()
    object Loading : TaskUiState()
    data class Error(val message: String) : TaskUiState()
}

class TaskViewModel(
    private val repo: TaskRepo = TaskRepoImpl(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : ViewModel() {

    var tasks by mutableStateOf<List<TaskModel>>(emptyList())
        private set

    var uiState by mutableStateOf<TaskUiState>(TaskUiState.Idle)
        private set

    private val userId: String?
        get() = auth.currentUser?.uid

    fun loadTasks() {
        val uid = userId ?: return
        uiState = TaskUiState.Loading
        repo.getTasks(uid) { success, list, message ->
            uiState = if (success) {
                tasks = list
                TaskUiState.Idle
            } else {
                TaskUiState.Error(message)
            }
        }
    }

    fun addTask(title: String, priority: Priority, category: String) {
        val uid = userId ?: return
        if (title.isBlank()) {
            uiState = TaskUiState.Error("Title required")
            return
        }
        repo.addTask(uid, TaskModel(title = title, priority = priority, category = category)) { success, message ->
            if (success) loadTasks() else uiState = TaskUiState.Error(message)
        }
    }

    fun updateTask(task: TaskModel) {
        val uid = userId ?: return
        repo.updateTask(uid, task) { success, message ->
            if (success) loadTasks() else uiState = TaskUiState.Error(message)
        }
    }

    fun toggleComplete(task: TaskModel) {
        updateTask(task.copy(isCompleted = !task.isCompleted))
    }

    fun deleteTask(taskId: String) {
        val uid = userId ?: return
        repo.deleteTask(uid, taskId) { success, message ->
            if (success) loadTasks() else uiState = TaskUiState.Error(message)
        }
    }
}