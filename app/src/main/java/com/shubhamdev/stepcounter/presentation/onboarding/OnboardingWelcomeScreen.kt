package com.shubhamdev.stepcounter.presentation.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shubhamdev.stepcounter.R

@Composable
fun OnboardingWelcomeScreen(onNext: () -> Unit) {

    val darkBg = Color(0xFF112117)
    val primaryGreen = Color(0xFF36E27B)
    val disabledDot = Color(0xFF2B3B33)
    val activeDot = Color(0xFF36E27B)
    val subtitleColor = Color(0xFF9AA29A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top full image
        Image(
            painter = painterResource(id = R.drawable.onboarding_welcome),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Title
        Text(
            text = "Track Your Daily Steps\nEasily",
            style = MaterialTheme.typography.headlineLarge.copy(
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                lineHeight = 34.sp
            ),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Subtitle
        Text(
            text = "Stay active, monitor progress, and build\nconsistency.",
            color = subtitleColor,
            fontSize = 15.sp,
            lineHeight = 20.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Pagination Dots
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Active dot
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(10.dp)
                    .background(activeDot, shape = CircleShape)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Inactive dot
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(disabledDot, shape = CircleShape)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Inactive dot
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(disabledDot, shape = CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Big Round Button
        Button(
            onClick = onNext,
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryGreen),
            shape = CircleShape,
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
        ) {
            Text(
                text = "Get Started",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Privacy note
        Text(
            text = "\uD83D\uDD12  No login required. Your data stays on device.",
            color = subtitleColor,
            fontSize = 13.sp
        )
    }
}
