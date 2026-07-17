package com.example.studytimerapp.model

data class UserModel(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val currentStreak: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)