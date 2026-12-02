

package com.vyrostudio.app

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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VyroStudioApp()
        }
    }
}

private val DarkBackground = Color(0xFF080B18)
private val IceBlue = Color(0xFF62D9FF)
private val Purple = Color(0xFF9B7BFF)

@Composable
fun VyroStudioApp() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF17152F),
                            DarkBackground,
                            Color(0xFF080D20)
                        )
                    )
                )
                .padding(22.dp)
        ) {
            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "VYRO",
                color = Color.White,
                fontSize = 38.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "STUDIO",
                color = IceBlue,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 7.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Create Beyond Limits",
                color = Color.LightGray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Your Creative Space",
                color = Color.White,
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            FeatureCard(
                title = "New Project",
                subtitle = "Start editing your videos",
                symbol = "▶"
            )

            Spacer(modifier = Modifier.height(14.dp))

            FeatureCard(
                title = "Photo Studio",
                subtitle = "Edit and enhance your photos",
                symbol = "✦"
            )

            Spacer(modifier = Modifier.height(14.dp))

            FeatureCard(
                title = "My Projects",
                subtitle = "Continue your creative work",
                symbol = "▣"
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "VYRO STUDIO  •  VERSION 1.0",
                color = Color.Gray,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    subtitle: String,
    symbol: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF20243D)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = symbol,
                color = IceBlue,
                fontSize = 29.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(18.dp))

            Column {
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = subtitle,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
