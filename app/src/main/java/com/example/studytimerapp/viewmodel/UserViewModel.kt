package com.example.studytimerapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.studytimerapp.repo.UserRepo
import com.example.studytimerapp.repo.UserRepoImpl

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val message: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

class UserViewModel(private val repo: UserRepo = UserRepoImpl()) : ViewModel() {

    var authState by mutableStateOf<AuthState>(AuthState.Idle)
        private set

    fun register(name: String, email: String, password: String) {
        if (name.isBlank() || email.isBlank() || password.isBlank()) {
            authState = AuthState.Error("Please fill all fields")
            return
        }
        authState = AuthState.Loading
        repo.registerUser(name, email, password) { success, message ->
            authState = if (success) AuthState.Success(message) else AuthState.Error(message)
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            authState = AuthState.Error("Please fill all fields")
            return
        }
        authState = AuthState.Loading
        repo.loginUser(email, password) { success, message ->
            authState = if (success) AuthState.Success(message) else AuthState.Error(message)
        }
    }

    fun forgotPassword(email: String) {
        if (email.isBlank()) {
            authState = AuthState.Error("Please enter your email")
            return
        }
        authState = AuthState.Loading
        
        // First check if the email is registered to provide better feedback
        repo.isEmailRegistered(email) { isRegistered ->
            if (isRegistered) {
                repo.sendPasswordResetEmail(email) { success, message ->
                    authState = if (success) AuthState.Success(message) else AuthState.Error(message)
                }
            } else {
                authState = AuthState.Error("This email is not registered. Please create an account first.")
            }
        }
    }

    fun resetState() {
        authState = AuthState.Idle
    }

    fun isLoggedIn(): Boolean = repo.getCurrentUser() != null

    fun logout() = repo.logout()
}