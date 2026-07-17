package com.example.studytimerapp.viewmodel

import com.example.studytimerapp.repo.UserRepo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.doAnswer
import org.mockito.kotlin.eq
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class UserViewModelTest {

    @Test
    fun login_success_test() {
        val repo = mock<UserRepo>()
        val viewModel = UserViewModel(repo)

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(2)
            callback(true, "Login success")
            null
        }.`when`(repo).loginUser(eq("test@gmail.com"), eq("123456"), any())

        viewModel.login("test@gmail.com", "123456")

        assertTrue(viewModel.authState is AuthState.Success)
        assertEquals("Login success", (viewModel.authState as AuthState.Success).message)

        verify(repo).loginUser(eq("test@gmail.com"), eq("123456"), any())
    }

    @Test
    fun login_failure_test() {
        val repo = mock<UserRepo>()
        val viewModel = UserViewModel(repo)

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(2)
            callback(false, "Invalid credentials")
            null
        }.`when`(repo).loginUser(eq("test@gmail.com"), eq("wrong_pass"), any())

        viewModel.login("test@gmail.com", "wrong_pass")

        assertTrue(viewModel.authState is AuthState.Error)
        assertEquals("Invalid credentials", (viewModel.authState as AuthState.Error).message)

        verify(repo).loginUser(eq("test@gmail.com"), eq("wrong_pass"), any())
    }

    @Test
    fun register_success_test() {
        val repo = mock<UserRepo>()
        val viewModel = UserViewModel(repo)

        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(3)
            callback(true, "Registration success")
            null
        }.`when`(repo).registerUser(eq("Test User"), eq("test@gmail.com"), eq("123456"), any())

        viewModel.register("Test User", "test@gmail.com", "123456")

        assertTrue(viewModel.authState is AuthState.Success)
        assertEquals("Registration success", (viewModel.authState as AuthState.Success).message)

        verify(repo).registerUser(eq("Test User"), eq("test@gmail.com"), eq("123456"), any())
    }

    @Test
    fun forgotPassword_success_test() {
        val repo = mock<UserRepo>()
        val viewModel = UserViewModel(repo)
        val email = "test@gmail.com"

        // Mock email registration check
        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean) -> Unit>(1)
            callback(true)
            null
        }.`when`(repo).isEmailRegistered(eq(email), any())

        // Mock password reset email send
        doAnswer { invocation ->
            val callback = invocation.getArgument<(Boolean, String) -> Unit>(1)
            callback(true, "Reset link sent")
            null
        }.`when`(repo).sendPasswordResetEmail(eq(email), any())

        viewModel.forgotPassword(email)

        assertTrue(viewModel.authState is AuthState.Success)
        assertEquals("Reset link sent", (viewModel.authState as AuthState.Success).message)

        verify(repo).isEmailRegistered(eq(email), any())
        verify(repo).sendPasswordResetEmail(eq(email), any())
    }
}
