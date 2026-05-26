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
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class RegistrationActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            RegisterBody()
        }
    }
}

@Composable
fun RegisterBody() {

    var username by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var visibility by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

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

            Text(
                text = "Create Account",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Join Study Timer App",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(35.dp))

            // USERNAME
            OutlinedTextField(
                value = username,

                onValueChange = {
                    username = it
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(14.dp),

                placeholder = {
                    Text("Enter Username")
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // EMAIL
            OutlinedTextField(
                value = email,

                onValueChange = {
                    email = it
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(14.dp),

                placeholder = {
                    Text("Enter Email")
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(15.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,

                onValueChange = {
                    password = it
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(14.dp),

                placeholder = {
                    Text("Enter Password")
                },

                visualTransformation =
                    if (visibility)
                        VisualTransformation.None
                    else
                        PasswordVisualTransformation(),

                trailingIcon = {

                    IconButton(
                        onClick = {
                            visibility = !visibility
                        }
                    ) {

                        Icon(
                            painter =
                                if (visibility)
                                    painterResource(id = R.drawable.baseline_visibility_24)
                                else
                                    painterResource(id = R.drawable.baseline_visibility_off_24),

                            contentDescription = null
                        )
                    }
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // REGISTER BUTTON
            Button(
                onClick = {

                    val sharedPreferences =
                        context.getSharedPreferences(
                            "StudyTimer",
                            Context.MODE_PRIVATE
                        )

                    val editor = sharedPreferences.edit()

                    editor.putString("username", username)
                    editor.putString("email", email)
                    editor.putString("password", password)

                    editor.apply()

                    Toast.makeText(
                        context,
                        "Registration Successful",
                        Toast.LENGTH_LONG
                    ).show()
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD54F)
                )
            ) {

                Text(
                    text = "REGISTER",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPreview() {

    RegisterBody()
}