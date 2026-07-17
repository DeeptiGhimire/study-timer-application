package com.example.studytimerapp.repo

import com.example.studytimerapp.model.UserModel
import com.google.firebase.auth.FirebaseUser

interface UserRepo {
    fun registerUser(
        name: String,
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    )

    fun loginUser(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    )

    fun sendPasswordResetEmail(
        email: String,
        callback: (Boolean, String) -> Unit
    )

    fun isEmailRegistered(
        email: String,
        callback: (Boolean) -> Unit
    )

    fun getCurrentUser(): FirebaseUser?

    fun getUserProfile(
        uid: String,
        callback: (Boolean, UserModel?, String) -> Unit
    )

    fun logout()
}
