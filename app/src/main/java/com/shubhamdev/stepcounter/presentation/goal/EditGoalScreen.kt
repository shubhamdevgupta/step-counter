package com.shubhamdev.stepcounter.presentation.goal

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.ui.theme.StepTheme

import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditGoalScreen(
    navController: NavController,
    vm: EditGoalViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()
    val colors = MaterialTheme.colorScheme
    val step = StepTheme.colors

    var sliderValue by remember { mutableStateOf(state.goal.toFloat()) }
    var weight by remember { mutableStateOf(state.weight) }
    var stepLength by remember { mutableStateOf(state.stepLength) }

    Scaffold(
        containerColor = colors.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Set Your Daily Target", color = colors.onBackground) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = colors.onBackground)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = colors.background)
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
        ) {

            // ---------- BIG GOAL TEXT ----------
            Text(
                text = sliderValue.roundToInt().toString(),
                color = colors.primary,
                fontSize = 52.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Text(
                "STEPS/DAY",
                color = colors.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(Modifier.height(20.dp))

            // ---------- SLIDER ----------
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 5000f..20000f,
                colors = SliderDefaults.colors(
                    thumbColor = colors.primary,
                    activeTrackColor = colors.primary,
                    inactiveTrackColor = colors.surfaceVariant
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("5k", color = colors.onSurfaceVariant)
                Text("20k", color = colors.onSurfaceVariant)
            }

            Spacer(Modifier.height(30.dp))

            PresetGoalRow(
                current = sliderValue.roundToInt(),
                onSelect = { sliderValue = it.toFloat() }
            )

            Spacer(Modifier.height(30.dp))

            // ---------- BODY METRICS ----------
            Text("Body Metrics", color = colors.onBackground, fontSize = 18.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {

                MetricBox(
                    title = "Weight",
                    value = weight,
                    unit = "kg",
                    onClick = { weight++ }
                )

                MetricBox(
                    title = "Step Length",
                    value = stepLength,
                    unit = "cm",
                    onClick = { stepLength++ }
                )
            }

            Spacer(Modifier.height(30.dp))

            Text(
                "We use these metrics to accurately calculate your distance and calories burned.",
                color = colors.onSurfaceVariant,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontSize = 14.sp
            )

            Spacer(Modifier.height(30.dp))

            // ---------- SAVE BUTTON ----------
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(30.dp))
                    .background(colors.primary)
                    .clickable {
                        vm.saveGoal(
                            sliderValue.roundToInt(),
                            weight,
                            stepLength
                        )
                        navController.popBackStack()
                    }
                    .padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Save Goal →", color = colors.onPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PresetGoalRow(current: Int, onSelect: (Int) -> Unit) {

    Column {

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            PresetGoalBox("Start", 5000, current, onSelect)
            PresetGoalBox("Active", 7500, current, onSelect)
        }

        Spacer(Modifier.height(12.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PresetGoalBox("Healthy", 10000, current, onSelect, highlight = true)
            CustomGoalBox(onSelect)
        }
    }
}

@Composable
fun PresetGoalBox(
    label: String,
    value: Int,
    selected: Int,
    onSelect: (Int) -> Unit,
    highlight: Boolean = false
) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(26.dp))
            .background(
                if (selected == value || highlight) colors.primary.copy(alpha = 0.2f)
                else colors.surfaceVariant
            )
            .clickable { onSelect(value) }
            .padding(18.dp)
    ) {
        Column {
            Text(label.uppercase(), color = colors.onSurfaceVariant, fontSize = 12.sp)
            Spacer(Modifier.height(6.dp))
            Text(
                value.toString(),
                color = if (selected == value) colors.primary else colors.onBackground,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CustomGoalBox(onSelect: (Int) -> Unit) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(26.dp))
            .background(colors.surfaceVariant)
            .clickable { onSelect(12000) }
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Custom", color = colors.onBackground, fontSize = 18.sp)
            Spacer(Modifier.width(10.dp))
            Icon(Icons.Default.Edit, contentDescription = null, tint = colors.onSurfaceVariant)
        }
    }
}

@Composable
fun MetricBox(title: String, value: Int, unit: String, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(22.dp))
            .background(colors.surfaceVariant)
            .clickable { onClick() }
            .padding(18.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(title, color = colors.onSurfaceVariant)
            Spacer(Modifier.height(10.dp))
            Text(value.toString(), color = colors.onBackground, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(unit, color = colors.onSurfaceVariant)
        }
    }
}
