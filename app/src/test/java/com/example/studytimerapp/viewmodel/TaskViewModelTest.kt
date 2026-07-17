package com.example.studytimerapp.viewmodel

import com.example.studytimerapp.model.Priority
import com.example.studytimerapp.model.TaskModel
import com.example.studytimerapp.repo.TaskRepo
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class   TaskViewModelTest {

    @Test
    fun loadTasks_success_test() {
        val repo = mock<TaskRepo>()
        val auth = mock<FirebaseAuth>()
        val firebaseUser = mock<FirebaseUser>()
        
        whenever(auth.currentUser).thenReturn(firebaseUser)
        whenever(firebaseUser.uid).thenReturn("test_uid")
        
        val viewModel = TaskViewModel(repo, auth)
        val expectedTasks = listOf(TaskModel(id = "1", title = "Task 1"))

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, List<TaskModel>, String) -> Unit>(1)
            callback(true, expectedTasks, "Loaded")
            null
        }.`when`(repo).getTasks(eq("test_uid"), any())

        viewModel.loadTasks()

        assertEquals(expectedTasks, viewModel.tasks)
        assertTrue(viewModel.uiState is TaskUiState.Idle)
        verify(repo).getTasks(eq("test_uid"), any())
    }

    @Test
    fun addTask_success_test() {
        val repo = mock<TaskRepo>()
        val auth = mock<FirebaseAuth>()
        val firebaseUser = mock<FirebaseUser>()
        
        whenever(auth.currentUser).thenReturn(firebaseUser)
        whenever(firebaseUser.uid).thenReturn("test_uid")
        
        val viewModel = TaskViewModel(repo, auth)

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(2)
            callback(true, "Success")
            null
        }.`when`(repo).addTask(eq("test_uid"), any(), any())

        // Mock subsequent loadTasks call that happens on success
        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, List<TaskModel>, String) -> Unit>(1)
            callback(true, emptyList(), "Success")
            null
        }.`when`(repo).getTasks(eq("test_uid"), any())

        viewModel.addTask("New Task", Priority.HIGH, "Work")

        verify(repo).addTask(eq("test_uid"), any(), any())
        verify(repo).getTasks(eq("test_uid"), any())
    }

    @Test
    fun addTask_emptyTitle_error_test() {
        val repo = mock<TaskRepo>()
        val auth = mock<FirebaseAuth>()
        val firebaseUser = mock<FirebaseUser>()
        
        whenever(auth.currentUser).thenReturn(firebaseUser)
        whenever(firebaseUser.uid).thenReturn("test_uid")
        
        val viewModel = TaskViewModel(repo, auth)

        viewModel.addTask("", Priority.MEDIUM, "General")

        assertTrue(viewModel.uiState is TaskUiState.Error)
        assertEquals("Title required", (viewModel.uiState as TaskUiState.Error).message)
    }

    @Test
    fun updateTask_success_test() {
        val repo = mock<TaskRepo>()
        val auth = mock<FirebaseAuth>()
        val firebaseUser = mock<FirebaseUser>()
        
        whenever(auth.currentUser).thenReturn(firebaseUser)
        whenever(firebaseUser.uid).thenReturn("test_uid")
        
        val viewModel = TaskViewModel(repo, auth)
        val task = TaskModel(id = "1", title = "Updated Task")

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(2)
            callback(true, "Updated")
            null
        }.`when`(repo).updateTask(eq("test_uid"), eq(task), any())

        // Mock subsequent loadTasks call
        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, List<TaskModel>, String) -> Unit>(1)
            callback(true, listOf(task), "Success")
            null
        }.`when`(repo).getTasks(eq("test_uid"), any())

        viewModel.updateTask(task)

        verify(repo).updateTask(eq("test_uid"), eq(task), any())
        verify(repo).getTasks(eq("test_uid"), any())
    }

    @Test
    fun deleteTask_success_test() {
        val repo = mock<TaskRepo>()
        val auth = mock<FirebaseAuth>()
        val firebaseUser = mock<FirebaseUser>()
        
        whenever(auth.currentUser).thenReturn(firebaseUser)
        whenever(firebaseUser.uid).thenReturn("test_uid")
        
        val viewModel = TaskViewModel(repo, auth)
        val taskId = "1"

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(2)
            callback(true, "Deleted")
            null
        }.`when`(repo).deleteTask(eq("test_uid"), eq(taskId), any())

        // Mock subsequent loadTasks call
        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, List<TaskModel>, String) -> Unit>(1)
            callback(true, emptyList(), "Success")
            null
        }.`when`(repo).getTasks(eq("test_uid"), any())

        viewModel.deleteTask(taskId)

        verify(repo).deleteTask(eq("test_uid"), eq(taskId), any())
        verify(repo).getTasks(eq("test_uid"), any())
    }
}
