package com.example.studytimerapp.repo

import com.example.studytimerapp.viewmodel.StudyTask

interface TaskRepo {
    fun addTask(userId: String, task: StudyTask, callback: (Boolean, String) -> Unit)
    fun getTasks(userId: String, callback: (List<StudyTask>?, Boolean, String) -> Unit)
    fun deleteTask(userId: String, taskId: Int, callback: (Boolean, String) -> Unit)
}
