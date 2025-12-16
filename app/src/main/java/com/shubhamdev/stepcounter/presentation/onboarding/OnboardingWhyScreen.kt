package com.shubhamdev.stepcounter.presentation.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        // Top Row: Back + Skip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("←", color = colors.onBackground, fontSize = 26.sp)
            Text("Skip", color = colors.onSurfaceVariant, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        // HEADING
        Text(
            buildAnnotatedString {
                append("Why Track\n")
                withStyle(SpanStyle(color = colors.primary)) {
                    append("Steps?")
                }
            },
            color = colors.onBackground,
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
                withStyle(SpanStyle(color = colors.primary, fontWeight = FontWeight.Bold)) {
                    append("healthier.")
                }
            },
            color = colors.onSurfaceVariant,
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
            colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary)
        ) {
            Text("Continue", color = colors.onPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun BenefitCard(icon: Int, title: String, subtitle: String) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .background(colors.surface, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // ICON
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(colors.surfaceVariant, CircleShape),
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
            Text(title, color = colors.onBackground, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(subtitle, color = colors.onSurfaceVariant, fontSize = 14.sp)
        }
    }
}

@Composable
fun PaginationDot(active: Boolean) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .width(if (active) 28.dp else 10.dp)
            .height(10.dp)
            .background(
                color = if (active) colors.primary else colors.surfaceVariant,
                shape = CircleShape
            )
    )
}
