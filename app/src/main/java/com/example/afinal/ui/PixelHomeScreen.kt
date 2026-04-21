package com.example.afinal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PixelHomeScreen(
    onStartQuiz: () -> Unit,
    onExploreLevels: () -> Unit,
    onOurVision: () -> Unit,
    onMeetCreators: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        PixelBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "KOTIFY",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PixelShadow,
                textAlign = TextAlign.Center,
                letterSpacing = 4.sp
            )
            
            Text(
                text = "Level Up Your Kotlin!",
                fontSize = 16.sp,
                color = PixelBorder,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            PixelButton(
                text = "START QUIZ",
                onClick = onStartQuiz,
                modifier = Modifier.fillMaxWidth(),
                color = PixelPinkMedium
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            PixelButton(
                text = "LEVELS",
                onClick = onExploreLevels,
                modifier = Modifier.fillMaxWidth(),
                color = PixelPinkLight
            )

            Spacer(modifier = Modifier.height(32.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                PixelButton(
                    text = "VISION",
                    onClick = onOurVision,
                    color = Color.White
                )
                PixelButton(
                    text = "CREATORS",
                    onClick = onMeetCreators,
                    color = Color.White
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPixelHomeScreen() {
    PixelHomeScreen({}, {}, {}, {})
}
