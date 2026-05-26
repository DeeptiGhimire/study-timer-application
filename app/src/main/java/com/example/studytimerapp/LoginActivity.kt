package com.example.studytimerapp
import android.app.Activity
import android.content.Context
import android.content.Intent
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            LoginBody()
        }
    }
}

@Composable
fun LoginBody() {

    var username by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var visibility by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current
    val activity = context as? Activity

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

            verticalArrangement = Arrangement.Center,

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // TITLE
            Text(
                text = "Study Timer",
                style = TextStyle(
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Stay focused and manage study time",
                style = TextStyle(
                    fontSize = 15.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            // USERNAME
            OutlinedTextField(
                value = username,

                onValueChange = {
                    username = it
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                placeholder = {
                    Text("Enter Username")
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,

                onValueChange = {
                    password = it
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                placeholder = {
                    Text("Enter Password")
                },

                visualTransformation =
                    if (visibility)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                trailingIcon = {

                    TextButton(
                        onClick = {
                            visibility = !visibility
                        }
                    ) {

                        Text(
                            if (visibility)
                                "Hide"
                            else
                                "Show"
                        )
                    }
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // LOGIN BUTTON
            Button(
                onClick = {

                    val sharedPreferences =
                        context.getSharedPreferences(
                            "StudyTimer",
                            Context.MODE_PRIVATE
                        )

                    val savedUsername =
                        sharedPreferences.getString(
                            "username",
                            ""
                        )

                    val savedPassword =
                        sharedPreferences.getString(
                            "password",
                            ""
                        )

                    if (
                        username == savedUsername &&
                        password == savedPassword
                    ) {

                        Toast.makeText(
                            context,
                            "Login Successful",
                            Toast.LENGTH_LONG
                        ).show()

                        context.startActivity(
                            Intent(
                                context,
                                DashboardActivity::class.java
                            )
                        )

                        activity?.finish()

                    } else {

                        Toast.makeText(
                            context,
                            "Invalid Username or Password",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD54F)
                )
            ) {

                Text(
                    text = "LOGIN",
                    color = Color.Black,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            // SIGN UP
            TextButton(
                onClick = {

                    context.startActivity(
                        Intent(
                            context,
                            RegistrationActivity::class.java
                        )
                    )

                    activity?.finish()
                }
            ) {

                Text(
                    text = "Create New Account",
                    color = Color.White
                )
            }
        }
    }
}

@Preview
@Composable
fun LoginPreview() {

    LoginBody()
}