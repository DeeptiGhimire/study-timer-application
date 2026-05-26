package com.example.studytimerapp

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ForgetPasswordActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ForgetPasswordBody()
        }
    }
}

@Composable
fun ForgetPasswordBody() {

    val context = LocalContext.current

    var email by remember {
        mutableStateOf("")
    }

    var newPassword by remember {
        mutableStateOf("")
    }

    var confirmPassword by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF001F54),
                        Color(0xFF003566),
                        Color(0xFF0A2472)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Forget Password",

                style = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),

                modifier = Modifier.padding(bottom = 30.dp)
            )

            // EMAIL
            OutlinedTextField(
                value = email,

                onValueChange = {
                    email = it
                },

                modifier = Modifier.fillMaxWidth(),

                placeholder = {
                    Text("Enter Registered Email")
                },

                shape = RoundedCornerShape(12.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // NEW PASSWORD
            OutlinedTextField(
                value = newPassword,

                onValueChange = {
                    newPassword = it
                },

                modifier = Modifier.fillMaxWidth(),

                placeholder = {
                    Text("New Password")
                },

                visualTransformation = PasswordVisualTransformation(),

                shape = RoundedCornerShape(12.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // CONFIRM PASSWORD
            OutlinedTextField(
                value = confirmPassword,

                onValueChange = {
                    confirmPassword = it
                },

                modifier = Modifier.fillMaxWidth(),

                placeholder = {
                    Text("Confirm Password")
                },

                visualTransformation = PasswordVisualTransformation(),

                shape = RoundedCornerShape(12.dp),

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // RESET BUTTON
            Button(
                onClick = {

                    val sharedPreferences =
                        context.getSharedPreferences(
                            "StudyTimer",
                            Context.MODE_PRIVATE
                        )

                    val storedEmail =
                        sharedPreferences.getString(
                            "email",
                            ""
                        )

                    if (email != storedEmail) {

                        Toast.makeText(
                            context,
                            "Email Not Found",
                            Toast.LENGTH_LONG
                        ).show()

                        return@Button
                    }

                    if (newPassword != confirmPassword) {

                        Toast.makeText(
                            context,
                            "Passwords Do Not Match",
                            Toast.LENGTH_LONG
                        ).show()

                        return@Button
                    }

                    val editor = sharedPreferences.edit()

                    editor.putString(
                        "password",
                        newPassword
                    )

                    editor.apply()

                    Toast.makeText(
                        context,
                        "Password Updated Successfully",
                        Toast.LENGTH_LONG
                    ).show()
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD54F)
                )
            ) {

                Text(
                    text = "Reset Password",
                    color = Color.Black
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewForgetPassword() {

    ForgetPasswordBody()
}