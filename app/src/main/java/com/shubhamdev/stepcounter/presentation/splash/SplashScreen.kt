package com.shubhamdev.stepcounter.presentation.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinish: () -> Unit) {
    // keep same timing as before
    LaunchedEffect(Unit) {
        delay(1800)
        onFinish()
    }

    // Colors used (matches your design)
    val darkBg = Color(0xFF0E2218)       // very dark green background
    val primary = Color(0xFF36E27B)      // neon primary
    val primaryDark = Color(0xFF2ABF66)  // darker primary stop
    val subtitleColor = Color(0xFF9AA29A) // muted green-gray for subtitle
    val progressTrack = Color(0xFF2B3B33).copy(alpha = 0.6f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
    ) {
        // subtle radial background "mesh" — two large radial gradients for depth
        Box(
            modifier = Modifier
                .matchParentSize()
                .drawBehind {
                    // large faint top radial
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0x1136e27b), // faint center glow
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.5f, size.height * 0.18f),
                            radius = size.minDimension * 0.8f
                        )
                    )
                    // large faint bottom radial
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0x0F2ABF66),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.85f, size.height * 0.9f),
                            radius = size.minDimension * 0.9f
                        )
                    )

                    // concentric subtle rings (very faint)
                    val center = Offset(size.width * 0.5f, size.height * 0.45f)
                    val maxRadius = size.minDimension * 0.28f
                    val stroke = 2f
                    for (i in 1..3) {
                        val r = maxRadius * (i * 0.33f)
                        drawCircle(
                            color = Color(0x112ABF66),
                            radius = r,
                            center = center,
                            style = Stroke(width = stroke)
                        )
                    }
                }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon circle with gradient & soft shadow
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .shadow(24.dp, shape = CircleShape, ambientColor = primary.copy(alpha = 0.16f))
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(primary, primaryDark),
                            start = Offset.Zero,
                            end = Offset.Infinite
                        ),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // small inner white footprint emoji/icon (you can replace with Image if you have drawable)
                Text(
                    text = "👣",
                    fontSize = 48.sp
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "StepCounter",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Every step counts.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = subtitleColor,
                    fontSize = 16.sp
                )
            )
        }

        // bottom progress + tagline
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 42.dp)
                .align(Alignment.BottomCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // progress bar background track
            val trackWidth = 220.dp
            val trackHeight = 6.dp

            // animate small green segment to appear (just visual)
            var startAnim by remember { mutableStateOf(false) }
            LaunchedEffect(Unit) {
                // small delayed animation to feel polished
                startAnim = true
            }
            val animated by animateFloatAsState(
                targetValue = if (startAnim) 1f else 0f,
                animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing)
            )

            Box(
                modifier = Modifier
                    .width(trackWidth)
                    .height(trackHeight)
                    .clip(CircleShape)
                    .background(progressTrack)
            ) {
                // green indicator — short segment
            //    val greenWidthDp = with(LocalDensity.current) { (trackWidth * 0.28f).toDp() }
                Box(
                    modifier = Modifier
                        .height(trackHeight)
                        .clip(CircleShape)
                        .background(primary)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "WALK • TRACK • IMPROVE",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = subtitleColor.copy(alpha = 0.95f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            )
        }
    }
}
