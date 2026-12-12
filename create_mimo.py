from pathlib import Path

code = r'''package com.momir.mimo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Pink = Color(0xFFFFF3F7)
private val Accent = Color(0xFFE78BAE)
private val Dark = Color(0xFF352C33)
private val White = Color.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MimoLogin() }
    }
}

@Composable
fun MimoLogin() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Pink
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("♡", fontSize = 38.sp, color = Accent)

            Text(
                "MIMO",
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Dark
            )

            Text(
                "A private little world for two.",
                fontSize = 14.sp,
                color = Dark.copy(alpha = 0.65f)
            )

            Spacer(Modifier.height(32.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email address") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            Spacer(Modifier.height(14.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") },
                singleLine = true,
                visualTransformation = if (showPassword)
                    VisualTransformation.None
                else PasswordVisualTransformation(),
                trailingIcon = {
                    TextButton(onClick = {
                        showPassword = !showPassword
                    }) {
                        Text(if (showPassword) "Hide" else "Show")
                    }
                },
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Accent,
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = {}) {
                    Text("Forgot password?", color = Accent)
                }
            }

            Spacer(Modifier.height(10.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent
                )
            ) {
                Text(
                    "Login",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }

            Spacer(Modifier.height(16.dp))

            OutlinedButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("G  Continue with Google", color = Dark)
            }

            Spacer(Modifier.height(20.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Don't have an account?",
                    color = Dark.copy(alpha = 0.7f),
                    fontSize = 13.sp
                )
                TextButton(onClick = {}) {
                    Text("Sign Up", color = Accent)
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "Made for two, with love ♡",
                color = Dark.copy(alpha = 0.5f),
                fontSize = 12.sp
            )
        }
    }
}
'''

Path("app/src/main/java/com/momir/mimo/MainActivity.kt").write_text(code)
print("MIMO Kotlin file created successfully!")
