package com.shubhamdev.stepcounter.presentation.achievements

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.R
import com.shubhamdev.stepcounter.domain.model.Badge

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementsScreen(
    navController: NavController,
    viewModel: AchievementsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val colors = MaterialTheme.colorScheme

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Achievements", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->

        if (state.badges.isEmpty()) {
            EmptyAchievementsState()
            return@Scaffold
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ---------- HEADER ----------
            item(span = { GridItemSpan(2) }) {
                Column {
                    Text(
                        "Celebrate Your Progress",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Unlock badges by staying active",
                        color = colors.onSurfaceVariant
                    )
                }
            }

            // ---------- SUMMARY ----------
            item(span = { GridItemSpan(2) }) {
                SummaryRow(
                    unlocked = state.unlockedCount,
                    locked = state.lockedCount,
                    totalDistance = state.totalDistance
                )
            }

            // ---------- LATEST ----------
            state.latestUnlocked?.let {
                item(span = { GridItemSpan(2) }) {
                    LatestUnlockedCard(it)
                }
            }

            // ---------- SECTION TITLE ----------
            item(span = { GridItemSpan(2) }) {
                Text(
                    "Badge Collection",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // ---------- BADGES ----------
            items(state.badges) { badge ->
                BadgeCard(badge)
            }
        }
    }
}


@Composable
fun EmptyAchievementsState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🏁", fontSize = 48.sp)
        Spacer(Modifier.height(12.dp))
        Text(
            "No achievements yet",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Start walking and unlock your first badge!",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}


@Composable
private fun SummaryRow(
    unlocked: Int,
    locked: Int,
    totalDistance: Double
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SummaryMetric(
            label = "Unlocked",
            value = unlocked.toString(),
            iconRes = R.drawable.unlock,
            modifier = Modifier.weight(1f)
        )
        SummaryMetric(
            label = "Locked",
            value = locked.toString(),
            iconRes = R.drawable.lock,
            modifier = Modifier.weight(1f)
        )
        SummaryMetric(
            label = "Total",
            value = "%.1f km".format(totalDistance),
            iconRes = R.drawable.ic_walk,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun SummaryMetric(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    iconRes: Int? = null
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(colors.surface)
            .padding(vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(colors.primary.copy(alpha = 0.15f)),
            contentAlignment = Alignment.Center
        ) {
            when {
                icon != null -> Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = colors.primary,
                    modifier = Modifier.size(22.dp)
                )

                iconRes != null -> Icon(
                    painter = painterResource(iconRes),
                    contentDescription = label,
                    tint = colors.primary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        Text(
            value,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Text(
            label.uppercase(),
            fontSize = 12.sp,
            color = colors.onSurfaceVariant
        )
    }
}


@Composable
fun LatestUnlockedCard(badge: Badge) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.surfaceVariant)
            .padding(18.dp)
    ) {
        Column {
            Text("LATEST UNLOCKED", color = colors.primary, fontSize = 13.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                badge.title,
                color = colors.onBackground,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(badge.description, color = colors.onSurfaceVariant, fontSize = 15.sp)
        }
    }
}

@Composable
fun BadgeCard(badge: Badge) {
    val colors = MaterialTheme.colorScheme
    val alpha = if (badge.unlocked) 1f else 0.45f

    val glow = if (badge.unlocked) {
        Modifier.shadow(
            elevation = 18.dp,
            shape = RoundedCornerShape(24.dp),
            ambientColor = colors.primary
        )
    } else Modifier

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(colors.surface)
            .then(glow)
            .alpha(alpha)
            .padding(18.dp)
    ) {

        Box(
            modifier = Modifier
                .size(68.dp)
                .clip(CircleShape)
                .background(colors.primary.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(badge.iconRes),
                contentDescription = badge.title,
                tint = colors.primary,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            badge.title,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Text(
            badge.description,
            fontSize = 13.sp,
            color = colors.onSurfaceVariant
        )

        if (!badge.unlocked) {
            Spacer(Modifier.height(10.dp))
            LinearProgressIndicator(
                progress = { badge.progress },
                modifier = Modifier.fillMaxWidth(),
                color = colors.primary
            )
            Text(
                "${(badge.progress * 100).toInt()}%",
                fontSize = 12.sp,
                color = colors.onSurfaceVariant
            )
        }
    }
}
