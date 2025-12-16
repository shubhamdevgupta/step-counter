package com.shubhamdev.stepcounter.presentation.dashboard

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.R
import com.shubhamdev.stepcounter.core.navigation.Screen
import com.shubhamdev.stepcounter.core.util.ServiceHelper
import com.shubhamdev.stepcounter.ui.theme.StepTheme
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    val steps = state.steps
    val context = LocalContext.current

    val goal = state.goal
    val isTracking by viewModel.isTracking.collectAsState()

    val progress = (steps.toFloat() / goal.toFloat()).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(progress, label = "progress")
    LaunchedEffect(Unit) {
        ServiceHelper.startStepService(context)
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = { BottomNavBar(navController, current = Screen.Dashboard.route) }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize()
        ) {

            DashboardHeader(
                onSettingsClick = { navController.navigate(Screen.Settings.route) }
            )

            Spacer(Modifier.height(16.dp))

            StepProgressCircle(
                steps = steps,
                goal = goal,
                progress = animatedProgress,
                onClick = { navController.navigate(Screen.DailySummary.route) }
            )

            Spacer(Modifier.height(18.dp))

            TrackingCard(
                isTracking = isTracking,
                onToggle = {
                    viewModel.toggleTracking()

                    if (isTracking) {
                        ServiceHelper.stopStepService(context)
                    } else {
                        ServiceHelper.startStepService(context)
                    }
                }
            )


            Spacer(Modifier.height(20.dp))

            StatsRow(steps)

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .clickable { navController.navigate(Screen.Goal.route) },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(8.dp))
                Text("Edit Daily Goal", color = Color.White, fontSize = 16.sp)
            }
        }
    }
}


@Composable
private fun DashboardHeader(onSettingsClick: () -> Unit) {
    val date = LocalDate.now()
    val dayName = date.dayOfWeek.getDisplayName(TextStyle.FULL, Locale.ENGLISH).uppercase()
    val month = date.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH).uppercase()

    val greeting = when (LocalTime.now().hour) {
        in 5..11 -> "Good Morning,"
        in 12..16 -> "Good Afternoon,"
        else -> "Good Evening,"
    }

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

        Column {
            Text("$month ${date.dayOfMonth}, $dayName", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 14.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                "$greeting\nWalker!",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .clickable { onSettingsClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Outlined.Settings,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
private fun StepProgressCircle(
    steps: Int,
    goal: Int,
    progress: Float,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val stepColors = StepTheme.colors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator(
            progress = 1f,
            color = colors.surfaceVariant,
            strokeWidth = 22.dp,
            modifier = Modifier.size(270.dp),
            strokeCap = StrokeCap.Round
        )

        CircularProgressIndicator(
            progress = progress,
            color = stepColors.chartStart,
            strokeWidth = 22.dp,
            modifier = Modifier.size(270.dp),
            strokeCap = StrokeCap.Round
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text("🚶", fontSize = 38.sp)

            Text(
                text = steps.toString(),
                color = colors.onBackground,
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold
            )

            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(colors.surfaceVariant)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text("Goal: $goal", color = colors.onSurfaceVariant)
            }
        }
    }
}


@Composable
private fun TrackingCard(isTracking: Boolean, onToggle: () -> Unit) {

    val colors = MaterialTheme.colorScheme
    val activeColor = colors.primary
    val idleColor = colors.surfaceVariant

    val statusColor by animateColorAsState(if (isTracking) activeColor else idleColor)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(40.dp))
            .background(colors.surface)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // Play/Pause button
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(statusColor)
                .clickable { onToggle() },
            contentAlignment = Alignment.Center
        ) {
            Text(if (isTracking) "⏸" else "▶", fontSize = 20.sp)
        }

        Spacer(Modifier.width(16.dp))

        Text(
            if (isTracking) "Tracking Active" else "Tracking Paused",
            color = colors.onBackground,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.width(8.dp))

        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(if (isTracking) colors.primary else colors.onSurfaceVariant)
        )
    }
}

@Composable
private fun StatsRow(steps: Int) {
    val calories = (steps * 0.04).roundToInt()
    val distanceKm = steps * 0.0008
    val minutes = (steps * 0.008).roundToInt()

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatsCard("🔥", calories.toString(), "KCAL", Modifier.weight(1f))
        StatsCard("📍", "%.1f".format(distanceKm), "KM", Modifier.weight(1f))
        StatsCard("⏱", minutes.toString(), "MIN", Modifier.weight(1f))
    }
}


@Composable
private fun StatsCard(
    icon: String,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(icon, fontSize = 26.sp)
            Spacer(Modifier.height(6.dp))
            Text(value, color = MaterialTheme.colorScheme.onBackground, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 13.sp)
        }
    }
}


@Composable
fun BottomNavBar(navController: NavController, current: String) {

    val colors = MaterialTheme.colorScheme
    val neon = colors.primary

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(40.dp))
            .background(colors.surface)
            .padding(vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomBarIcon(
                icon = Icons.Default.Home,
                label = "Home",
                isActive = current == Screen.Dashboard.route
            ) { navController.navigate(Screen.Dashboard.route) }

            BottomBarIcon(
                icon = Icons.Default.DateRange,
                label = "History",
                isActive = current == Screen.History.route
            ) { navController.navigate(Screen.History.route) }

            BottomBarIcon(
                iconRes = R.drawable.graph,
                label = "Stats",
                isActive = current == Screen.Achievements.route
            ) { navController.navigate(Screen.Achievements.route) }
        }
    }
}

@Composable
private fun BottomBarIcon(
    icon: ImageVector? = null,
    iconRes: Int? = null,
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {

    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(if (isActive) 48.dp else 38.dp)
                .clip(CircleShape)
                .background(if (isActive) colors.primary else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            when {
                icon != null -> {
                    Icon(
                        icon,
                        contentDescription = null,
                        tint = if (isActive) colors.onPrimary else colors.onBackground,
                        modifier = Modifier.size(22.dp)
                    )
                }

                iconRes != null -> {
                    Icon(
                        painter = painterResource(id = iconRes),
                        contentDescription = null,
                        tint = if (isActive) colors.onPrimary else colors.onBackground,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}
