package com.shubhamdev.stepcounter.presentation.daily


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.ui.theme.NeonGreen

@Composable
fun DailySummaryScreen(
    navController: NavController,
    vm: DailySummaryViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()

    Scaffold(
        containerColor = Color(0xFF0E2218),
        topBar = {
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { navController.popBackStack() }
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Today's Summary",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            StepsCircleBig(
                steps = state.steps,
                goal = state.goal
            )

            Spacer(Modifier.height(20.dp))

            StatsRow(state)

            Spacer(Modifier.height(20.dp))

            AchievementCard(state)

            Spacer(Modifier.height(14.dp))

            Text(
                "Activity Timeline",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            TimelineGraph(values = state.activityTimeline)

            Spacer(Modifier.height(20.dp))

            Text(
                "Daily Badges",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Row(Modifier.fillMaxWidth()) {
                state.dailyBadges.forEach {
                    DailyBadgeItem(it)
                    Spacer(Modifier.width(10.dp))
                }
            }
        }
    }
}

@Composable
fun StatsRow(state: DailySummaryState) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        StatBox("📍", "${"%.1f".format(state.distanceKm)} km")
        StatBox("🔥", "${state.calories} kcal")
        StatBox("⏱", "${state.activeMinutes} min")
    }
}

@Composable
fun StatBox(icon: String, value: String) {
    Column(
        Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF12261B))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, fontSize = 26.sp)
        Text(value, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun AchievementCard(state: DailySummaryState) {
    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFF123021))
            .padding(18.dp)
    ) {
        Column {
            Text("Great job!", color = NeonGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(
                "You walked more than ${(state.steps * 100 / state.goal)}% of your goal!",
                color = Color.White,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun TimelineGraph(values: List<Int>) {

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .background(Color(0xFF12261B), RoundedCornerShape(22.dp))
            .padding(12.dp)
    ) {
        if (values.isEmpty()) return@Canvas

        val max = values.maxOrNull() ?: 1
        val stepX = size.width / (values.size - 1)

        val path = Path()

        values.forEachIndexed { index, v ->
            val x = index * stepX
            val y = size.height - (v.toFloat() / max) * size.height
            if (index == 0) path.moveTo(x, y)
            else path.lineTo(x, y)
        }

        drawPath(path, NeonGreen, style = Stroke(width = 6f, cap = StrokeCap.Round))
    }
}

@Composable
fun DailyBadgeItem(badge: DailyBadge) {
    Column(
        Modifier
            .clip(RoundedCornerShape(22.dp))
            .background(Color(0xFF102418))
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painterResource(id = badge.icon),
            contentDescription = null,
            tint = if (badge.achieved) NeonGreen else Color.Gray,
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(badge.title, color = Color.White, fontWeight = FontWeight.Bold)
        Text(badge.description, color = Color.LightGray, fontSize = 12.sp)
    }
}


@Composable
fun StepsCircleBig(steps: Int, goal: Int) {

    val progress = (steps.toFloat() / goal).coerceIn(0f, 1f)

    Box(
        Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator(
            progress = progress,
            color = NeonGreen,
            trackColor = Color(0xFF183226),
            strokeWidth = 22.dp,
            modifier = Modifier.size(260.dp),
            strokeCap = StrokeCap.Round
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                steps.toString(),
                color = Color.White,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "of $goal steps",
                color = Color.LightGray,
                fontSize = 16.sp
            )
        }
    }
}

