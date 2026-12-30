package com.khatmah.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ivory = Color(0xFFF7F4EE)
private val Navy = Color(0xFF202B3C)
private val Gold = Color(0xFFB69A70)
private val TextDark = Color(0xFF454545)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = android.graphics.Color.rgb(247,244,238)
        window.navigationBarColor = android.graphics.Color.rgb(247,244,238)

        setContent {
            KhatmahApp()
        }
    }
}

@Composable
fun KhatmahApp() {
    MaterialTheme {
        var progress by remember { mutableFloatStateOf(0f) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Ivory)
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "خَتْمَة",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = Navy
            )

            Text(
                text = "رحلتك مع القرآن، خطوة كل يوم",
                fontSize = 14.sp,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(35.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Navy
                )
            ) {
                Column(
                    modifier = Modifier.padding(22.dp)
                ) {
                    Text(
                        text = "ختمتي الحالية",
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "${(progress * 100).toInt()}%",
                        color = Gold,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold
                    )

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(9.dp),
                        color = Gold,
                        trackColor = Color.White.copy(alpha = 0.2f)
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "ابدأ رحلتك مع القرآن الكريم",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "كل يوم خطوة نحو إتمام ختمتك",
                color = Navy,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    progress = (progress + 0.01f).coerceAtMost(1f)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Navy
                )
            ) {
                Text(
                    text = "متابعة القراءة",
                    fontSize = 17.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedButton(
                onClick = {
                    progress = 0f
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "ختمة جديدة",
                    color = Navy
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "اللهم اجعل القرآن ربيع قلوبنا",
                color = Gold,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(15.dp))
        }
    }
}
