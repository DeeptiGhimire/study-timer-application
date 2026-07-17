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
class ForgetPasswordInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<ForgetPasswordActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun testResetPasswordEmailInput() {
        // Enter email for reset
        composeRule.onNodeWithTag("email_input")
            .performTextInput("reset@example.com")

        // Click Send Reset Link button
        composeRule.onNodeWithTag("reset_button")
            .performClick()
    }

    @Test
    fun testNavigateBackToLogin() {
        // Click on "Back to Login"
        composeRule.onNodeWithTag("back_button")
            .performClick()

        // Verify that the activity finishes
    }
}
