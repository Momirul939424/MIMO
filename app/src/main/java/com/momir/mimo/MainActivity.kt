package com.momir.mimo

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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MimoLogin()
        }
    }
}
@Composable
fun MimoLogin() {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val pink = Color(0xFFFFE4ED)
    val blue = Color(0xFFDDF3FF)
    val dark = Color(0xFF51404A)

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(pink),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("🐰💗", fontSize = 65.sp)

                Text(
                    "Welcome to MIMO",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = dark
                )

                Text(
                    "Your little world, just for two.",
                    fontSize = 15.sp,
                    color = dark
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    singleLine = true,
                    visualTransformation =
                        PasswordVisualTransformation(),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = blue,
                        contentColor = dark
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        "Login 💗",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    "Don't have an account? Sign Up",
                    color = dark,
                    fontSize = 14.sp
                )

                Text(
                    "Made with love ♡",
                    color = dark.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )
            }
        }
    }
}0

