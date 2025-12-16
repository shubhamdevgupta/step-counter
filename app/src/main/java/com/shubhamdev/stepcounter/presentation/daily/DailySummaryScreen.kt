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
import androidx.compose.material3.MaterialTheme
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
import com.shubhamdev.stepcounter.ui.theme.StepTheme

@Composable
fun DailySummaryScreen(
    navController: NavController,
    vm: DailySummaryViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()
    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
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
                    tint = colors.onBackground,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { navController.popBackStack() }
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Today's Summary",
                    color = colors.onBackground,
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
                color = colors.onBackground,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            TimelineGraph(values = state.activityTimeline)

            Spacer(Modifier.height(20.dp))

            Text(
                "Daily Badges",
                color = colors.onBackground,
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
    val colors = MaterialTheme.colorScheme
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        StatBox("📍", "${"%.1f".format(state.distanceKm)} km", colors)
        StatBox("🔥", "${state.calories} kcal", colors)
        StatBox("⏱", "${state.activeMinutes} min", colors)
    }
}

@Composable
fun StatBox(icon: String, value: String, colors: androidx.compose.material3.ColorScheme = MaterialTheme.colorScheme) {
    Column(
        Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surface)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, fontSize = 26.sp)
        Text(value, color = colors.onBackground, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun AchievementCard(state: DailySummaryState) {
    val colors = MaterialTheme.colorScheme
    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .background(colors.surfaceVariant)
            .padding(18.dp)
    ) {
        Column {
            Text("Great job!", color = colors.primary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(
                "You walked more than ${(state.steps * 100 / state.goal)}% of your goal!",
                color = colors.onBackground,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun TimelineGraph(values: List<Int>) {

    val colors = MaterialTheme.colorScheme
    val stepColors = StepTheme.colors
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .background(colors.surface, RoundedCornerShape(22.dp))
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

        drawPath(path, stepColors.chartEnd, style = Stroke(width = 6f, cap = StrokeCap.Round))
    }
}

@Composable
fun DailyBadgeItem(badge: DailyBadge) {
    val colors = MaterialTheme.colorScheme
    Column(
        Modifier
            .clip(RoundedCornerShape(22.dp))
            .background(colors.surfaceVariant)
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painterResource(id = badge.icon),
            contentDescription = null,
            tint = if (badge.achieved) colors.primary else colors.onSurfaceVariant,
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(badge.title, color = colors.onBackground, fontWeight = FontWeight.Bold)
        Text(badge.description, color = colors.onSurfaceVariant, fontSize = 12.sp)
    }
}


@Composable
fun StepsCircleBig(steps: Int, goal: Int) {

    val progress = (steps.toFloat() / goal).coerceIn(0f, 1f)
    val colors = MaterialTheme.colorScheme
    val stepColors = StepTheme.colors

    Box(
        Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator(
            progress = progress,
            color = stepColors.chartEnd,
            trackColor = colors.surfaceVariant,
            strokeWidth = 22.dp,
            modifier = Modifier.size(260.dp),
            strokeCap = StrokeCap.Round
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                steps.toString(),
                color = colors.onBackground,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "of $goal steps",
                color = colors.onSurfaceVariant,
                fontSize = 16.sp
            )
        }
    }
}

