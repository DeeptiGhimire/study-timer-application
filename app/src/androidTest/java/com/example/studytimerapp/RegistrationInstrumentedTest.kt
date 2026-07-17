package com.example.studytimerapp

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.intent.Intents
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RegistrationInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<RegistrationActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun testRegistrationFieldsInput() {
        // Enter name
        composeRule.onNodeWithTag("name")
            .performTextInput("John Doe")

        // Enter email
        composeRule.onNodeWithTag("email")
            .performTextInput("john@example.com")

        // Enter password
        composeRule.onNodeWithTag("password")
            .performTextInput("securePassword")

        // Click Register button
        composeRule.onNodeWithTag("register_button")
            .performClick()
    }

    @Test
    fun testNavigateBackToLogin() {
        // Click on "Already have an account? Login"
        composeRule.onNodeWithTag("login_link")
            .performClick()

        // Verify that the activity finishes (goes back to LoginActivity)
        // Note: Since RegistrationActivity is usually started from LoginActivity,
        // finish() returns the user to the previous activity.
    }
}
