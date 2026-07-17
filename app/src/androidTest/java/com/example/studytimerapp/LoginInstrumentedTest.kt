package com.example.studytimerapp

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<LoginActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun testNavigateToRegistration() {
        // Click on the register button
        composeRule.onNodeWithTag("register")
            .performClick()

        // Verify that RegistrationActivity is started
        Intents.intended(hasComponent(RegistrationActivity::class.java.name))
    }

    @Test
    fun testNavigateToForgotPassword() {
        // Click on the forgot password button
        composeRule.onNodeWithTag("forgot_password")
            .performClick()

        // Verify that ForgetPasswordActivity is started
        Intents.intended(hasComponent(ForgetPasswordActivity::class.java.name))
    }

    @Test
    fun testLoginFieldsInput() {
        val testEmail = "test@example.com"
        val testPassword = "password123"

        // Enter email
        composeRule.onNodeWithTag("email")
            .performTextInput(testEmail)

        // Enter password
        composeRule.onNodeWithTag("password")
            .performTextInput(testPassword)

        // Click Login
        composeRule.onNodeWithTag("login_button")
            .performClick()

        // Note: In a real test with Firebase, we might mock the ViewModel 
        // to verify navigation to DashboardActivity. 
        // For now, this verifies the interaction pattern requested.
    }
}
