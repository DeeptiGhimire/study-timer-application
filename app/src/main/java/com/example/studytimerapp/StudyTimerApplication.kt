package com.example.studytimerapp

import android.app.Application
import com.google.firebase.FirebaseApp

class StudyTimerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}