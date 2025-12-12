package com.shubhamdev.stepcounter.presentation.achievements

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.domain.model.Badge
import com.shubhamdev.stepcounter.ui.theme.DarkGreenBg
import com.shubhamdev.stepcounter.ui.theme.NeonGreen
import com.shubhamdev.stepcounter.ui.theme.TextLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementsScreen(
    navController: NavController,
    viewModel: AchievementsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        containerColor = DarkGreenBg,
        topBar = {
            TopAppBar(
                title = { Text("Achievements", color = Color.White, fontSize = 22.sp) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* share progress */ }) {
                        Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreenBg
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            // ---------- HEADER ----------
            Text(
                "Celebrate Your Progress!",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Keep moving to unlock new badges.",
                color = TextLight,
                fontSize = 16.sp
            )

            Spacer(Modifier.height(20.dp))

            // ---------- SUMMARY METRICS ----------
            AchievementsSummaryRow(
                unlocked = state.unlockedCount,
                locked = state.lockedCount,
                totalDistance = state.totalDistance
            )

            Spacer(Modifier.height(20.dp))

            // ---------- LATEST UNLOCKED ----------
            if (state.latestUnlocked != null) {
                LatestUnlockedCard(badge = state.latestUnlocked!!)
            }

            Spacer(Modifier.height(20.dp))

            // ---------- BADGE COLLECTION ----------
            Text(
                "Badge Collection",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            state.badges.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEach {
                        BadgeCard(badge = it, modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(12.dp))
                    }
                }
                Spacer(Modifier.height(14.dp))
            }
        }
    }
}

@Composable
fun AchievementsSummaryRow(unlocked: Int, locked: Int, totalDistance: Double) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SummaryCard(label = "UNLOCKED", value = unlocked.toString(), color = NeonGreen)
        SummaryCard(label = "LOCKED", value = locked.toString(), color = TextLight)
        SummaryCard(label = "TOTAL", value = "%.1f km".format(totalDistance), color = Color.White)
    }
}

@Composable
fun SummaryCard(label: String, value: String, color: Color) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF0F241B))
            .padding(20.dp),

        horizontalAlignment = Alignment.Start
    ) {
        Text(value, color = color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(label, color = TextLight, fontSize = 14.sp)
    }
}

@Composable
fun LatestUnlockedCard(badge: Badge) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF10261D))
            .padding(18.dp)
    ) {
        Column {
            Text("LATEST UNLOCKED", color = NeonGreen, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            Text(badge.title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(badge.description, color = TextLight, fontSize = 15.sp)
        }
    }
}

@Composable
fun BadgeCard(badge: Badge, modifier: Modifier = Modifier) {

    val bg = if (badge.unlocked) Color(0xFF143025) else Color(0xFF0F241B)

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(bg)
            .padding(16.dp)
    ) {
        Text(
            badge.title,
            color = if (badge.unlocked) NeonGreen else TextLight,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.height(6.dp))

        Text(
            badge.description,
            color = TextLight,
            fontSize = 14.sp
        )

        if (!badge.unlocked) {
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { badge.progress },
                color = NeonGreen,
                trackColor = Color.DarkGray,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "${(badge.progress * 100).toInt()}%",
                color = TextLight,
                fontSize = 12.sp
            )
        }
    }
}
