package com.shubhamdev.stepcounter.presentation.history


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.shubhamdev.stepcounter.ui.theme.StepTheme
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
    val colors = MaterialTheme.colorScheme
    val subtitle = colors.onSurfaceVariant

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = { Text("History", color = colors.onBackground) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = colors.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colors.background
                )
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            /** ---------------- WEEK HEADER ---------------- */
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Weekly",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { viewModel.prevWeek() }) {
                            Icon(Icons.Default.ArrowBack, null, tint = subtitle)
                        }
                        Text(formatWeekRange(ui.currentWeekStart), color = subtitle)
                        IconButton(onClick = { viewModel.nextWeek() }) {
                            Icon(Icons.Default.ArrowForward, null, tint = subtitle)
                        }
                    }
                }
            }

            /** ---------------- TOTAL STEPS ---------------- */
            item {
                Column {
                    Text(
                        "%,d".format(ui.weeklyTotal),
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )
                    Text("Total Steps", color = subtitle)
                }
            }

            /** ---------------- BAR CHART ---------------- */
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = colors.surface)
                ) {
                    BarChartWeekly(data = ui.weeklySteps)
                }
            }

            /** ---------------- STATS ---------------- */
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = ui.calories.toString(),
                        subtitle = "Calories Burned",
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "%.1f".format(ui.distance),
                        subtitle = "Distance (km)",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            /** ---------------- DAILY AVERAGE ---------------- */
            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = colors.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Daily Average", fontWeight = FontWeight.Bold)
                            Text("Last 7 Days", color = subtitle)
                        }
                        Text(
                            "%,d".format(ui.weeklyAverage),
                            fontWeight = FontWeight.Bold,
                            color = colors.onBackground
                        )
                    }
                }
            }

            /** ---------------- MONTHLY OVERVIEW ---------------- */
            item {
                Text("Monthly Overview", color = subtitle)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { viewModel.prevMonth() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = subtitle)
                    }
                    Text(
                        "${ui.currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())} ${ui.currentMonth.year}",
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )
                    IconButton(onClick = { viewModel.nextMonth() }) {
                        Icon(Icons.Default.ArrowForward, null, tint = subtitle)
                    }
                }
            }

            /** ---------------- ACTIVITY INTENSITY ---------------- */
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = colors.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "Activity Intensity",
                            fontWeight = FontWeight.Bold,
                            color = colors.onBackground
                        )
                        Spacer(Modifier.height(12.dp))
                        MonthlyHeatmap(data = ui.monthlySteps)
                    }
                }
            }

            /** ---------------- BEST DAY ---------------- */
            item {
                ui.bestDay?.let {
                    BestDayCard(best = it)
                }
            }

            /** bottom padding */
            item {
                Spacer(Modifier.height(24.dp))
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

    val colors = MaterialTheme.colorScheme
    val stepColors = StepTheme.colors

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
                                colors = listOf(stepColors.chartStart, stepColors.chartEnd)
                            )
                        )
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = day.date.dayOfWeek.getDisplayName(java.time.format.TextStyle.SHORT, Locale.getDefault()).substring(0,1),
                    color = colors.onSurfaceVariant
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
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp)
    ) {
        Column {
            Text(title, color = MaterialTheme.colorScheme.onBackground, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
    val colors = MaterialTheme.colorScheme
    LazyVerticalGrid(columns = GridCells.Fixed(7), modifier = Modifier.height(120.dp)) {
        items(items.size) { idx ->
            val level = items[idx]
            val color = when (level) {
                0 -> colors.surfaceVariant
                1 -> colors.surface
                2 -> colors.surface.copy(alpha = 0.9f)
                3 -> StepTheme.colors.chartStart
                else -> StepTheme.colors.chartEnd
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
    val surface = MaterialTheme.colorScheme.surface
    val onBackground = MaterialTheme.colorScheme.onBackground
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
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
                    drawRoundRect(color = surface, cornerRadius = androidx.compose.ui.geometry.CornerRadius(14f, 14f))
                }
                .padding(16.dp)
        ) {
            Column {
                Text("Best Day This Month", color = onBackground, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(8.dp))
                Text("%,d".format(best.steps), color = onBackground, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.headlineMedium)
                Text(best.date.format(DateTimeFormatter.ofPattern("EEEE, MMM d")), color = onSurfaceVariant)
            }
        }
    }
}
