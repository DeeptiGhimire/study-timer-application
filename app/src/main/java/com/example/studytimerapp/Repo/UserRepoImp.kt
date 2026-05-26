package com.example.studytimerapp.Repo

import com.example.studytimerapp.model.UserModel

class UserRepoImp {



    interface UserRepo {

        fun register(
            email: String,
            password: String,
            callback: (Boolean, String, String) -> Unit
        )

        fun login(
            email: String,
            password: String,
            callback: (Boolean, String, String) -> Unit
        )

        fun addUserToDatabase(
            userId: String,
            model: UserModel,
            callback: (Boolean, String) -> Unit
        )

        fun forgotPassword(
            email: String,
            callback: (Boolean, String) -> Unit
        )

        fun logout()

        fun getCurrentUser(): String?
    }
}