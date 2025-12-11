package com.shubhamdev.stepcounter.presentation.settings


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.shubhamdev.stepcounter.R
import com.shubhamdev.stepcounter.core.navigation.Screen
import com.shubhamdev.stepcounter.ui.theme.CardGreen
import com.shubhamdev.stepcounter.ui.theme.DarkGreenBg
import com.shubhamdev.stepcounter.ui.theme.NeonGreen
import com.shubhamdev.stepcounter.ui.theme.TextLight


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    vm: SettingsViewModel = hiltViewModel()
) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        containerColor = DarkGreenBg,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Settings", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DarkGreenBg)
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {

            // ------- SECTION TITLE -------
            SectionTitle("ACCOUNT & PREFERENCES")

            SettingsCard {
                SettingsRow(
                    iconRes = R.drawable.flag,

                    title = "Edit Daily Goal",
                    subtitle = "Current: ${state.dailyGoal} steps",
                    onClick = { navController.navigate(Screen.Goal.route) }
                )

                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                UnitToggleRow(
                    isKm = state.unitKm,
                    onChange = { vm.updateUnitKm(it) }
                )

                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                ToggleRow(
                    icon = Icons.Default.Build,
                    title = "Vibration",
                    checked = state.vibration,
                    onChange = { vm.updateVibration(it) }
                )

                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                ToggleRow(
                    icon = Icons.Default.Notifications,
                    title = "Notifications",
                    checked = state.notifications,
                    onChange = { vm.updateNotifications(it) }
                )
            }

            Spacer(Modifier.height(26.dp))

            SectionTitle("APP INFO")

            SettingsCard {
                SettingsRow(
                  icon =   Icons.Default.Info,
                    title = "About"

                ) { navController.navigate(Screen.About.route) }
                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                SettingsRow(icon = Icons.Default.Star, title = "Rate App") { /* launch play store */ }
                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                SettingsRow(icon = Icons.Default.Share, title = "Share App") { /* share intent */ }
                Divider(color = DarkGreenBg.copy(alpha = 0.4f))

                SettingsRow(icon = Icons.Default.Settings, title = "Privacy Policy") {
                    navController.navigate(
                        Screen.Privacy.route
                    )
                }
            }

            Spacer(Modifier.height(30.dp))

            FooterText()
        }
    }
}

@Composable
fun SettingsCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(CardGreen)   // ← matches your theme
            .padding(16.dp)
    ) {
        content()
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text,
        color = TextLight,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun SettingsRow(
    icon: ImageVector? = null,
    iconRes: Int? = null,   // ← new drawable option
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        when {
            icon != null -> {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = NeonGreen,
                    modifier = Modifier.size(32.dp)
                )
            }
            iconRes != null -> {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = NeonGreen,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 18.sp)
            subtitle?.let {
                Text(it, color = TextLight, fontSize = 14.sp)
            }
        }

        Icon(
            Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            tint = TextLight
        )
    }
}


@Composable
fun ToggleRow(
    icon: ImageVector,
    title: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = NeonGreen, modifier = Modifier.size(32.dp))

        Spacer(Modifier.width(16.dp))

        Text(title, color = Color.White, fontSize = 18.sp, modifier = Modifier.weight(1f))

        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
fun UnitToggleRow(isKm: Boolean, onChange: (Boolean) -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        //   Icon(Icons.Default.Straighten, null, tint = NeonGreen, modifier = Modifier.size(32.dp))

        Spacer(Modifier.width(16.dp))

        Text("Units", color = Color.White, fontSize = 18.sp, modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xFF0F1F18)),
        ) {

            ToggleChip("KM", isKm) { onChange(true) }
            ToggleChip("MI", !isKm) { onChange(false) }
        }
    }
}

@Composable
fun ToggleChip(text: String, active: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable { onClick() }
            .background(if (active) NeonGreen else Color.Transparent, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text, color = if (active) Color.Black else TextLight)
    }
}

@Composable
fun FooterText() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        //  Text("StepCounter v${BuildConfig.VERSION_NAME}", color = TextLight, fontSize = 14.sp)
        Text("Made with Motivation", color = TextLight.copy(alpha = 0.7f), fontSize = 12.sp)
    }
}





