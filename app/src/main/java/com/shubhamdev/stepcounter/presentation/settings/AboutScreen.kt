package com.shubhamdev.stepcounter.presentation.settings


import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.ui.theme.DarkGreenBg
import com.shubhamdev.stepcounter.ui.theme.NeonGreen
import com.shubhamdev.stepcounter.ui.theme.TextLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {

    val context = LocalContext.current

    Scaffold(
        containerColor = DarkGreenBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("About", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DarkGreenBg
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(22.dp)
        ) {

            // -------- App Icon + Name --------
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1A2E25)),
                contentAlignment = Alignment.Center
            ) {
                Text("🚶", fontSize = 40.sp)
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "StepCounter",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                "Track your daily steps effortlessly.",
                color = TextLight,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(26.dp))

            Text(
                "StepCounter is designed to help you stay active effortlessly. " +
                        "Track your daily steps, improve your habits, unlock achievements, " +
                        "and stay motivated with clean insights.",
                fontSize = 16.sp,
                color = TextLight
            )

            Spacer(Modifier.height(40.dp))


            Text(
                "Version 1.0.0",
                color = TextLight.copy(alpha = 0.7f),
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                "Made with Motivation 💚",
                color = TextLight.copy(alpha = 0.6f),
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
