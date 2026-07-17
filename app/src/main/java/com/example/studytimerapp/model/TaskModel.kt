package com.example.studytimerapp.model

data class TaskModel(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
    val category: String = "General",
    val createdAt: Long = System.currentTimeMillis()
)