package com.shubhamdev.stepcounter.presentation.onboarding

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shubhamdev.stepcounter.R

@Composable
fun OnboardingWhyScreen(onNext: () -> Unit) {

    val bg = Color(0xFF0E2218)
    val neon = Color(0xFF36E27B)
    val subtitleColor = Color(0xFFA7B2A9)
    val cardBg = Color(0xFF14261D)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        // Top Row: Back + Skip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("←", color = Color.White, fontSize = 26.sp)
            Text("Skip", color = subtitleColor, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // HEADING
        Text(
            buildAnnotatedString {
                append("Why Track\n")
                withStyle(SpanStyle(color = neon)) {
                    append("Steps?")
                }
            },
            color = Color.White,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 38.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        BenefitCard(
            icon = R.drawable.fire,
            title = "Burn Calories",
            subtitle = "Track your daily energy output"
        )

        BenefitCard(
            icon = R.drawable.heart,
            title = "Improve Heart Health",
            subtitle = "Strengthen your cardiovascular system"
        )

        BenefitCard(
            icon = R.drawable.walking,
            title = "Stay Active Effortlessly",
            subtitle = "Build habits without the stress"
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Bottom subtitle
        Text(
            text = buildAnnotatedString {
                append("Your daily steps help you live ")
                withStyle(SpanStyle(color = neon, fontWeight = FontWeight.Bold)) {
                    append("healthier.")
                }
            },
            color = subtitleColor,
            textAlign = TextAlign.Center,
            fontSize = 15.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Pagination dots (3rd active)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            PaginationDot(active = false)
            Spacer(Modifier.width(8.dp))
            PaginationDot(active = false)
            Spacer(Modifier.width(8.dp))
            PaginationDot(active = true) // THIS ONE IS ACTIVE
        }

        Spacer(modifier = Modifier.height(30.dp))

        // CONTINUE BUTTON
        Button(
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            shape = RoundedCornerShape(40.dp),
            colors = ButtonDefaults.buttonColors(containerColor = neon)
        ) {
            Text("Continue", color = Color.Black, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun BenefitCard(icon: Int, title: String, subtitle: String) {
    val cardBg = Color(0xFF14261D)
    val subtitleColor = Color(0xFFA7B2A9)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .background(cardBg, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // ICON
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(Color(0xFF1D3A2C), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(subtitle, color = subtitleColor, fontSize = 14.sp)
        }
    }
}

@Composable
fun PaginationDot(active: Boolean) {
    Box(
        modifier = Modifier
            .width(if (active) 28.dp else 10.dp)
            .height(10.dp)
            .background(
                color = if (active) Color(0xFF36E27B) else Color(0xFF2B3B33),
                shape = CircleShape
            )
    )
}
