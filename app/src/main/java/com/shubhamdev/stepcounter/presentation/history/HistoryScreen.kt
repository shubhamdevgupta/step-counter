package com.shubhamdev.stepcounter.presentation.history


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    navController: NavController,
    viewModel: HistoryViewModel = hiltViewModel()
) {
    val ui by viewModel.uiState.collectAsState()

    val bg = Color(0xFF0E2218)
    val neon = Color(0xFF36E27B)
    val subtitle = Color(0xFFA7B2A9)
    val cardBg = Color(0xFF13241C)

    Scaffold(
        containerColor = bg,
        topBar = {
            TopAppBar(
                title = { Text("History", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    // Optional menu/filters
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = bg,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    )  { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(20.dp)
        ) {

            // Weekly / Monthly Tabs
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Weekly",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineSmall
                )
                // week navigator
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { viewModel.prevWeek() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = subtitle)
                    }
                    Text(
                        text = formatWeekRange(ui.currentWeekStart),
                        color = subtitle
                    )
                    IconButton(onClick = { viewModel.nextWeek() }) {
                        Icon(Icons.Default.ArrowForward, contentDescription = null, tint = subtitle)
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // Total steps
            Text(
                text = "%,d".format(ui.weeklyTotal),
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineLarge
            )
            Text("Total Steps", color = subtitle)

            Spacer(Modifier.height(16.dp))

            // Bar chart card
            Card(
                colors = CardDefaults.cardColors(containerColor = cardBg),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            ) {
                BarChartWeekly(data = ui.weeklySteps)
            }

            Spacer(Modifier.height(16.dp))

            // Stats cards row
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(
                    title = "${ui.calories}",
                    subtitle = "Calories Burned",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "%.1f".format(ui.distance),
                    subtitle = "Total Distance (km)",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))

            // Daily Average
            Card(
                colors = CardDefaults.cardColors(containerColor = cardBg),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("Daily Average", color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Last 7 days", color = subtitle)
                    }
                    Text("%,d".format(ui.weeklyAverage), color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(24.dp))

            // Monthly overview label
            Text("Monthly Overview", color = subtitle)

            Spacer(Modifier.height(12.dp))

            // Month selector & heatmap card
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.prevMonth() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = subtitle)
                }
                Text(
                    text = ui.currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault()) + " " + ui.currentMonth.year,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = { viewModel.nextMonth() }) {
                    Icon(Icons.Default.ArrowForward, contentDescription = null, tint = subtitle)
                }
            }

            Spacer(Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = cardBg)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text("Activity Intensity", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    MonthlyHeatmap(data = ui.monthlySteps)
                }
            }

            Spacer(Modifier.height(14.dp))

            // Best day card
            if (ui.bestDay != null) {
                BestDayCard(best = ui.bestDay!!)
            }
        }
    }
}

// Helper: format week range
private fun formatWeekRange(start: java.time.LocalDate): String {
    val end = start.plusDays(6)
    val fmt = DateTimeFormatter.ofPattern("MMM d")
    return "${fmt.format(start)} - ${fmt.format(end)}"
}

@Composable
private fun BarChartWeekly(data: List<DailySteps>) {
    // data size should be 7; if not, pad to 7
    val list = remember(data) {
        val copy = data.toMutableList()
        if (copy.size < 7) {
            // pad at start
            val needed = 7 - copy.size
            repeat(needed) { copy.add(0, DailySteps(java.time.LocalDate.now(), 0)) }
        }
        copy
    }

    // compute max for scaling
    val max = (list.maxOfOrNull { it.steps } ?: 1).coerceAtLeast(1)

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        list.forEach { day ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.fillMaxHeight()
            ) {
                val heightPercent = day.steps.toFloat() / max.toFloat()
                Box(
                    modifier = Modifier
                        .height(120.dp * heightPercent.coerceIn(0.05f, 1f))
                        .width(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFF36D7E2), Color(0xFF36E27B))
                            )
                        )
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = day.date.dayOfWeek.getDisplayName(java.time.format.TextStyle.SHORT, Locale.getDefault()).substring(0,1),
                    color = Color(0xFFA7B2A9)
                )
            }
        }
    }
}

@Composable
private fun StatCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(110.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF13241C))
            .padding(12.dp)
    ) {
        Column {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(subtitle, color = Color(0xFFA7B2A9))
        }
    }
}

@Composable
private fun MonthlyHeatmap(data: List<DailySteps>) {
    // We'll render days as square tiles by week rows (7 columns). compute weeks needed.
    val days = remember(data) {
        if (data.isEmpty()) {
            // default 28 empty cells
            List(28) { DailySteps(java.time.LocalDate.now().minusDays((27 - it).toLong()), 0) }
        } else data
    }

    // Build intensity buckets: normalize steps into 0..4 intensity
    val max = (days.maxOfOrNull { it.steps } ?: 1).coerceAtLeast(1)
    val items = remember(days) {
        days.map { d ->
            val intensity = when {
                d.steps == 0 -> 0
                d.steps < max * 0.25 -> 1
                d.steps < max * 0.5 -> 2
                d.steps < max * 0.75 -> 3
                else -> 4
            }
            intensity
        }
    }

    // Render grid with 7 columns (weekdays)
    LazyVerticalGrid(columns = GridCells.Fixed(7), modifier = Modifier.height(120.dp)) {
        items(items.size) { idx ->
            val level = items[idx]
            val color = when (level) {
                0 -> Color(0xFF10221A)
                1 -> Color(0xFF123022)
                2 -> Color(0xFF164833)
                3 -> Color(0xFF1E6B4F)
                else -> Color(0xFF36E27B)
            }
            Box(
                modifier = Modifier
                    .padding(6.dp)
                    .size(28.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(color)
            )
        }
    }
}

@Composable
private fun BestDayCard(best: DailySteps) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawBehind {
                    drawRoundRect(color = Color(0xFF13241C), cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f))
                }
                .padding(16.dp)
        ) {
            Column {
                Text("Best Day This Month", color = Color.White, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text("%,d".format(best.steps), color = Color.White, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineMedium)
                Text(best.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d")), color = Color(0xFFA7B2A9))
            }
        }
    }
}
