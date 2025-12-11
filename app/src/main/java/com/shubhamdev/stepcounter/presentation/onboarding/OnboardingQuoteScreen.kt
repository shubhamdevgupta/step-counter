package com.shubhamdev.stepcounter.presentation.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shubhamdev.stepcounter.R

@Composable
fun OnboardingQuoteScreen(onNext: () -> Unit) {

    val darkBg = Color(0xFF0E2218)
    val green = Color(0xFF36E27B)
    val subtitleColor = Color(0xFF9AA29A)
    val dotActive = green
    val dotInactive = Color(0xFF2B3B33)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Skip (top-right)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = "Skip",
                color = subtitleColor,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Rounded Corner Image
        Image(
            painter = painterResource(id = R.drawable.onboarding_quote),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .clip(RoundedCornerShape(30.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(32.dp))

        // HIGHLIGHTED TITLE
        Text(
            text = buildAnnotatedString {
                append("Small steps every day\nlead to ")
                withStyle(style = SpanStyle(color = green, fontWeight = FontWeight.Bold)) {
                    append("big changes.")
                }
            },
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 34.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Subtitle centered
        Text(
            text = "Consistency is key. Track your progress one\nmilestone at a time.",
            color = subtitleColor,
            fontSize = 15.sp,
            lineHeight = 20.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Pagination Dots (2nd active)
        Row(horizontalArrangement = Arrangement.Center) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(dotInactive, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .width(28.dp)
                    .height(10.dp)
                    .background(dotActive, CircleShape)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(dotInactive, CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(36.dp))

        // Arrow Button (large, neon green)
        Button(
            onClick = onNext,
            modifier = Modifier
                .size(76.dp),
            colors = ButtonDefaults.buttonColors(containerColor = green),
            shape = CircleShape,
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 12.dp)
        ) {
            Text(
                text = "→",
                color = Color.Black,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
