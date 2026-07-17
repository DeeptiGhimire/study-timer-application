package com.example.studytimerapp.repo

import com.example.studytimerapp.model.TaskModel

interface TaskRepo {
    fun addTask(userId: String, task: TaskModel, callback: (Boolean, String) -> Unit)
    fun getTasks(userId: String, callback: (Boolean, List<TaskModel>, String) -> Unit)
    fun updateTask(userId: String, task: TaskModel, callback: (Boolean, String) -> Unit)
    fun deleteTask(userId: String, taskId: String, callback: (Boolean, String) -> Unit)
}