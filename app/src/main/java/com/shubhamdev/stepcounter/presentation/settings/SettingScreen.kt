package com.shubhamdev.stepcounter.presentation.settings

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
import com.shubhamdev.stepcounter.ui.theme.StepTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    vm: SettingsViewModel = hiltViewModel()
) {
    val state by vm.uiState.collectAsState()
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Settings", color = colors.onBackground) },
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
                .verticalScroll(rememberScrollState())
        ) {

            // ------- ACCOUNT & PREFS -------
            SectionTitle("ACCOUNT & PREFERENCES")

            SettingsCard {

                SettingsRow(
                    iconRes = R.drawable.flag,
                    title = "Edit Daily Goal",
                    subtitle = "Current: ${state.dailyGoal} steps",
                    onClick = { navController.navigate(Screen.Goal.route) }
                )

                Divider(color = colors.surfaceVariant)

                UnitToggleRow(
                    isKm = state.unitKm,
                    onChange = { vm.updateUnitKm(it) }
                )

                Divider(color = colors.surfaceVariant)

                ToggleRow(
                    iconRes = R.drawable.vibration,
                    title = "Vibration",
                    checked = state.vibration,
                    onChange = { vm.updateVibration(it) }
                )

                Divider(color = colors.surfaceVariant)

                ToggleRow(
                    icon = Icons.Default.Notifications,
                    title = "Notifications",
                    checked = state.notifications,
                    onChange = { vm.updateNotifications(it) }
                )
            }

            Spacer(Modifier.height(26.dp))

            // ------- APP INFO -------
            SectionTitle("APP INFO")

            SettingsCard {

                SettingsRow(
                    icon = Icons.Default.Info,
                    title = "About",
                ) {
                    navController.navigate(Screen.About.route)
                }

                Divider(color = colors.surfaceVariant)

                SettingsRow(
                    icon = Icons.Default.Star,
                    title = "Rate App"
                ) {
                    openPlayStore(context)
                }

                Divider(color = colors.surfaceVariant)

                SettingsRow(
                    icon = Icons.Default.Share,
                    title = "Share App"
                ) {
                    shareApp(context)
                }

                Divider(color = colors.surfaceVariant)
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
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(colors.surface)
            .padding(16.dp)
    ) {
        content()
    }
}

@Composable
fun SectionTitle(text: String) {
    val colors = MaterialTheme.colorScheme
    Text(
        text,
        color = colors.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp)
    )
}

@Composable
fun SettingsRow(
    icon: ImageVector? = null,
    iconRes: Int? = null,
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        when {
            icon != null -> {
                Icon(icon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(32.dp))
            }
            iconRes != null -> {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = colors.onBackground, fontSize = 18.sp)
            subtitle?.let { Text(it, color = colors.onSurfaceVariant, fontSize = 14.sp) }
        }

        Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = colors.onSurfaceVariant)
    }
}

@Composable
fun ToggleRow(
    icon: ImageVector? = null,
    title: String,
    iconRes: Int? = null,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    val colors = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        when {
            icon != null -> Icon(icon, contentDescription = null, tint = colors.primary, modifier = Modifier.size(32.dp))
            iconRes != null -> Icon(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(Modifier.width(16.dp))

        Text(title, color = colors.onBackground, fontSize = 18.sp, modifier = Modifier.weight(1f))

        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
fun UnitToggleRow(isKm: Boolean, onChange: (Boolean) -> Unit) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.measure),
            contentDescription = null,
            tint = colors.primary,
            modifier = Modifier.size(32.dp)
        )

        Spacer(Modifier.width(16.dp))

        Text("Units", color = colors.onBackground, fontSize = 18.sp, modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(colors.surfaceVariant),
        ) {
            ToggleChip("KM", isKm) { onChange(true) }
            ToggleChip("MI", !isKm) { onChange(false) }
        }
    }
}

@Composable
fun ToggleChip(text: String, active: Boolean, onClick: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = Modifier
            .clickable { onClick() }
            .background(if (active) colors.primary else Color.Transparent, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(text, color = if (active) colors.onPrimary else colors.onSurfaceVariant)
    }
}

@Composable
fun FooterText() {
    val colors = MaterialTheme.colorScheme
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text("Made with Motivation", color = colors.onSurfaceVariant.copy(alpha = 0.7f), fontSize = 12.sp)
    }
}

//
// ----------- SHARE APP -----------
//
fun shareApp(context: Context) {
    val message =
        "Try StepCounter – your smart daily steps tracker!\n\nPlay Store link: <your_app_link>"

    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
        setPackage("com.whatsapp")
    }

    try {
        context.startActivity(sendIntent)
    } catch (e: Exception) {
        val fallback = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, message)
        }
        context.startActivity(Intent.createChooser(fallback, "Share via"))
    }
}

//
// ----------- RATE APP -----------
//
fun openPlayStore(context: Context) {
    val appPackage = context.packageName

    try {
        context.startActivity(
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("market://details?id=$appPackage")
            )
        )
    } catch (e: ActivityNotFoundException) {
        context.startActivity(
            Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=$appPackage")
            )
        )
    }
}
