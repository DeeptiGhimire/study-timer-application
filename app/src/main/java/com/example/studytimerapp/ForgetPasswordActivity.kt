package com.example.studytimerapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studytimerapp.viewmodel.AuthState
import com.example.studytimerapp.viewmodel.UserViewModel

class ForgetPasswordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ForgotPasswordScreen(onDone = { finish() })
        }
    }
}

@Composable
fun ForgotPasswordScreen(
    userViewModel: UserViewModel = viewModel(),
    onDone: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    val state = userViewModel.authState
    val context = LocalContext.current

    LaunchedEffect(state) {
        if (state is AuthState.Success) {
            Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
        } else if (state is AuthState.Error) {
            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Reset Password", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            "Enter your email. We'll send you a link to reset your password.",
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().testTag("email_input")
        )
        Spacer(Modifier.height(16.dp))

        if (state is AuthState.Loading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    val trimmedEmail = email.trim()
                    if (trimmedEmail.isEmpty()) {
                        Toast.makeText(context, "Please enter your email", Toast.LENGTH_SHORT).show()
                    } else {
                        userViewModel.forgotPassword(trimmedEmail)
                    }
                },
                modifier = Modifier.fillMaxWidth().testTag("reset_button")
            ) {
                Text("Send Reset Link")
            }
        }

        if (state is AuthState.Success) {
            Spacer(Modifier.height(8.dp))
            Text(state.message, color = MaterialTheme.colorScheme.primary)
        }
        if (state is AuthState.Error) {
            Spacer(Modifier.height(8.dp))
            Text(state.message, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))
        TextButton(onClick = onDone, modifier = Modifier.testTag("back_button")) {
            Text("Back to Login")
        }
    }
}