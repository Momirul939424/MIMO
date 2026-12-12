package com.momir.mimo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MimoHome()
        }
    }
}

@Composable
fun MimoHome() {
    val pink = Color(0xFFFFDCE8)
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
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text("🐰", fontSize = 64.sp)

                Text(
                    "MIMO",
                    fontSize = 42.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = dark
                )

                Text(
                    "A little world for two 💗",
                    fontSize = 16.sp,
                    color = dark
                )

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = blue,
                        contentColor = dark
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(
                        "Let's Start",
                        fontSize = 18.sp,
                        modifier = Modifier.padding(
                            horizontal = 24.dp,
                            vertical = 8.dp
                        )
                    )
                }
            }
        }
    }
}
