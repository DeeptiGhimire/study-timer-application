package com.example.studytimerapp.repo

import com.example.studytimerapp.model.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.FirebaseDatabase

class UserRepoImpl : UserRepo {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance().reference

    override fun registerUser(
        name: String,
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid ?: ""
                val user = UserModel(uid = uid, fullName = name, email = email)
                db.child("users").child(uid).setValue(user)
                    .addOnSuccessListener { callback(true, "Registration successful") }
                    .addOnFailureListener { e -> callback(false, e.message ?: "Failed to save user profile") }
            }
            .addOnFailureListener { e -> callback(false, e.message ?: "Registration failed") }
    }

    override fun loginUser(
        email: String,
        password: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { callback(true, "Login successful") }
            .addOnFailureListener { e -> callback(false, e.message ?: "Login failed") }
    }

    override fun sendPasswordResetEmail(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                android.util.Log.d("FirebaseAuth", "Reset link successfully requested for: $email")
                callback(true, "Password reset email sent. Check your inbox.")
            }
            .addOnFailureListener { e ->
                android.util.Log.e("FirebaseAuth", "Reset link error: ${e.message}")
                callback(false, e.message ?: "Failed to send reset email")
            }
    }

    override fun isEmailRegistered(
        email: String,
        callback: (Boolean) -> Unit
    ) {
        // 1. Check Firebase Authentication first
        auth.fetchSignInMethodsForEmail(email)
            .addOnSuccessListener { result ->
                val methods = result.signInMethods ?: emptyList<String>()
                if (methods.isNotEmpty()) {
                    callback(true)
                } else {
                    // 2. Check Database "users" node
                    db.child("users").orderByChild("email").equalTo(email).get()
                        .addOnSuccessListener { snapshot ->
                            if (snapshot.exists()) {
                                callback(true)
                            } else {
                                // 3. Check Database ROOT (as seen in your screenshot)
                                db.orderByChild("email").equalTo(email).get()
                                    .addOnSuccessListener { rootSnapshot ->
                                        callback(rootSnapshot.exists())
                                    }
                                    .addOnFailureListener { callback(false) }
                            }
                        }
                        .addOnFailureListener { callback(false) }
                }
            }
            .addOnFailureListener {
                // Network error or restricted; fallback to DB check
                db.orderByChild("email").equalTo(email).get()
                    .addOnSuccessListener { snapshot -> callback(snapshot.exists()) }
                    .addOnFailureListener { callback(false) }
            }
    }

    override fun getCurrentUser(): FirebaseUser? = auth.currentUser

    override fun getUserProfile(
        uid: String,
        callback: (Boolean, UserModel?, String) -> Unit
    ) {
        db.child("users").child(uid).get()
            .addOnSuccessListener { snapshot ->
                val user = snapshot.getValue(UserModel::class.java)
                callback(true, user, "Success")
            }
            .addOnFailureListener { e ->
                callback(false, null, e.message ?: "Failed to get user profile")
            }
    }

    override fun logout() {
        auth.signOut()
    }
}