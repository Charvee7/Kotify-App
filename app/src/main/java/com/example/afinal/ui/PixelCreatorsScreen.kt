package com.example.afinal.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
fun PixelCreatorsScreen(onBack: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        PixelBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(48.dp))
            
            Text(
                text = "THE CREATORS",
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = PixelShadow,
                textAlign = TextAlign.Center,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            val creators = listOf(
                "Charvee Chhatwani",
                "D Rasi Shree",
                "Dishita Gupta",
                "Drishti Yadav"
            )

            creators.forEach { name ->
                PixelCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Pixel "Avatar" placeholder
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(PixelBorder)
                        )
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        Text(
                            text = name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = PixelShadow
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.height(48.dp))

            PixelButton(
                text = "BACK TO HOME",
                onClick = onBack,
                color = Color.White
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPixelCreatorsScreen() {
    PixelCreatorsScreen({})
}
