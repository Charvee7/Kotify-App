package com.example.afinal.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val PixelPinkLight = Color(0xFFFFF0F5)
val PixelPinkMedium = Color(0xFFFFB6C1)
val PixelPinkDark = Color(0xFFFF69B4)
val PixelBorder = Color(0xFFD81B60)
val PixelShadow = Color(0xFF880E4F)
val PixelSky = Color(0xFFFFF5F7)

@Composable
fun PixelBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val pixelSize = 40f // Larger pixels for effect

        // Sky
        drawRect(color = PixelSky, size = size)
        
        // Clouds
        drawPixelCloud(Offset(100f, 200f), pixelSize, Color.White.copy(alpha = 0.8f))
        drawPixelCloud(Offset(canvasWidth - 400f, 350f), pixelSize, Color.White.copy(alpha = 0.8f))
        
        // Ground
        drawRect(
            color = PixelPinkLight,
            topLeft = Offset(0f, canvasHeight * 0.75f),
            size = Size(canvasWidth, canvasHeight * 0.25f)
        )
        
        // Pixel ground border
        drawRect(
            color = PixelBorder,
            topLeft = Offset(0f, canvasHeight * 0.75f),
            size = Size(canvasWidth, pixelSize / 2)
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawPixelCloud(
    offset: Offset,
    pixelSize: Float,
    color: Color
) {
    val blocks = listOf(
        Offset(1f, 0f), Offset(2f, 0f),
        Offset(0f, 1f), Offset(1f, 1f), Offset(2f, 1f), Offset(3f, 1f),
        Offset(1f, 2f), Offset(2f, 2f)
    )
    blocks.forEach { block ->
        drawRect(
            color = color,
            topLeft = Offset(offset.x + block.x * pixelSize, offset.y + block.y * pixelSize),
            size = Size(pixelSize, pixelSize)
        )
    }
}

@Composable
fun PixelButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = PixelPinkMedium
) {
    Box(
        modifier = modifier
            .padding(4.dp)
            .background(PixelShadow)
            .padding(bottom = 4.dp, end = 4.dp)
            .background(PixelBorder)
            .padding(2.dp)
            .background(color)
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun PixelCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .padding(8.dp)
            .background(PixelShadow)
            .padding(bottom = 4.dp, end = 4.dp)
            .background(PixelBorder)
            .padding(2.dp)
            .background(Color.White)
            .padding(16.dp)
    ) {
        Column {
            content()
        }
    }
}
