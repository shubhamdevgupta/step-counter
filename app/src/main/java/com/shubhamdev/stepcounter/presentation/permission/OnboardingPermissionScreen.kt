package com.shubhamdev.stepcounter.presentation.onboarding

import android.Manifest
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.compose.foundation.Image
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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.shubhamdev.stepcounter.R
import com.shubhamdev.stepcounter.data.datastore.PreferencesManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun OnboardingPermissionInfoScreen(
    onContinue: () -> Unit,
    prefs: PreferencesManager
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // ACTIVITY PERMISSION
    val activityPerm = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q)
        rememberPermissionState(Manifest.permission.ACTIVITY_RECOGNITION)
    else null

    // NOTIFICATION PERMISSION
    val notificationPerm = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
        rememberPermissionState(Manifest.permission.POST_NOTIFICATIONS)
    else null

    var backgroundEnabled by remember { mutableStateOf(false) }

    val activityGranted = activityPerm?.status?.isGranted ?: true
    val notifGranted = notificationPerm?.status?.isGranted ?: true

    val allGranted = activityGranted && notifGranted && backgroundEnabled

    // ---------------- UI -------------------

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E2218))
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(20.dp))

        // PAGE DOTS
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            PaginationDot(false)
            Spacer(Modifier.width(8.dp))
            PaginationDot(false)
            Spacer(Modifier.width(8.dp))
            PaginationDot(false)
            Spacer(Modifier.width(8.dp))
            PaginationDot(true)
        }

        Spacer(Modifier.height(26.dp))

        Text(
            "Let's get set up",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(10.dp))

        Text(
            "We need these to count your steps accurately.\nYour data stays on your device.",
            color = Color(0xFFA7B2A9),
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(30.dp))

        // ---- PERMISSION CARDS ----
        PermissionToggleCard(
            icon = R.drawable.ic_walk,
            title = "Activity",
            subtitle = "To track your steps",
            toggleOn = activityGranted,
            onToggle = { activityPerm?.launchPermissionRequest() }
        )

        PermissionToggleCard(
            icon = R.drawable.bell,
            title = "Notifications",
            subtitle = "For goal reminders",
            toggleOn = notifGranted,
            onToggle = { notificationPerm?.launchPermissionRequest() }
        )

        PermissionToggleCard(
            icon = R.drawable.flash,
            title = "Background Sync",
            subtitle = "Count while locked",
            toggleOn = backgroundEnabled,
            onToggle = {
                backgroundEnabled = true
                val intent = Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                context.startActivity(intent)
            }
        )

        Spacer(Modifier.height(40.dp))

        // ---- ENABLE BUTTON ----
        Button(
            enabled = allGranted,
            onClick = {
                scope.launch {
                    prefs.setOnboardingCompleted()
                    onContinue()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF36E27B),
                disabledContainerColor = Color(0xFF36E27B).copy(alpha = 0.3f)
            )
        ) {
            Text(
                "Enable Permissions",
                color = Color.Black,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            "Maybe later",
            color = Color(0xFFA7B2A9),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun PermissionToggleCard(
    icon: Int,
    title: String,
    subtitle: String,
    toggleOn: Boolean,
    onToggle: () -> Unit
) {
    val cardBg = Color(0xFF14261D)
    val subtitleColor = Color(0xFFA7B2A9)
    val toggleBg = if (toggleOn) Color(0xFF36E27B) else Color(0xFF2C3B35)
    val knobAlign = if (toggleOn) Alignment.CenterEnd else Alignment.CenterStart

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
            .background(cardBg, RoundedCornerShape(24.dp))
            .padding(18.dp)
            .clickable { onToggle() },   // Now functional
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(52.dp)
                .background(Color(0xFF1D3A2C), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(subtitle, color = subtitleColor, fontSize = 14.sp)
        }

        Box(
            modifier = Modifier
                .width(55.dp)
                .height(30.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(toggleBg)
                .padding(4.dp),
            contentAlignment = knobAlign
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .background(Color.White, CircleShape)
            )
        }
    }
}

